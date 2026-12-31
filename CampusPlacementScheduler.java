import java.util.Scanner;

class Student {
    int id;
    String name, skills;
    double cgpa;
    int slot = -1;

    Student(int id, String name, double cgpa, String skills) {
        this.id = id;
        this.name = name;
        this.cgpa = cgpa;
        this.skills = skills;
    }
}

public class CampusPlacementScheduler {
    static Student[] students = new Student[100];
    static int n;

    // MODULE 1: Linear Search - O(n)
    static int search(int id) {
        for (int i = 0; i < n; i++) {
            if (students[i].id == id)
                return i;
        }
        return -1;
    }

    // MODULE 1 and 3: Bubble Sort - O(n^2)
    static void sortStudents() {
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (students[j].cgpa < students[j + 1].cgpa) {
                    Student temp = students[j];
                    students[j] = students[j + 1];
                    students[j + 1] = temp;
                }
            }
        }
    }

    // MODULE 2: Recursion - O(n)
    static int countEligible(int index, double cutoff) {
        if (index == n)
            return 0; // Base case

        int current = students[index].cgpa >= cutoff ? 1 : 0;
        return current + countEligible(index + 1, cutoff);
    }

    // MODULE 3: Array traversal
    static void displayStudents() {
        System.out.println("\nID\tName\tCGPA\tSkills\t\tSlot");
        for (int i = 0; i < n; i++) {
            System.out.println(students[i].id + "\t" +
                students[i].name + "\t" +
                students[i].cgpa + "\t" +
                students[i].skills + "\t\t" +
                students[i].slot);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("CAMPUS PLACEMENT SCHEDULER");
        System.out.print("Enter number of students (1-100): ");
        n = sc.nextInt();

        if (n < 1 || n > 100) {
            System.out.println("Invalid number of students.");
            sc.close();
            return;
        }

        for (int i = 0; i < n; i++) {
            System.out.println("\nStudent " + (i + 1));
            System.out.print("Enter ID: ");
            int id = sc.nextInt();

            System.out.print("Enter name (one word): ");
            String name = sc.next();

            System.out.print("Enter CGPA: ");
            double cgpa = sc.nextDouble();

            System.out.print("Enter skills (one word): ");
            String skills = sc.next();

            students[i] = new Student(id, name, cgpa, skills);
        }

        System.out.print("\nEnter company CGPA cutoff: ");
        double cutoff = sc.nextDouble();

        int choice;
        do {
            System.out.println("\n1. Display Students");
            System.out.println("2. Search Student by ID");
            System.out.println("3. Sort by CGPA");
            System.out.println("4. Count Eligible Students");
            System.out.println("5. Allocate Interview Slots");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    displayStudents();
                    break;

                case 2:
                    System.out.print("Enter Student ID: ");
                    int id = sc.nextInt();
                    int pos = search(id);

                    if (pos == -1)
                        System.out.println("Student not found.");
                    else
                        System.out.println("Found: " +
                            students[pos].name + ", CGPA: " +
                            students[pos].cgpa);
                    break;

                case 3:
                    sortStudents();
                    System.out.println("Students sorted by CGPA.");
                    displayStudents();
                    break;

                case 4:
                    System.out.println("Eligible students: " +
                        countEligible(0, cutoff));
                    break;

                case 5:
                    int slot = 1;
                    for (int i = 0; i < n; i++) {
                        if (students[i].cgpa >= cutoff) {
                            students[i].slot = slot++;
                            System.out.println(students[i].name +
                                " - Interview Slot " +
                                students[i].slot);
                        } else {
                            students[i].slot = -1;
                        }
                    }
                    break;

                case 0:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 0);

        sc.close();
    }
}
