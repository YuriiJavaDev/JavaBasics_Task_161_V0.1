package com.yurii.pavlenko;

/**
 * Processes drone commands using modern switch expression syntax.
 */
public class Solution {
    public static void main(String[] args) {
        // Initial drone command
        String droneCommand = "pause";

        // Modern switch expression for status mapping
        String droneStatusMessage = switch (droneCommand) {
            case "start" -> "Launching!";
            case "stop" -> "Stopping!";
            case "pause" -> "Pausing...";
            default -> "Unknown command";
        };

        // Output the operational status
        System.out.println("Drone Status: " + droneStatusMessage);
    }
}