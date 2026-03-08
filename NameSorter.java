import java.util.Arrays;

public class NameSorter {
    public static void main(String[] args) {

        String[] students = {"Saad", "hamdan", "Sudais", "Sharum", "Ayan"};

        // Sort names alphabetically
        Arrays.sort(students);

        System.out.println("Names after sorting:");

        for (int i = 0; i < students.length; i++) {
            System.out.println(students[i]);
        }
    }
}