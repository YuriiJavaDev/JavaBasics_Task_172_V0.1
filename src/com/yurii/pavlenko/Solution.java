package com.yurii.pavlenko;

/**
 * Cleaning robot manager demonstrating the guaranteed execution of the finally block.
 */
public class Solution {
    public static void main(String[] args) {
        try {
            // Divide 10 tasks by 2 tasks per minute to get the result
            int totalTasks = 10;
            int tasksPerMinute = 2;
            int duration = totalTasks / tasksPerMinute;

            System.out.println("Cleaning time: " + duration + " minutes");

        } finally {
            // This block always executes, regardless of what happens in the try block
            System.out.println("Robot has finished its work. Execution completed.");
        }
    }
}
