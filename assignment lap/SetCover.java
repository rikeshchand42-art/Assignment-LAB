import java.util.*;

public class SetCover {

    static int[][] stations = {
        {1, 2, 3},
        {4, 5, 6},
        {1, 2, 4, 5},
        {2, 5}
    };

    static String[] names = {"S1", "S2", "S3", "S4"};

    static void greedySetCover() {

        Set<Integer> covered = new HashSet<>();
        List<String> selected = new ArrayList<>();

        System.out.println("Greedy Set Cover:");

        while (covered.size() < 6) {

            int bestStation = -1;
            int maxCover = 0;

            for (int i = 0; i < stations.length; i++) {

                int count = 0;

                for (int ward : stations[i]) {
                    if (!covered.contains(ward)) {
                        count++;
                    }
                }

                if (count > maxCover) {
                    maxCover = count;
                    bestStation = i;
                }
            }

            if (bestStation == -1) {
                break;
            }

            selected.add(names[bestStation]);

            System.out.println("Selected: " + names[bestStation]);

            for (int ward : stations[bestStation]) {
                covered.add(ward);
            }

            System.out.println("Covered wards: " + covered);
        }

        System.out.println("Greedy Result: " + selected);
        System.out.println("Total Stations: " + selected.size());
    }

    static void optimalSetCover() {

        int n = stations.length;
        int minCount = Integer.MAX_VALUE;
        List<String> bestSet = new ArrayList<>();

        for (int mask = 1; mask < (1 << n); mask++) {

            Set<Integer> covered = new HashSet<>();
            List<String> selected = new ArrayList<>();

            for (int i = 0; i < n; i++) {

                if ((mask & (1 << i)) != 0) {

                    selected.add(names[i]);

                    for (int ward : stations[i]) {
                        covered.add(ward);
                    }
                }
            }

            if (covered.size() == 6 &&
                    selected.size() < minCount) {

                minCount = selected.size();
                bestSet = selected;
            }
        }

        System.out.println("\nOptimal Set Cover:");
        System.out.println("Selected Stations: " + bestSet);
        System.out.println("Total Stations: " + minCount);
    }

    public static void main(String[] args) {

        greedySetCover();

        optimalSetCover();
    }
}