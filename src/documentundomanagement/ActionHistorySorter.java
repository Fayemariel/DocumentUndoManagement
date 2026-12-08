package documentundomanagement;

/**
 * Sorts, filters and searches the action history for the "Action History"
 * panel (All / Edited / Clear History buttons + search box).
 */
public class ActionHistorySorter {

    // Oldest first (your original method)
    public static void bubbleSort(ActionRecord[] actions) {

        int n = actions.length;

        for (int i = 0; i < n - 1; i++) {

            for (int j = 0; j < n - 1 - i; j++) {

                if (actions[j].getActionId()
                        > actions[j + 1].getActionId()) {

                    ActionRecord temp = actions[j];
                    actions[j] = actions[j + 1];
                    actions[j + 1] = temp;
                }
            }
        }
    }

    // Newest first - the order shown in the history panel
    public static void bubbleSortDescending(ActionRecord[] actions) {

        int n = actions.length;

        for (int i = 0; i < n - 1; i++) {

            for (int j = 0; j < n - 1 - i; j++) {

                if (actions[j].getActionId()
                        < actions[j + 1].getActionId()) {

                    ActionRecord temp = actions[j];
                    actions[j] = actions[j + 1];
                    actions[j + 1] = temp;
                }
            }
        }
    }

    // "All" button = every record, "Edited" button = only EDIT records
    public static ActionRecord[] filterByType(ActionRecord[] actions, String filter) {

        if (filter == null || filter.equals("All")) {
            return copyOf(actions);
        }

        String type = filter.equals("Edited") ? "EDIT" : filter;

        ActionRecord[] temp = new ActionRecord[actions.length];
        int count = 0;

        for (int i = 0; i < actions.length; i++) {
            if (actions[i] != null
                    && actions[i].getActionType().equalsIgnoreCase(type)) {
                temp[count++] = actions[i];
            }
        }

        return trim(temp, count);
    }

    // Search box = keyword in the type or description (not case sensitive)
    public static ActionRecord[] search(ActionRecord[] actions, String keyword) {

        if (keyword == null || keyword.trim().isEmpty()) {
            return copyOf(actions);
        }

        String key = keyword.trim().toLowerCase();

        ActionRecord[] temp = new ActionRecord[actions.length];
        int count = 0;

        for (int i = 0; i < actions.length; i++) {
            if (actions[i] != null
                    && (actions[i].getActionType().toLowerCase().contains(key)
                    || actions[i].getDescription().toLowerCase().contains(key))) {
                temp[count++] = actions[i];
            }
        }

        return trim(temp, count);
    }

    // Turns records into the text shown under "Today" in the history panel
    public static String format(ActionRecord[] actions) {

        if (actions.length == 0) {
            return "No matching history found.";
        }

        StringBuilder result = new StringBuilder("Today\n");

        for (int i = 0; i < actions.length; i++) {
            result.append("#").append(actions[i].getActionId())
                    .append("  ").append(actions[i].getActionType())
                    .append(" - ").append(actions[i].getDescription())
                    .append("\n");
        }

        return result.toString();
    }

    // One call for the GUI: filter -> search -> newest first -> text
    public static String buildView(ActionRecord[] all, String filter, String keyword) {

        ActionRecord[] result = filterByType(all, filter);
        result = search(result, keyword);
        bubbleSortDescending(result);

        return format(result);
    }

    private static ActionRecord[] copyOf(ActionRecord[] source) {
        ActionRecord[] copy = new ActionRecord[source.length];
        for (int i = 0; i < source.length; i++) {
            copy[i] = source[i];
        }
        return copy;
    }

    private static ActionRecord[] trim(ActionRecord[] source, int count) {
        ActionRecord[] result = new ActionRecord[count];
        for (int i = 0; i < count; i++) {
            result[i] = source[i];
        }
        return result;
    }
}
