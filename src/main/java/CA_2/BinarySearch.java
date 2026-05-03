package CA_2;

import java.util.ArrayList;

/**
 * Recursive binary search on a list sorted by full name (A–Z).
 * Fills the original BinarySearch class required by the project.
 */
public class BinarySearch {

    private BinarySearch() {
    }

    /**
     * Searches for an employee by full name on a sorted list.
     */
    public static ApplicantRecord searchByName(ArrayList<ApplicantRecord> sortedList, String targetName) {
        if (sortedList == null || sortedList.isEmpty() || targetName == null || targetName.trim().isEmpty()) {
            return null;
        }
        String target = targetName.trim();
        return binarySearch(sortedList, target, 0, sortedList.size() - 1);
    }

    private static ApplicantRecord binarySearch(ArrayList<ApplicantRecord> list, String target, int left, int right) {
        if (left > right) {
            return null;
        }

        int mid = left + (right - left) / 2;
        String midName = list.get(mid).getFullName();
        int comparison = midName.compareToIgnoreCase(target);

        if (comparison == 0) {
            return list.get(mid);
        } else if (comparison < 0) {
            return binarySearch(list, target, mid + 1, right);
        } else {
            return binarySearch(list, target, left, mid - 1);
        }
    }
}
