# Test Plan

The tests are JUnit 4 tests in `src/tests/`.

## Public tests (PublicTests.java)

| Test | Input | Expected output | Actual result |
|---|---|---|---|
| `pub1Guard` | Guard Sam, $15/hr, 6 hours | `Sam (Guard), $15.0/hr, 6.0 hrs per shift`, pay 90.0 | As expected (pass) |
| `pub2HeadGuardPay` | Head guard, $18/hr, 5 hours, $10 bonus | Pay 100.0 | As expected (pass) |
| `pub3StaffedShift` | Shift with a head guard and a guard | Staffed: true | As expected (pass) |
| `pub4TotalHours` | Two guards for 5 hours, then one guard for 4 hours | Total: 14.0 | As expected (pass) |

## Release tests (ReleaseTests.java)

| Test | Input | Expected output | Actual result |
|---|---|---|---|
| `rel1HeadGuardAlone` | Shift with only one head guard | Staffed: false | As expected (pass) |
| `rel2OnlyTrainees` | Shift with two trainees | Staffed: false | As expected (pass) |
| `rel3DoneTraining` | Trainees with 0 and 10 hours left | true false | As expected (pass) |
| `rel4EmptySchedule` | No shifts | Total: 0.0 | As expected (pass) |
