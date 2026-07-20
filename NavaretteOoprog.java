import java.util.*;

public class NavaretteOoprog{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        do{ 
        System.out.print("===[ GRADE ANALYSIS SYSTEM ]===\n");
        
        int numStudents = readStudentCount(sc);
        
        String[] names = new String[numStudents];
        double[] scores = new double[numStudents];

        inputStudentName(sc, names, scores);
        
        double classAvg = getAvg(scores);
        int passingCount = getPassingCount(scores);
        int failingCount = numStudents - passingCount;
        boolean belowSeventy = classAvg < 70;

        printLetterGrades(names, scores); 
        printTopPerformers(names, scores);

        System.out.printf("\nClass Average: %.2f", classAvg);
        System.out.println("\nNumber of students that passed: " + passingCount);
        System.out.println("Number of students that failed: " + failingCount);
        System.out.println("Is the class average below 70? [ " + belowSeventy + " ]");
        } while (askRunAgain(sc));

        System.out.println("\nProgram ended.");
        sc.close();
    }    

    // Asks user whether or not to run the program
    public static boolean askRunAgain(Scanner sc){ 
        while (true) { 
            System.out.print("\nDo you want to run the program again? [Y/N]: ");
            String input = sc.nextLine().trim().toUpperCase();
            if(input.equals("Y") || input.equals("YES")){
                System.out.println();
                return true;
            } else if(input.equals("N") || input.equals("NO")){
                return false;
            } else {
                System.out.print("ERROR: Please enter Y or N.");
                System.out.println();
            }
        }
    }

    //calls readStudentCount function, asking user to input number of students and returns value.
    public static int readStudentCount(Scanner sc){
        int count = -1;
        while(count <= 0){
            System.out.print("Enter number of students: ");
            if(sc.hasNextInt()){
                count = sc.nextInt();
                if(count<=0){
                    System.out.println("ERROR: Number of students must be greater than 0. Try again.");
                }
            } else {
                System.out.println("ERROR: Please enter a valid whole number.");
                sc.next();
            }
        }
        sc.nextLine();
        return count;
    }

    //asks user to input student names. after entering a name, calls inputStudentScore until the data for the array is sufficient.
    public static void inputStudentName(Scanner sc, String[] names, double[] scores){
        for(int i = 0; i < names.length; i++){
            System.out.print("Enter name for student " + (i+1) + ": ");
            String name = sc.nextLine().trim();
            while(name.isEmpty()){
                if(name.isEmpty()){
                    System.out.print("[ ERROR: Name cannot be empty. ] Enter name again: ");
                }
                name = sc.nextLine().trim();
            }
            names[i] = name;
            scores[i] = inputStudentScore(sc, name);
        }
    }

    //asks user to input student score with validation.
    public static double inputStudentScore(Scanner sc, String name){
        double score = -1;
        boolean valid = false;
        while(!valid){
            System.out.print("Enter score for student " + name + " (0-100, up to 2 decimal places): ");
            if(sc.hasNext("-?\\d{1,3}(\\.\\d{1,2})?")){
                score = Double.parseDouble(sc.next());
                if(score>=0 && score<=100){
                    valid = true;
                } else {
                    System.out.println("ERROR: Number must be between 0 and 100.");
                }
            } else {
                System.out.println("ERROR: Invalid input. Please try again.");
                sc.next();
            }
        }
        sc.nextLine();
        return score;
    }

    //translates scores into letter grades
    public static String translateLetterGrades(double score){
        if(score>=98) return "A+";
        if(score>=92) return "A";
        if(score>=87) return "B+";
        if(score>=81) return "B";
        if(score>=77) return "C+";
        if(score>=71) return "C";
        if(score>=60) return "D";
        return "F";
    }

    //prints user grades based on score input
    public static void printLetterGrades(String[] names, double[] scores){
        System.out.println("\n===[ STUDENT GRADES ]===");
        int nameWidth = 4;
        for(String name : names){
            nameWidth = Math.max(nameWidth, name.length());
        }

        String rowFormat = "%-" + nameWidth + "s %6.2f %-5s%n";
        String headerFormat = "%-" + nameWidth + "s %6s %-5s%n";
        int lineLength = nameWidth + 1 + 6 + 1 + 5;

        System.out.println("-".repeat(lineLength));
        System.out.printf(headerFormat, "Name", "Score", "Grade");
        System.out.println("-".repeat(lineLength));
        for(int i = 0; i < names.length; i++){
            String grade = translateLetterGrades(scores[i]);
            System.out.printf(rowFormat, names[i], scores[i], grade);
        }
        System.out.println("-".repeat(lineLength));
    }

    //calculates class average score
    public static double getAvg(double[] scores){
        double sum = 0;
        for(int i = 0; i<scores.length; i++){
            sum+=scores[i];
        }
        return sum/scores.length;
    }

    //gets number of students who passed
    public static int getPassingCount(double[] scores){
        int count = 0;
        for(int i = 0; i<scores.length; i++){
            if(scores[i]>=60){
                count++;
            }
        }
        return count;
    }

    //prints names and scores of top performers.
    public static void printTopPerformers(String[] names, double[] scores){
        double maxScore = scores[0];
        for (double score : scores) {
            if (score > maxScore) {
                maxScore = score;
            }
        }

        System.out.println("\n===[ TOP PERFORMER(S) ]===");
        System.out.println("Highest Score: " + maxScore);
        for (int i = 0; i < names.length; i++) {
            if (scores[i] == maxScore) {
                System.out.println(names[i] + ": " + scores[i]);
            }
        }
    }
}
