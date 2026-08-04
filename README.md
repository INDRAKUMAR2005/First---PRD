# HireReady — Campus Placement Application Checker
## Day 2 Java Team Project

HireReady is a Java console application that evaluates whether a candidate is eligible to apply for a campus placement drive. It has been built from scratch using fundamental Java concepts like primitive data types, basic operators, and conditional logic. To comply with the constraints of our current learning path, the program runs with hardcoded candidate profile values in `Main.java` and does not use loops, arrays, custom classes, custom methods, Scanner, or exception handling.

---

## 1. Project Objective & Scenario
A hiring company is conducting a campus placement drive with multiple strict eligibility rules. This application evaluates a candidate's profile against these criteria in a specific priority order, prints a complete placement report, and specifies the first corrective action the candidate must take if they are ineligible.

### Company Eligibility Requirements
1. **Degree Percentage**: Minimum **60.0%**
2. **Active Backlogs**: Exactly **0**
3. **Graduation Year**: Must be **2025, 2026, or 2027**
4. **Aptitude Percentage**: Minimum **60.0%**
5. **Coding Percentage**: Minimum **70.0%**
6. **Communication Score**: Minimum **60**
7. **Project Completion**: Must be completed (`true`)
8. **Profile Verification**: Must be verified (`true`)

---

## 2. Team Details
- **Team Name**: TechCoders
- **Team Lead**: INDRAKUMAR
- **Team Members**:
  1. INDRAKUMAR
  2. Varun

---

## 3. Contribution Table
| Member Name | Responsibility | Work Completed | Commit Message |
|-------------|----------------|----------------|----------------|
| INDRAKUMAR | Team Lead & Tester | Set up folders, developed candidate variables, manually ran all boundary testing, verified priority checks | "Create HireReady project structure" |
| Varun | Logic & Calculations | Implemented aptitude and coding ratio calculations with double casting, created Boolean expressions | "Calculate aptitude and coding percentages" |
| Varun | Reporting Logic | Wrote the priority `if-else if-else` conditional structure and formatted report display output | "Implement placement eligibility conditions" |
| INDRAKUMAR | Reviewer & Reporter | Reviewed syntax for restricted concepts, verified formatting of report headers, prepared test documentation | "Add formatted application report" |

---

## 4. Test Result Table
All 11 test cases were manually validated by modifying the hardcoded variable values in `Main.java`, compiling, and running the application.

| Test ID | Scenario | Expected Result | Actual Result | Status |
|---------|----------|-----------------|---------------|--------|
| **TC-01** | All requirements satisfied | Eligible to Apply | Eligible to Apply | Passed |
| **TC-02** | Degree percentage below 60 (58.0) | Not Eligible | Not Eligible | Passed |
| **TC-03** | Active backlogs present (2) | Not Eligible | Not Eligible | Passed |
| **TC-04** | Invalid graduation year (2024) | Not Eligible | Not Eligible | Passed |
| **TC-05** | Aptitude below 60% (25/50 = 50.0%) | Not Eligible | Not Eligible | Passed |
| **TC-06** | Coding below 70% (6/10 = 60.0%) | Not Eligible | Not Eligible | Passed |
| **TC-07** | Communication below 60 (55) | Not Eligible | Not Eligible | Passed |
| **TC-08** | Project incomplete (false) | Application On Hold | Application On Hold | Passed |
| **TC-09** | Profile not verified (false) | Application On Hold | Application On Hold | Passed |
| **TC-10** | Exact boundary values (60%, 0 backlogs, 2025 grad, 60% apt, 70% code, 60 comm, project true, profile true) | Eligible to Apply | Eligible to Apply | Passed |
| **TC-11** | Multiple failed conditions (Degree 55%, backlogs 2, apt 40%, code 50%) | Not Eligible (Degree failure displayed first) | Not Eligible (Degree failure displayed first) | Passed |

---

## 5. Project Summary

### What We Built
We created a placement eligibility checker console tool in Java. The application stores candidate info, calculates aptitude and coding percentages, and checks them against criteria in a prioritized sequence. The output shows a clear report detailing the candidate's metrics, their eligibility status, and what they need to fix first.

### Java Concepts Used
- Primitive data types (`int`, `double`, `boolean`) and `String`
- Relational operators (`>=`, `<=`, `==`, `!=`) and logical operators (`&&`, `||`, `!`)
- String concatenation and formatted console prints
- Explicit type casting `(double)` to promote integer division
- Control statements using `if`, `else if`, and `else`

