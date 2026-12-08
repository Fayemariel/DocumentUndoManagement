package documentundomanagement;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ActionRecord {

    // Action types (used by EditAction, UndoAction and the sorter)
    public static final String TYPE_EDIT = "EDIT";
    public static final String TYPE_UNDO = "UNDO";

    private final int actionId;
    private final String actionType;
    private final String description;
    private final LocalDateTime timestamp;

    public ActionRecord(int actionId, String actionType, String description) {
        this.actionId = actionId;
        this.actionType = actionType == null ? "" : actionType;
        this.description = description == null ? "" : description;
        this.timestamp = LocalDateTime.now();
    }

    public int getActionId() {
        return actionId;
    }

    public String getActionType() {
        return actionType;
    }

    public String getDescription() {
        return description;
    }

    // ---- added: used by the Action History panel ----

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    // Name shown on the buttons: EDIT = "Edited", UNDO = "Deleted"
    public String getDisplayType() {
        if (TYPE_EDIT.equalsIgnoreCase(actionType)) {
            return "Edited";
        }
        if (TYPE_UNDO.equalsIgnoreCase(actionType)) {
            return "Deleted";
        }
        return actionType;
    }

    // Example: 3:15:02 PM
    public String getTimeText() {
        return timestamp.format(DateTimeFormatter.ofPattern("h:mm:ss a"));
    }

    // "Today", "Yesterday" or a date like Dec 8, 2026
    public String getDateLabel() {
        LocalDate date = timestamp.toLocalDate();
        LocalDate today = LocalDate.now();

        if (date.equals(today)) {
            return "Today";
        }
        if (date.equals(today.minusDays(1))) {
            return "Yesterday";
        }
        return date.format(DateTimeFormatter.ofPattern("MMM d, yyyy"));
    }

    @Override
    public String toString() {
        return actionType + " - " + description;
    }
}
