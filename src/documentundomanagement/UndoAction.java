package documentundomanagement;

/**
 * Record of an undo. It inherits from ActionRecord and also remembers
 * which edit was undone.
 */
public class UndoAction extends ActionRecord {

    // ID of the edit that was undone
    private final int undoneActionId;

    // Same constructor signature as before, so existing code keeps working
    public UndoAction(int actionId, int undoneActionId) {

        // Uses the shared TYPE_UNDO constant so the sorter and the
        // "Deleted" display name in ActionRecord always match
        super(actionId, TYPE_UNDO, "Previous edit was undone (Edit #" + undoneActionId + ")");

        this.undoneActionId = undoneActionId;
    }

    // Returns the ID of the undone edit
    public int getUndoneActionId() {
        return undoneActionId;
    }
}