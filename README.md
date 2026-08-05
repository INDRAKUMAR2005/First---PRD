# Campus Placement Checker & Learning Productivity Tracker (PRD Projects)

Student Name: Indrakumar.M  
Email: indrakumar2005@gmail.com  
Team Number: 10  
GitHub Username: INDRAKUMAR2005  
Repository URL: https://github.com/INDRAKUMAR2005/First---PRD.git  

---

## Project 2: second PRD/Learning-Streak-Productivity-Tracker (Requirement 15)

NAME : Indrakumar.M  
EMAIL: indrakumar2005@gmail.com  
REPOSITORY URL: https://github.com/INDRAKUMAR2005/First---PRD.git  
ASSIGNED REQUIREMENT NUMBER: 15  
PROJECT TITLE: second PRD/Learning-Streak-Productivity-Tracker  
REQUIRED FILES STATUS: Completed  
HARD-CODED VALUES STATUS: Completed  
RUNTIME INPUT STATUS: Completed  
PROGRAM STATUS: Completed  
OUTPUT STATUS: Completed  
EXPLANATION STATUS: Completed  
SUBMISSION TIME: August 5, 2026, 7 PM  
FINAL STATUS: Completed  

### Project Summary

#### What the project does:
This program tracks a student's daily study habits over seven days. It counts fully completed, partially completed, missed, and productive days. It also shows totals, averages, streaks, and a final consistency score.

#### Hard-coded values used:
I used these values inside the program for each day (1 to 7):
- Day 1: Learning=true, Practice=true, Homework=true, Problems=6, Study Hours=2.2
- Day 2: Learning=true, Practice=true, Homework=true, Problems=5, Study Hours=2.0
- Day 3: Learning=true, Practice=false, Homework=false, Problems=3, Study Hours=1.0
- Day 4: Learning=false, Practice=false, Homework=false, Problems=0, Study Hours=0.0
- Day 5: Learning=true, Practice=true, Homework=true, Problems=7, Study Hours=2.5
- Day 6: Learning=true, Practice=true, Homework=false, Problems=4, Study Hours=1.8
- Day 7: Learning=false, Practice=false, Homework=false, Problems=0, Study Hours=0.0

#### Java concepts used:
- variables, data types, while loop, switch-case, conditions, and basic output printing.

#### Data types used:
- boolean, int, double, and String.

#### Arithmetic operators used:
- + for addition
- / for division
- * for multiplication

#### Assignment operators used:
- = and +=

#### Relational operators used:
- <=, >=, >, and <

#### Logical operators used:
- && and ||

#### Unary operators used:
- ++

#### Ternary operator usage:
- I used it to choose between Day and Days for my streak: (maxStreak == 1) ? "Day" : "Days"

#### Conditions used:
- if-else blocks for checking day completion status, checking productivity, updating streaks, and calculating consistency category.

#### Loop used:
- while loop.

#### Number of value sets tested:
- 2 (Value Set A and Value Set B)

#### Whether the program works:
- Yes, it compiles and runs without any errors.

#### Whether output screenshots are uploaded:
- Yes, output-1.png and output-2.png are uploaded in the design-output/ folder.

#### One difficulty faced:
- Keeping track of the longest streak when the current streak resets to 0.

#### One error corrected:
- Corrected double division by casting the count variable to double before division.

#### One learning from the activity:
- I learned how to process data dynamically day by day inside a loop without using arrays.

---

## Project 1: first PRD/HireReady — Campus Placement Application Checker

NAME : Indrakumar.M  
EMAIL: indrakumar2005@gmail.com  
REPOSITORY URL: https://github.com/INDRAKUMAR2005/First---PRD.git  
ASSIGNED REQUIREMENT NUMBER: Eligibility Checker  
PROJECT TITLE: first PRD/HireReady  
REQUIRED FILES STATUS: Completed  
HARD-CODED VALUES STATUS: Completed  
RUNTIME INPUT STATUS: Completed  
PROGRAM STATUS: Completed  
OUTPUT STATUS: Completed  
EXPLANATION STATUS: Completed  
SUBMISSION TIME: Completed  
FINAL STATUS: Completed  

HireReady is a simple Java console application I built to check if a student is eligible to apply for campus placement drives. It stores a student's academic profile and checks it against eligibility rules in a specific order, then prints a report showing whether they can apply or what they need to fix first.

The project is built using only basic Java concepts like variables, data types, operators, and if-else conditions. There are no loops, arrays, custom classes, custom methods, Scanner, or exception handling.

### Team Details
- **Team Name**: 10
- **Team Lead**: INDRAKUMAR
- **Team Members**: 
  1. INDRAKUMAR

### Contribution Table
| Member Name | Responsibility | Work Completed | Commit Message |
|-------------|----------------|----------------|----------------|
| INDRAKUMAR | Developer | Initialized folders, created candidate variables, implemented calculations, priority checks, and verified all test cases. | "Complete HireReady placement checker application" |

### Test Result Table
I tested the program manually by editing the hardcoded variable values in `Main.java` and running it 11 times. Here are the results:

