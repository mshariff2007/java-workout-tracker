import java.util.Scanner;

public class WorkoutTracker {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("Hello, welcome to your workout tracker.");
        System.out.println();

        System.out.print("What is your body weight (lbs)? ");
        double userWeight = input.nextDouble();

        System.out.print("What is your height (inches)? ");
        double userHeight = input.nextDouble();
        input.nextLine(); // fix scanner issue

        System.out.println();
        System.out.print("What body part are you training? (chest, back, shoulders, arms): ");
        String bodyPart = input.nextLine().toLowerCase();

        String armType = "";

        if (bodyPart.equals("arms")) {
            System.out.print("Are you training biceps or triceps? ");
            armType = input.nextLine().toLowerCase();
        }

        System.out.print("How much weight are you lifting? ");
        double liftWeight = input.nextDouble();

        System.out.print("How many reps are you doing? ");
        int reps = input.nextInt();

        Workout workout = new Workout(bodyPart, armType, userWeight, userHeight, liftWeight, reps);
        workout.showWorkoutPlan();

        input.close();
    }
}