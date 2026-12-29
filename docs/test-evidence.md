# Scenario test evidence

The assignment requests these input and result scenarios. The application includes a startup demonstration for the billing cases, polymorphism and live doctor reference, and interactive menu paths for lookup, updates and invalid input. A JDK is not available in the current environment, so execution results are recorded as expected outcomes from the implemented logic rather than claimed as a completed run.

| Input / scenario | Expected result | Execution evidence |
|---|---|---|
| Create patient and doctor objects | IDs are unique across both subclasses | Shared `Person.idGenerator` allocates IDs from both constructors. |
| Invalid name or age in constructor | Safe default: `Unknown`, age `0` | Constructor validators choose defaults. |
| Invalid name, age, specialization or salary in setter | Returns `false`; old value remains | Validation occurs before assignment. |
| Charge 2000 to balance 5000 | Balance becomes 7000 | Startup billing demonstration. |
| Pay 3000 from balance 7000 | Balance becomes 4000 | Startup billing demonstration. |
| Pay 5000 from balance 4000 | Rejected; balance remains 4000 | Startup billing demonstration. |
| Zero, negative or nonfinite charge/payment | Rejected; balance unchanged | `Billable` operations reject nonfinite and nonpositive values. |
| Update doctor specialization | Appointment displays the updated value | Startup changes `DOCTORS[0]` after constructing appointment 1, then displays it. |
| Display department / appointment | Correct linked objects and owned details appear | Menu options 3 and 4. |
| Unknown ID or invalid menu input | Error message; menu continues | Menu input validation and lookup paths. |
| Select Exit | Application terminates normally | Menu option 0 exits its loop. |

To capture actual run evidence after installing a JDK, use the README commands and replace this note with the observed console transcript.
