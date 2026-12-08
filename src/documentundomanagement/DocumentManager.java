package documentundomanagement;

/**
 * Manages the document text, the undo stack and the action history.
 *
 *  - Undo stack     : ActionStack of EditAction records (each one remembers
 *                     the text from before the edit).
 *  - Action history : ActionStack of ActionRecord / UndoAction records
 *                     (newest on top), shown in the Action History panel.
 *  - Sorting, filtering and searching are done by ActionHistorySorter.
 *
 * The old method names (editDocument, undo, getHistory, searchHistory,
 * clearHistory, getCurrentDocument) are kept, so existing DocumentGUI code
 * still compiles.
 */
public class DocumentManager {

    private final ActionStack undoStack = new ActionStack();
    private final ActionStack history = new ActionStack();

    private String currentDocument = "";
    private int nextActionId = 1;
    private final int capacity;

    public DocumentManager(int capacity) {
        this.capacity = Math.max(1, capacity);
    }

    // ------------------------------------------------------------------
    // Editing and undo
    // ------------------------------------------------------------------

    // Save a new document edit
    public void editDocument(String newText) {

        if (newText == null) {
            newText = "";
        }

        int id = nextActionId++;

        // Undo stack keeps the text from BEFORE this edit
        makeRoomInUndoStack();
        undoStack.push(new EditAction(id, currentDocument, newText));

        currentDocument = newText;

        // History entry shown in the panel
        history.push(new ActionRecord(id, ActionRecord.TYPE_EDIT,
                "Document was edited: " + preview(newText)));
    }

    // Undo the most recent edit. Returns the restored text,
    // or null when there is nothing to undo.
    public String undo() {

        if (undoStack.isEmpty()) {
            return null;
        }

        EditAction edit = (EditAction) undoStack.pop();
        currentDocument = edit.getPreviousText();

        history.push(new UndoAction(nextActionId++, edit.getActionId()));

        return currentDocument;
    }

    public boolean canUndo() {
        return !undoStack.isEmpty();
    }

    public String getCurrentDocument() {
        return currentDocument;
    }

    // ------------------------------------------------------------------
    // Action history (All / Edited buttons, search box, Clear History)
    // ------------------------------------------------------------------

    // Records for the panel: filtered, searched and newest first.
    // filter: "All", "Edited" (or "UNDO");  keyword: search box text
    public ActionRecord[] getHistoryRecords(String filter, String keyword) {

        ActionRecord[] result = ActionHistorySorter.filterByType(history.toArray(), filter);
        result = ActionHistorySorter.search(result, keyword);
        ActionHistorySorter.bubbleSortDescending(result);

        return result;
    }

    // Ready-to-show text for the history text area, grouped by day:
    //
    //   Today
    //   3:15:02 PM  Edited - Document was edited: Hello...
    //   3:14:40 PM  Deleted - Previous edit was undone
    //
    //   Yesterday
    //   ...
    public String getGroupedHistory(String filter, String keyword) {

        ActionRecord[] records = getHistoryRecords(filter, keyword);

        if (records.length == 0) {
            return "No matching history found.";
        }

        StringBuilder text = new StringBuilder();
        String lastLabel = "";

        for (int i = 0; i < records.length; i++) {

            String label = records[i].getDateLabel();

            if (!label.equals(lastLabel)) {
                if (i > 0) {
                    text.append("\n");
                }
                text.append(label).append("\n");
                lastLabel = label;
            }

            text.append(records[i].getTimeText())
                .append("  ")
                .append(records[i].getDisplayType())
                .append(" - ")
                .append(records[i].getDescription())
                .append("\n");
        }

        return text.toString();
    }

    // Everything, newest first (old method name kept)
    public String getHistory() {
        return ActionHistorySorter.buildView(history.toArray(), "All", "");
    }

    // Search the history (old method name kept)
    public String searchHistory(String keyword) {
        return ActionHistorySorter.buildView(history.toArray(), "All", keyword);
    }

    // Clear Action History. The undo stack is NOT touched,
    // so Undo still works after clearing.
    public void clearHistory() {
        history.clear();
    }

    public int getHistoryCount() {
        return history.size();
    }

    public int getUndoCount() {
        return undoStack.size();
    }

    // ------------------------------------------------------------------
    // Helpers
    // ------------------------------------------------------------------

    // When the undo stack is full, drop the OLDEST edit (bottom of the stack)
    private void makeRoomInUndoStack() {

        if (undoStack.size() < capacity) {
            return;
        }

        ActionRecord[] all = undoStack.toArray();   // top ... bottom
        undoStack.clear();

        // keep the newest (capacity - 1) edits, pushing the older ones first
        for (int i = capacity - 2; i >= 0; i--) {
            undoStack.push(all[i]);
        }
    }

    // One-line, shortened copy of the text for the history description
    private String preview(String text) {

        String oneLine = text.replace('\n', ' ').replace('\r', ' ').trim();

        if (oneLine.length() > 40) {
            return oneLine.substring(0, 40) + "...";
        }
        return oneLine;
    }
}
