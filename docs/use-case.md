# Use Case - Calculate grades

**Functional requirement:** the user enters scores for their subjects and the program shows the letter grade for each subject, if it is passed or not, and the average.

**Actor:** student

**Precondition:** the program is started

## Main scenario

1. Program asks how many subjects the student has
2. Student enters the number
3. Program asks for the subject name
4. Student enters the name
5. Program asks for the score (0-100)
6. Student enters the score
7. Program shows the letter grade and if the subject is passed or failed
8. Steps 3-7 repeat for every subject
9. Program shows the average score and the average grade

## Alternative scenarios

- **6a.** Student enters something that is not a number -> program says "Please enter a number!" and asks again (step 5)
- **6b.** Score is less than 0 or more than 100 -> program says "Score must be between 0 and 100!" and asks again (step 5)

## Flow diagram

```mermaid
flowchart TD
    A([Start]) --> B[/Enter number of subjects/]
    B --> C[/Enter subject name/]
    C --> D[/Enter score/]
    D --> E{Is it a number<br/>between 0 and 100?}
    E -- No --> F[Show error] --> D
    E -- Yes --> G[Show letter grade and passed/failed]
    G --> H{More subjects?}
    H -- Yes --> C
    H -- No --> I[Show average score and grade]
    I --> J([End])
```
