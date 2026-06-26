import java.util.ArrayList;
import java.util.Scanner;

public class Main{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Workout> workouts = new ArrayList<>();

    boolean running = true;
    while (running) {
        System.out.println("1. Log a workout");
        System.out.println("2. View a workout");
        System.out.println("3. Sort workouts");
        System.out.println("4. Delete a workout");
        System.out.println("5. Exit");
        int choice = scanner.nextInt();
        scanner.nextLine();

        switch (choice) {
            case 1:
                try {
                    System.out.println("Enter the workout type (Cardio/Weight Training/Body Weight): ");
                    String workoutType = scanner.nextLine();
                    System.out.println("Enter type of exercise: ");
                    String exercise = scanner.nextLine();
                    System.out.println("Enter the muscle group being worked: ");
                    String muscleGroup = scanner.nextLine();
                    System.out.println("Enter number of reps: ");
                    int reps = Integer.parseInt(scanner.nextLine());
                    System.out.println("Enter number of sets: ");
                    int sets = Integer.parseInt(scanner.nextLine());
                    System.out.println("Enter weight (in lbs): ");
                    int weight = Integer.parseInt(scanner.nextLine());
                    Workout newWorkout = new Workout(workoutType, exercise, muscleGroup, reps, sets, weight);
                    workouts.add(newWorkout);
                } catch (NumberFormatException e) {
                    System.out.println("Invalid input, workout not added");
                }
                break;
            case 2:
                for (Workout w : workouts) {
                    System.out.print(w.getWorkoutType() + ", ");
                    System.out.print(w.getExercise() + ", ");
                    System.out.print(w.getMuscleGroup() + ", ");
                    System.out.print(w.getReps() + ", ");
                    System.out.print(w.getSets() + ", ");
                    System.out.print(w.getWeight());
                    System.out.println();
                }
                break;
            case 3:
                System.out.println("Enter a muscle group to search: ");
                String searchMuscleGroup = scanner.nextLine();
                for (Workout w : workouts) {
                    if (w.getMuscleGroup().equals(searchMuscleGroup)) {
                        System.out.print(w.getWorkoutType() + ", ");
                        System.out.print(w.getExercise() + ", ");
                        System.out.print(w.getMuscleGroup() + ", ");
                        System.out.print(w.getReps() + ", ");
                        System.out.print(w.getSets() + ", ");
                        System.out.print(w.getWeight());
                        System.out.println();
                    }
                }
                break;
            case 4:
                /////
                /// 
            case 5:
                /////
                /// 
        }
    }
    }
}