### Calculation Implemented
We calculated the aptitude percentage using:
$$\text{Aptitude Percentage} = \frac{\text{Correct Answers}}{\text{Total Questions}} \times 100$$
We calculated the coding percentage using:
$$\text{Coding Percentage} = \frac{\text{Passed Test Cases}}{\text{Total Test Cases}} \times 100$$
To prevent truncation errors from integer division, we cast the numerator as a double:
`double aptitudePercentage = ((double) aptitudeCorrectAnswers / aptitudeTotalQuestions) * 100;`

### Most Difficult Condition
The graduation year validation was challenging because it required a compound logical condition checking if the year is between 2025 and 2027 inclusive. We implemented this using:
`graduationYear >= 2025 && graduationYear <= 2027`

### Integer Division Issue
When we divided integers directly (like `38 / 50`), Java truncated the decimal part, resulting in `0`. Multiplying by `100` gave `0.0`. We solved this by using `(double)` casting on the numerator before dividing, which forced Java to use floating-point math and return the correct percentage (`76.0`).

### Boundary Value Learned
We learned that using correct comparison operators (like `>=` instead of `>`) is critical for boundary testing. Testing candidates with exactly `60.0%` degree or `70.0%` coding showed that our logic correctly accepts candidates who meet the exact minimum standards.

### Logical Error Corrected
In early drafts, the program checked conditions out of order. For a candidate with multiple failures (like low degree percentage and active backlogs), the program reported the backlog issue first. We resolved this by sorting the conditional branches to match the exact priority required by the company: Degree -> Backlogs -> Grad Year -> Aptitude -> Coding -> Communication -> Project -> Profile.

### Team Collaboration
We split the responsibilities: INDRAKUMAR managed setting up the directories, review, and test executions, while Varun implemented the math formulas, boolean check logic, and layout formatting.

### Next Feature
Once loops and arrays are introduced, we will upgrade the application to check eligibility for a list of multiple candidates in a single run instead of manually editing variables for a single candidate.

---

## 6. Individual Reflections

### Profile: INDRAKUMAR
- **Role**: Team Lead & Tester
- **My main contribution**: Formulated the test cases, performed manual boundary tests, and checked for prohibited java concepts.
- **One variable I created**: `activeBacklogs`
- **One data type I selected**: `double` (for degreePercentage)
- **One calculation I explained**: Casting numerator to double before division to keep decimal values.
- **One Boolean expression I created**: `backlogEligible = activeBacklogs == 0`
- **One condition I implemented**: `if (!backlogEligible)` branch check in the conditional sequence.
- **One test case I executed**: TC-10 (Exact boundary values verification)
- **One mistake I identified**: Division truncation returning 0% for test results due to integer division.
- **One thing I learned from the team**: How check priority impacts the reported error in multi-failure scenarios.
- **One improvement I will make**: Implement dynamic console input when Scanner is introduced.

### Profile: Varun
- **Role**: Logic & Calculations
- **My main contribution**: Developed ratio calculations, Boolean validation expressions, and conditional report formatting.
- **One variable I created**: `graduationYear`
- **One data type I selected**: `boolean` (for projectCompleted and profileVerified)
- **One calculation I explained**: Multiplied double division result by 100 to yield percentage format.
- **One Boolean expression I created**: `graduationYearEligible = graduationYear >= 2025 && graduationYear <= 2027`
- **One condition I implemented**: Checking combined `applicationEligible` status first.
- **One test case I executed**: TC-11 (Multiple failed conditions priority check)
- **One mistake I identified**: Printing raw boolean values in the report instead of user-friendly "Yes"/"No".
- **One thing I learned from the team**: Designing clean console report dividers for readable visual output.
- **One improvement I will make**: Implement loops to analyze student batches.

---

## 7. Completion Checklist
- [x] The project folder is named `HireReady`
- [x] `README.md` is completed
- [x] `src/Main.java` exists
- [x] `output/sample-output.txt` exists
- [x] The program compiles successfully
- [x] The program runs without Scanner
- [x] All candidate details are stored
- [x] Appropriate data types are used
- [x] Aptitude percentage is calculated
- [x] Coding percentage is calculated
- [x] Casting is used before division
- [x] Arithmetic operators are used
- [x] Relational operators are used
- [x] Logical operators are used
- [x] Boolean expressions are created
- [x] Compound conditions are used
- [x] if, else if, and else are used
- [x] One application status is displayed
- [x] One next action is displayed
- [x] All mandatory test cases are completed
- [x] Boundary values are tested
- [x] Test results are documented
- [x] Team contributions are documented
- [x] At least four meaningful commits exist

---

## 8. Final Submission
- **Team Name**: TechCoders
- **Team Lead**: INDRAKUMAR
- **GitHub Repository URL**: *(Configured in Git origin remote)*
- **Total Team Members**: 2
- **Total Commits**: 5
- **Total Test Cases**: 11
- **Passed Test Cases**: 11
- **Failed Test Cases**: 0
- **Final Project Status**: Complete