| Test ID | Scenario | Expected Result | Actual Result | Status |
|---------|----------|-----------------|---------------|--------|
| **TC-01** | All requirements satisfied | Eligible to Apply | Eligible to Apply | Passed |
| **TC-02** | Degree percentage below 60 | Not Eligible | Not Eligible | Passed |
| **TC-03** | Active backlogs present | Not Eligible | Not Eligible | Passed |
| **TC-04** | Invalid graduation year | Not Eligible | Not Eligible | Passed |
| **TC-05** | Aptitude below 60% | Not Eligible | Not Eligible | Passed |
| **TC-06** | Coding below 70% | Not Eligible | Not Eligible | Passed |
| **TC-07** | Communication below 60 | Not Eligible | Not Eligible | Passed |
| **TC-08** | Project incomplete | Application On Hold | Application On Hold | Passed |
| **TC-09** | Profile not verified | Application On Hold | Application On Hold | Passed |
| **TC-10** | Exact boundary values | Eligible to Apply | Eligible to Apply | Passed |
| **TC-11** | Multiple failed conditions | Not Eligible (First failure displayed) | Not Eligible (First failure displayed) | Passed |

### Project Summary

#### What We Built
A basic Java console application that takes candidate information, calculates assessment percentages, checks them against minimum criteria, and reports whether the application is eligible, on hold, or rejected.

#### Java Concepts Used
- Basic data types (`int`, `double`, `boolean`, `String`)
- Math operators and logical operators (`&&`, `||`, `!`)
- Explicit type casting `(double)` to handle decimals
- `if`, `else if`, and `else` statements for decision making

#### Calculation Implemented
- **Aptitude Percentage**: `(double) aptitudeCorrectAnswers / aptitudeTotalQuestions * 100`
- **Coding Percentage**: `(double) codingTestCasesPassed / codingTotalTestCases * 100`
I cast the correct answers to a `double` first so that the division preserves decimal places instead of rounding down to `0`.

#### Most Difficult Condition
Checking the graduation year criteria. I had to use a compound condition with logical AND (`&&`) to make sure the year falls exactly between 2025 and 2027:
`graduationYear >= 2025 && graduationYear <= 2027`

#### Integer Division Issue
When dividing two integers like `38 / 50` in Java, the output is `0` because it drops the decimals. Multiplying by `100` still gives `0.0`. I fixed this by casting the first integer to `(double)` before division, which yields `76.0`.

#### Boundary Value Learned
Using `>=` and `<=` instead of `>` and `<` is very important. This ensures students who have the exact minimum score required (like 60% aptitude or 70% coding) are correctly accepted.

#### Logical Error Corrected
At first, the program checked conditions out of order. If a student failed multiple criteria (e.g. low degree and active backlogs), the program would print the backlog error first instead of the degree error. I fixed this by arranging the `if-else` blocks in the exact priority order specified by the company.

#### Team Collaboration
I worked on this project alone, handling everything from set up, code logic, manual testing, formatting the output, and writing the documentation.

#### Next Feature
When loops and arrays are introduced, I would like to upgrade the code to process a whole batch of students at once instead of manually editing variables for a single student.

### Individual Reflection

#### Profile: INDRAKUMAR
- **Role**: Developer
- **My main contribution**: Wrote the entire codebase, implemented calculations, priority checks, and verified the 11 test cases.
- **One variable I created**: `activeBacklogs`
- **One data type I selected**: `double` (for degreePercentage)
- **One calculation I explained**: Integer division casting using `(double)`
- **One Boolean expression I created**: `backlogEligible = activeBacklogs == 0`
- **One condition I implemented**: `if (applicationEligible)`
- **One test case I executed**: TC-10 (Exact boundary values)
- **One mistake I identified**: Division truncation returning 0% for test results due to integer division.
- **One thing I learned**: How check priority impacts the reported error in multi-failure scenarios.
- **One improvement I will make**: Implement interactive Scanner input for candidates.

### Completion Checklist
- [x] The project folder is named `HireReady`
- [x] README.md is completed
- [x] src/Main.java exists
- [x] output/sample-output.txt exists
- [x] The program compiles successfully
- [x] The program runs without Scanner
- [x] All candidate details are stored
- [x] Appropriate data types are used
- [x] Aptitude percentage is calculated
- [x] Coding percentage is calculated
- [x] Casting is used before division
- [x] Arithmetic, relational, and logical operators are used
- [x] Boolean expressions and compound conditions are used
- [x] if, else if, and else are used
- [x] One application status and next action are displayed
- [x] All mandatory test cases are completed
- [x] Boundary values are tested
- [x] Test results are documented
- [x] Contributions are documented
- [x] Commits pushed to GitHub

### Final Submission
- **Team Name**: 10
- **Team Lead**: INDRAKUMAR
- **GitHub Repository URL**: https://github.com/INDRAKUMAR2005/First---PRD.git
- **Total Team Members**: 1
- **Total Commits**: 5
- **Total Test Cases**: 11
- **Passed Test Cases**: 11
- **Failed Test Cases**: 0
- **Final Project Status**: Complete
