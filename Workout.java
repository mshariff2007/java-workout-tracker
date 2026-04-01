public class Workout {
    String bodyPart;
    String armType;
    double userWeight;
    double userHeight;
    double liftWeight;
    int reps;

    public Workout(String bodyPart, String armType, double userWeight, double userHeight, double liftWeight, int reps) {
        this.bodyPart = bodyPart;
        this.armType = armType;
        this.userWeight = userWeight;
        this.userHeight = userHeight;
        this.liftWeight = liftWeight;
        this.reps = reps;
    }

    public void showWorkoutPlan() {

        System.out.println();
        System.out.println("Workout Summary");
        System.out.println("Body part: " + bodyPart);
        System.out.println("Weight lifted: " + liftWeight + " lbs");
        System.out.println("Reps: " + reps);
        System.out.println();

        // CHEST
        if (bodyPart.equals("chest")) {
            System.out.println("Recommended workouts:");
            System.out.println("- Incline Smith Machine Press");
            System.out.println("- Dumbbell Press");
            System.out.println("- Pec Flys");
            System.out.println("- Cable Flys");
        }

        // BACK
        else if (bodyPart.equals("back")) {
            System.out.println("Recommended workouts:");
            System.out.println("- T-Bar Row");
            System.out.println("- Lat Pulldown");
            System.out.println("- Seated Cable Row");
            System.out.println("- Pull-Ups");
        }

        // SHOULDERS
        else if (bodyPart.equals("shoulders")) {
            System.out.println("Recommended workouts:");
            System.out.println("- Shoulder Press");
            System.out.println("- Lateral Raises");
            System.out.println("- Rear Delt Fly");
            System.out.println("- Arnold Press");
        }

        // ARMS
        else if (bodyPart.equals("arms")) {

            if (armType.equals("biceps")) {
                System.out.println("Recommended workouts:");
                System.out.println("- Preacher Curl");
                System.out.println("- Barbell Curl");
                System.out.println("- Hammer Curl");
                System.out.println("- Cable Curl");
            }
            else if (armType.equals("triceps")) {
                System.out.println("Recommended workouts:");
                System.out.println("- Tricep Pushdown");
                System.out.println("- Overhead Extension");
                System.out.println("- Skull Crushers");
                System.out.println("- Rope Pushdown");
            }
            else {
                System.out.println("Invalid arm choice.");
                return;
            }
        }

        else {
            System.out.println("Invalid body part.");
            return;
        }

        System.out.println();
        System.out.println("Optimal range: 6-8 reps");
        System.out.println("Tip: Keep reps controlled. No ego lifting.");

        // REP FEEDBACK
        if (reps < 6) {
            System.out.println("Too heavy if your form is breaking.");
        }
        else if (reps > 8) {
            System.out.println("Increase the weight.");
        }
        else {
            System.out.println("Perfect rep range.");
        }

        // WEIGHT FEEDBACK
        if (liftWeight > userWeight * 1.5) {
            System.out.println("This may be too heavy. Keep your reps controlled.");
        }
        else {
            System.out.println("Weight looks solid if form is good.");
        }
    }
}