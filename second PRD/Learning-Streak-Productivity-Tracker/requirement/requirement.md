Student Name: Indrakumar.M  
Email: indrakumar2005@gmail.com  
Team Number: 10  
GitHub Username: INDRAKUMAR2005  
Assigned Requirement Number: 15  
Project Title: second PRD/Learning-Streak-Productivity-Tracker  

Understanding of the requirement:
I need to write a program that checks a student's learning details for seven days. It will count completed days, missed days, productive days, and calculate streaks, totals, averages, and a final consistency category with a message.

Hard-coded values selected:
I will use hard-coded variables inside my loop to set learning completed, practice completed, homework completed, problems solved, and study hours for each of the 7 days.

Variables and data types planned:
- day: integer for counting days from 1 to 7
- learn, practice, homework: boolean for daily completion
- problems: integer for daily problems solved
- hours: double for daily study hours
- fullyCompletedDays, partiallyCompletedDays, missedDays, productiveDays: integers for counting day categories
- totalProblems: integer for total problems solved
- totalHours: double for total study hours
- currentStreak, maxStreak: integers for tracking the successful streak
- averageStudyHours: double for daily average hours
- completionPercentage: double for completion rate
- consistencyCategory: String for the consistency rank
- motivationMessage: String for the weekly feedback
- streakUnit: String for printing "Day" or "Days"

Outputs expected:
I expect it to print a weekly report showing:
- Fully Completed Days
- Partially Completed Days
- Missed Days
- Productive Days
- Total Problems Solved
- Total Study Hours
- Average Study Hours
- Completion Percentage
- Longest Successful Streak
- Consistency Category
- Motivation Message

Arithmetic operators planned:
- + for adding study hours and problems
- / for calculating averages and percentages
- * for calculating percentages

Assignment operators planned:
- = for setting initial values
- += for accumulating totals and counters

Relational operators planned:
- <= for loop boundary
- >= for checking productive thresholds and consistency ranges
- > for checking if current streak is higher than max streak
- < for detecting negative values

Logical operators planned:
- && for checking fully completed and productive days
- || for checking partially completed days

Unary operators planned:
- ++ for incrementing the day and streak counters

Ternary operator usage:
I will use it to print "Day" or "Days" based on the streak count:
(maxStreak == 1) ? "Day" : "Days"

Conditions required:
- I will check if a day is fully completed, partially completed, or missed.
- I will check if a day is productive.
- I will check if the current streak is the new longest streak.
- I will check the percentage range to select the consistency category and motivation message.
- I will check if any inputs are negative.

Loop selected:
I selected the while loop.

Reason for selecting the loop:
The while loop is very simple to write and control using a basic counter variable.

Validation rules:
If any problems solved or study hours are negative, the program will print an error and stop.

Test value sets planned:
- Test Set A: A high consistency week where the student is very productive.
- Test Set B: A medium consistency week with missed days and zero study hours.
