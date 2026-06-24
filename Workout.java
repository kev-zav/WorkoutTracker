public class Workout {

    private String workoutType;
    private String exercise;
    private String muscleGroup;
    private int reps;
    private int sets;
    private int weight;

    public Workout(String workoutType, String exercise, String muscleGroup, int reps, int sets, int weight) {
        this.workoutType = workoutType;
        this.exercise = exercise;
        this.muscleGroup = muscleGroup;
        this.reps = reps;
        this.sets = sets;
        this.weight = weight;
    }

    public String getWorkoutType() {
        return workoutType;
    }
    public String getExercise() {
        return exercise;
    }
    public String getMuscleGroup() {
        return muscleGroup;
    }
    public int getReps() {
        return reps;
    }
    public int getSets() {
        return sets;
    }
    public int getWeight() {
        return weight;
    }
}