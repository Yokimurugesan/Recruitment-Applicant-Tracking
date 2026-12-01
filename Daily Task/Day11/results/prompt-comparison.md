# Day 11 - Vague vs Specific Prompt Comparison

## Vague Prompt
Create a Student class in Java with student details and methods to access and update them.

## Specific Prompt
Create a Java Student entity with private fields, constructor, getters, setters,
input validation, equals(), hashCode(), and toString(). Use Core Java only.

## Comparison

| Review Area | Vague Prompt | Specific Prompt |
|---|---|---|
| Fields | Public fields | Private fields |
| Encapsulation | Not followed | Followed |
| Constructor | Basic constructor | Initializes fields with validation |
| Getters and setters | Missing | Provided |
| Age validation | Missing | Positive age required |
| Marks validation | Missing | Range 0 to 100 |
| Null validation | Missing | Name and department validated |
| equals() | Missing | Compares studentId |
| hashCode() | Missing | Uses studentId |
| toString() | Missing | Readable representation |

## Conclusion

The vague prompt produced a basic class with limited validation and no
encapsulation. The specific prompt produced a more structured POJO with
validation and object comparison methods.

AI-generated code must still be reviewed before using it.