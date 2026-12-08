package documentundomanagement;

/**
 * Record of a document edit. It inherits from ActionRecord and also keeps
 * the text before and after the edit.
 */
public class EditAction extends ActionRecord {

    private final String previousText;
    private final String newText;

    // Same constructor signature as before, so existing code keeps working
    public EditAction(int actionId, String previousText, String newText) {

        // Uses the shared TYPE_EDIT constant so the sorter and the
        // "Edited" display name in ActionRecord always match
        super(actionId, TYPE_EDIT, "Document was edited");

        this.previousText = previousText == null ? "" : previousText;
        this.newText = newText == null ? "" : newText;
    }

    public String getPreviousText() {
        return previousText;
    }

    public String getNewText() {
        return newText;
    }
}