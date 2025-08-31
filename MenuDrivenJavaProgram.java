import java.util.Scanner;

class MenuDrivenJavaProgram {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Menu:");
        System.out.println("1. Grade Evaluation System");
        System.out.println("2. Leap Year Check");
        System.out.println("3. Day of Week");
        System.out.println("4. Identify Default Values of Variables");
        System.out.print("Enter your choice: ");

        int num = sc.nextInt();

        switch (num) {
            case 1:
                gradeEvaluationSystem();
                break;

            case 2:
                leapYearCheck();
                break;

            case 3:
                dayOfWeek();
                break;

            case 4:
                defaultValues();
                break;

            default:
                System.out.println("Invalid Number");
                break;
        }
    }

    public static void gradeEvaluationSystem() {
        int maths = 80;
        int science = 60;
        int history = 50;
        int avgMarks = (maths + science + history) / 3;

        if (avgMarks >= 90) {
            System.out.println("Average Marks: " + avgMarks + "\nGrade A");
        } else if (avgMarks >= 70 && avgMarks < 90) {
            System.out.println("Average Marks: " + avgMarks + "\nGrade B");
        } else if (avgMarks >= 50 && avgMarks < 70) {
            System.out.println("Average Marks: " + avgMarks + "\nGrade C");
        } else if (avgMarks >= 30 && avgMarks < 50) {
            System.out.println("Average Marks: " + avgMarks + "\nGrade D");
        } else {
            System.out.println("Average Marks: " + avgMarks + "\nFail!");
        }
    }

    public static void leapYearCheck() {
        int year = 2020;
        if (year % 4 == 0 && year % 100 != 0 || year % 400 == 0) {
            System.out.println(year + " is a Leap year");
        } else {
            System.out.println(year + " is not a Leap year");
        }
    }

    public static void dayOfWeek() {
        int day = 3;
        switch (day) {
            case 1: System.out.println("Monday"); break;
            case 2: System.out.println("Tuesday"); break;
            case 3: System.out.println("Wednesday"); break;
            case 4: System.out.println("Thursday"); break;
            case 5: System.out.println("Friday"); break;
            case 6: System.out.println("Saturday"); break;
            case 7: System.out.println("Sunday"); break;
            default: System.out.println("Invalid Day");
        }
    }

    public static void defaultValues() {
        byte a = 1;
        short b = 2;
        int c = 5;
        long d = 1561626L;
        float e = 1.2205f;
        double f = 4.494561d;
        char g = 'a';
        boolean h = false;

        System.out.println(a);
        System.out.println(b);
        System.out.println(c);
        System.out.println(d);
        System.out.println(e);
        System.out.println(f);
        System.out.println(g);
        System.out.println(h);
    }
}
