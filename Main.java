import java.util.ArrayList;
import java.util.Scanner;
import java.io.IOException;
import java.io.FileWriter;
import java.io.File;

public class Main{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Workout> workouts = new ArrayList<>();
        File file = new File("workouts.txt");
        if (file.exists()) {
            try {
                Scanner fileScanner = new Scanner(file);
                while (fileScanner.hasNextLine()) {
                    String line = fileScanner.nextLine();
                    String[] parts = line.split(",");
                    String date  = parts[0];
                    String workoutType = parts[1];
                    String exercise = parts[2];
                    String muscleGroup = parts[3];
                    int reps = Integer.parseInt(parts[4]);
                    int sets = Integer.parseInt(parts[5]);
                    int weight = Integer.parseInt(parts[6]);
                    Workout loadedWorkout = new Workout(date, workoutType, exercise, muscleGroup, reps, sets, weight);
                    workouts.add(loadedWorkout);
                }
                fileScanner.close();
            } catch (Exception e) {
                System.out.println("Error loading file");
            }
        }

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
                    System.out.println("Enter a date(Mon-DD-YY): ");
                    String date = scanner.nextLine();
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
                    Workout newWorkout = new Workout(date, workoutType, exercise, muscleGroup, reps, sets, weight);
                    workouts.add(newWorkout);
                } catch (NumberFormatException e) {
                    System.out.println("Invalid input, workout not added");
                }
                break;
            case 2:
                for (Workout w : workouts) {
                    System.out.print(w.getDate() + ", ");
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
                        System.out.print(w.getDate() + ", ");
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
                System.out.println("Enter a workout date to delete: ");
                String deleteWorkout = scanner.nextLine();
                for (Workout w : workouts) {
                    if (w.getDate().equals(deleteWorkout)) {
                        workouts.remove(w);
                        break;
                    }
                }
                break;
            case 5:
                try {
                    FileWriter writer = new FileWriter("workouts.txt");
                    for (Workout w : workouts) {
                        writer.write(w.getDate() + "," + w.getWorkoutType() + "," + w.getExercise() + "," + w.getMuscleGroup() + "," + w.getReps() + "," + w.getSets() +  "," + w.getWeight() + "\n");
                    }
                    writer.close();
                } catch (IOException e) {
                    System.out.println("Error saving file");
                }
                 running = false;
                 break;
                default:
            }
        }
    }
}