# HireReady — Campus Placement Application Checker
## Day 2 Java Project

HireReady is a Java console application that checks candidate eligibility for placement drives based on academic and performance criteria.

---

## Team Details
- **Team Name**: 10
- **Team Lead**: INDRAKUMAR
- **Team Members**:
  1. INDRAKUMAR

---

## Contribution Table
| Member Name | Responsibility | Work Completed | Commit Message |
|-------------|----------------|----------------|----------------|
| INDRAKUMAR | Developer | Initialized folders, created candidate variables, implemented calculations, priority checks, and verified all test cases. | "Complete HireReady placement checker application" |

---

## Test Result Table
All 11 test cases were manually validated by running the program with different variable values.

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

---

## Project Summary

### What We Built
A Java console application that stores candidate placement profile data, calculates aptitude and coding percentages, and checks them against company rules in a specific priority order.

### Java Concepts Used
- Primitive data types (`int`, `double`, `boolean`) and `String`
- Relational, Arithmetic, and Logical operators
- Decimal division with explicit `(double)` type casting
- Conditional statements (`if`, `else if`, `else`)

### Calculation Implemented
- **Aptitude Percentage**: `((double) aptitudeCorrectAnswers / aptitudeTotalQuestions) * 100`
- **Coding Percentage**: `((double) codingTestCasesPassed / codingTotalTestCases) * 100`

### Most Difficult Condition
Checking graduation year eligibility, which required a compound condition using `&&` to ensure the year is between 2025 and 2027:
`graduationYear >= 2025 && graduationYear <= 2027`

### Integer Division Issue
Dividing integers directly truncated decimal results to `0.0`. We fixed it by using `(double)` casting on the correct answers before division to ensure precise decimal division.

### Boundary Value Learned
Using `>=` rather than `>` is critical so that candidates meeting the exact minimum values (such as 60% aptitude or 70% coding) are correctly marked as eligible.

### Logical Error Corrected
Ensured priority check logic evaluates criteria in the company's designated order, showing only the first corrective action when multiple conditions fail.

### Team Collaboration
This project was completed individually by setting up project structure, designing check priorities, implementing calculations, testing, and documentation.

### Next Feature
Using loops and arrays to scan and check multiple student profiles in a single execution.

---

## Individual Reflection

### Profile: INDRAKUMAR
- **Role**: Developer
- **My main contribution**: Wrote the entire codebase, implemented calculations, priority checks, and verified the 11 test cases.
- **One variable I created**: `activeBacklogs`
- **One data type I selected**: `double` (for degreePercentage)
- **One calculation I explained**: Integer division casting using `(double)`
- **One Boolean expression I created**: `backlogEligible = activeBacklogs == 0`
- **One condition I implemented**: `if (applicationEligible)`
- **One test case I executed**: TC-10 (Exact boundary values)
- **One mistake I identified**: Missing casting in early runs leading to 0% scores
- **One thing I learned**: How priority order dictates conditional flow
- **One improvement I will make**: Implement interactive Scanner input for candidates

---

## Completion Checklist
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

---

## Final Submission
- **Team Name**: 10
- **Team Lead**: INDRAKUMAR
- **GitHub Repository URL**: https://github.com/INDRAKUMAR2005/First---PRD.git
- **Total Team Members**: 1
- **Total Commits**: 5
- **Total Test Cases**: 11
- **Passed Test Cases**: 11
- **Failed Test Cases**: 0
- **Final Project Status**: Complete
