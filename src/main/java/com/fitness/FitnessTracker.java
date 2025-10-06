package com.fitness;

import java.util.ArrayList;
import java.util.List;

public class FitnessTracker {
    private final List<String> workouts;
    private int totalWorkouts;
    private int goal;

    public FitnessTracker() {
        this.workouts = new ArrayList<>();
        this.totalWorkouts = 0;
        this.goal = 0;
    }

    public void logWorkout(String workout) {
        if (workout == null || workout.isBlank()) {
            throw new IllegalArgumentException("Workout cannot be null or empty");
        }
        workouts.add(workout);
        totalWorkouts++;
    }

    public int getTotalWorkouts() {
        return totalWorkouts;
    }

    public void setGoal(int goal) {
        if (goal < 0) {
            throw new IllegalArgumentException("Goal cannot be negative");
        }
        this.goal = goal;
    }

    public boolean isGoalReached() {
        return totalWorkouts >= goal && goal > 0;
    }

    public List<String> getWorkouts() {
        return new ArrayList<>(workouts);
    }
}
