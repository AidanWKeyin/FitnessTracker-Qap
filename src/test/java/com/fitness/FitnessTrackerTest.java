package com.fitness;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class FitnessTrackerTest {

    @Test
    void testLogWorkoutIncreasesCount() {
        FitnessTracker tracker = new FitnessTracker();
        tracker.logWorkout("Running");
        assertEquals(1, tracker.getTotalWorkouts());
    }

    @Test
    void testSetGoalAndCheckGoalReached() {
        FitnessTracker tracker = new FitnessTracker();
        tracker.setGoal(2);
        tracker.logWorkout("Running");
        tracker.logWorkout("Cycling");
        assertTrue(tracker.isGoalReached());
    }

    @Test
    void testLogWorkoutThrowsForInvalidInput() {
        FitnessTracker tracker = new FitnessTracker();
        assertThrows(IllegalArgumentException.class, () -> tracker.logWorkout(""));
    }

    @Test
    void testSetGoalThrowsForNegative() {
        FitnessTracker tracker = new FitnessTracker();
        assertThrows(IllegalArgumentException.class, () -> tracker.setGoal(-5));
    }

    @Test
    void testGetWorkoutsReturnsCopy() {
        FitnessTracker tracker = new FitnessTracker();
        tracker.logWorkout("Running");
        var workouts = tracker.getWorkouts();
        workouts.add("Swimming"); // modify copy
        assertEquals(1, tracker.getTotalWorkouts(),
                "Modifying the returned list should not affect internal data");
    }

}
