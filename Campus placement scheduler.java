import java.util.Scanner;

// CO1 - Classes, Objects and Constructors
class Student {
    int id, slot = -1;
    String name, skills;
    double cgpa;

    Student(int id, String name, double cgpa, String skills) {
        this.id = id;
        this.name = name;
        this.cgpa = cgpa;
        this.skills = skills;
    }
}

public class CampusPlacementScheduler {
    static Student[] s = new Student[100];
    static int n;

    // CO2 - Linear Search
    static int search(int id) {
        for (int i = 0; i < n; i++)
            if (s[i].id == id) return i;
        return -1;
    }

    // CO3 - Bubble Sort
    static void sort() {
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n-i-1; j++)
                if (s[j].cgpa < s[j+1].cgpa) {
                    Student t = s[j];
                    s[j] = s[j+1];
                    s[j+1] = t;
                }
    }

    // CO4 - Recursion
    static int eligible(int i, double cutoff) {
        if (i == n) return 0;
        return (s[i].cgpa >= cutoff ? 1 : 0)
               + eligible(i+1, cutoff);
    }

    // CO2 - Array Traversal
    static void display() {
        System.out.println("ID  Name  CGPA  Skills  Slot");
        for (int i = 0; i < n; i++)
            System.out.println(s[i].id + "  " + s[i].name +
                "  " + s[i].cgpa + "  " + s[i].skills +
                "  " + s[i].slot);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Number of students: ");
        n = sc.nextInt();

        if (n < 1 || n > 100) {
            System.out.println("Invalid number!");
            sc.close();
            return;
        }

        // CO1 - Object Creation
        for (int i = 0; i < n; i++) {
            System.out.print("ID, Name, CGPA, Skills: ");
            s[i] = new Student(sc.nextInt(), sc.next(),
                sc.nextDouble(), sc.next());
        }

        System.out.print("CGPA cutoff: ");
        double cutoff = sc.nextDouble();
        int ch;

        do {
            System.out.println("\n1.Display  2.Search  3.Sort");
            System.out.println("4.Eligible  5.Allocate Slots  0.Exit");
            ch = sc.nextInt();

            switch (ch) {
                case 1:
                    display();
                    break;

                case 2:
                    System.out.print("Enter ID: ");
                    int p = search(sc.nextInt());
                    System.out.println(p == -1 ? "Not Found" :
                        s[p].name + " CGPA: " + s[p].cgpa);
                    break;

                case 3:
                    sort();
                    display();
                    break;

                case 4:
                    System.out.println("Eligible: " +
                        eligible(0, cutoff));
                    break;

                // CO4 - Conditional Statements and Loops
                case 5:
                    int slot = 1;
                    for (int i = 0; i < n; i++) {
                        s[i].slot = s[i].cgpa >= cutoff ? slot++ : -1;
                        if (s[i].slot != -1)
                            System.out.println(s[i].name +
                                " - Slot " + s[i].slot);
                    }
                    break;

                case 0:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        } while (ch != 0);

        sc.close();
    }
}