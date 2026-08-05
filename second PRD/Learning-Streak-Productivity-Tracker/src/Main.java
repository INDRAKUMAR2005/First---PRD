public class Main {
    public static void main(String[] args) {
        int fullyCompletedDays = 0;
        int partiallyCompletedDays = 0;
        int missedDays = 0;
        int productiveDays = 0;
        int totalProblems = 0;
        double totalHours = 0.0;
        int currentStreak = 0;
        int maxStreak = 0;

        int day = 1;
        while (day <= 7) {
            boolean learn = false;
            boolean practice = false;
            boolean homework = false;
            int problems = 0;
            double hours = 0.0;

            switch (day) {
                case 1:
                    learn = true;
                    practice = true;
                    homework = true;
                    problems = 6;
                    hours = 2.2;
                    break;
                case 2:
                    learn = true;
                    practice = true;
                    homework = true;
                    problems = 5;
                    hours = 2.0;
                    break;
                case 3:
                    learn = true;
                    practice = false;
                    homework = false;
                    problems = 3;
                    hours = 1.0;
                    break;
                case 4:
                    learn = false;
                    practice = false;
                    homework = false;
                    problems = 0;
                    hours = 0.0;
                    break;
                case 5:
                    learn = true;
                    practice = true;
                    homework = true;
                    problems = 7;
                    hours = 2.5;
                    break;
                case 6:
                    learn = true;
                    practice = true;
                    homework = false;
                    problems = 4;
                    hours = 1.8;
                    break;
                case 7:
                    learn = false;
                    practice = false;
                    homework = false;
                    problems = 0;
                    hours = 0.0;
                    break;
            }

            if (problems < 0 || hours < 0.0) {
                System.out.println("ERROR: Invalid input values. Problems solved and study hours cannot be negative.");
                return;
            }

            if (learn && practice && homework) {
                fullyCompletedDays++;
                currentStreak++;
                if (currentStreak > maxStreak) {
                    maxStreak = currentStreak;
                }
            } else {
                currentStreak = 0;
                if (learn || practice || homework) {
                    partiallyCompletedDays++;
                } else {
                    missedDays++;
                }
            }

            if (problems >= 5 && hours >= 2.0) {
                productiveDays++;
            }

            totalProblems += problems;
            totalHours += hours;
            day++;
        }

        double averageStudyHours = totalHours / 7.0;
        double completionPercentage = ((double) fullyCompletedDays / 7.0) * 100.0;

        String consistencyCategory;
        String motivationMessage;

        if (completionPercentage >= 85.0) {
            consistencyCategory = "Excellent";
            motivationMessage = "Outstanding consistency! Keep up the brilliant work.";
        } else if (completionPercentage >= 70.0) {
            consistencyCategory = "Very Good";
            motivationMessage = "Great job! You are maintaining a highly productive routine.";
        } else if (completionPercentage >= 50.0) {
            consistencyCategory = "Good";
            motivationMessage = "Reduce missed days and continue building consistency.";
        } else if (completionPercentage >= 30.0) {
            consistencyCategory = "Fair";
            motivationMessage = "Try to set a fixed schedule to improve your daily learning completion.";
        } else {
            consistencyCategory = "Poor";
            motivationMessage = "Start small. Completing just one activity a day builds the foundation.";
        }

        String streakUnit = (maxStreak == 1) ? "Day" : "Days";

        System.out.println("WEEKLY LEARNING PRODUCTIVITY REPORT\n");
        System.out.println("Fully Completed Days: " + fullyCompletedDays);
        System.out.println("Partially Completed Days: " + partiallyCompletedDays);
        System.out.println("Missed Days: " + missedDays);
        System.out.println("Productive Days: " + productiveDays);
        System.out.println();
        System.out.println("Total Problems Solved: " + totalProblems);
        System.out.printf("Total Study Hours: %.1f\n", totalHours);
        System.out.printf("Average Study Hours: %.2f\n", averageStudyHours);
        System.out.printf("Completion Percentage: %.2f%%\n", completionPercentage);
        System.out.println();
        System.out.println("Longest Successful Streak: " + maxStreak + " " + streakUnit);
        System.out.println();
        System.out.println("Consistency Category: " + consistencyCategory);
        System.out.println("Motivation Message:\n" + motivationMessage);
    }
}
