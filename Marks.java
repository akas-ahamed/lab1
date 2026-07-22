import java.util.Scanner;

public class Marks {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int n = input.nextInt();

        // Student IDs: 1 to n
        // Subject IDs:
        // 1 - Mathematics
        // 2 - Chemistry
        // 3 - Physics

        int[][] marks = new int[n + 1][4];

        while (true) {

            System.out.println("\n===== MENU =====");
            System.out.println("1. Add student marks");
            System.out.println("2. Update student mark");
            System.out.println("3. Get average for a subject");
            System.out.println("4. Get average for a student");
            System.out.println("5. Get total mark of a student");
            System.out.println("6. Display Grades");
            System.out.println("7. Exit");

            System.out.print("Enter your choice: ");
            int choice = input.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Student ID: ");
                    int studentId = input.nextInt();

                    if (studentId >= 1 && studentId <= n) {

                        System.out.print("Mathematics: ");
                        marks[studentId][1] = input.nextInt();

                        System.out.print("Chemistry: ");
                        marks[studentId][2] = input.nextInt();

                        System.out.print("Physics: ");
                        marks[studentId][3] = input.nextInt();

                        System.out.println("Marks added successfully.");
                    } else {
                        System.out.println("Invalid Student ID.");
                    }
                    break;

                case 2:

                    System.out.print("Enter Student ID: ");
                    studentId = input.nextInt();

                    System.out.print("Enter Subject ID (1=Math,2=Chem,3=Physics): ");
                    int subjectId = input.nextInt();

                    if (studentId >= 1 && studentId <= n &&
                        subjectId >= 1 && subjectId <= 3) {

                        System.out.print("Enter New Mark: ");
                        marks[studentId][subjectId] = input.nextInt();

                        System.out.println("Mark updated successfully.");
                    } else {
                        System.out.println("Invalid ID.");
                    }

                    break;

                case 3:

                    System.out.print("Enter Subject ID (1=Math,2=Chem,3=Physics): ");
                    subjectId = input.nextInt();

                    if (subjectId >= 1 && subjectId <= 3) {

                        int total = 0;

                        for (int i = 1; i <= n; i++) {
                            total += marks[i][subjectId];
                        }

                        double average = (double) total / n;

                        System.out.println("Subject Average = " + average);

                    } else {
                        System.out.println("Invalid Subject ID.");
                    }

                    break;

                case 4:

                    System.out.print("Enter Student ID: ");
                    studentId = input.nextInt();

                    if (studentId >= 1 && studentId <= n) {

                        int total = marks[studentId][1]
                                + marks[studentId][2]
                                + marks[studentId][3];

                        double average = total / 3.0;

                        System.out.println("Student Average = " + average);

                    } else {
                        System.out.println("Invalid Student ID.");
                    }

                    break;

                case 5:

                    System.out.print("Enter Student ID: ");
                    studentId = input.nextInt();

                    if (studentId >= 1 && studentId <= n) {

                        int total = marks[studentId][1]
                                + marks[studentId][2]
                                + marks[studentId][3];

                        System.out.println("Total Marks = " + total);

                    } else {
                        System.out.println("Invalid Student ID.");
                    }

                    break;

                    case 6:

    System.out.println("\nStudent\tMathematics\tChemistry\tPhysics");

    for (int i = 1; i <= n; i++) {

        System.out.print(i + "\t");

        for (int j = 1; j <= 3; j++) {

            if (marks[i][j] >= 90)
                System.out.print("Grade A\t\t");
            else if (marks[i][j] >= 80)
                System.out.print("Grade B\t\t");
            else if (marks[i][j] >= 70)
                System.out.print("Grade C\t\t");
            else if (marks[i][j] >= 60)
                System.out.print("Grade D\t\t");
            else
                System.out.print("Fail\t\t");
        }

        System.out.println();
    }

               break;


                case 7:

                    System.out.println("Program Ended.");
                    input.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice.");
            }
        }
    }
}