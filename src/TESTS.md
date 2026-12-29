# Hospital Management System — Test results

**25 of 25 checks passed** on OpenJDK 21. All checks ran in one session. Each space in the Input column separates entries submitted on different lines.

The startup demo creates a doctor with `new Doctor("", 200, "", -1)` and calls `setAge(-5)` on doctor #5. It also changes doctor #4 from Cardiologist to Senior Cardiologist before the menu opens.

| # | Scenario | Input | Expected result | Actual result | Status |
|---:|---|---|---|---|---|
| 1 | IDs and overriding | Startup | Six distinct IDs and the correct subclass output | Patients #1–3 and doctors #4–6 printed their own details. | Pass |
| 2 | Validation | Startup | Invalid constructor values use defaults. An invalid update preserves the age. | Doctor #7 had Unknown, 0, Not assigned and 0.0. Doctor #5 stayed 38. | Pass |
| 3 | List patients | `1` | Three patients with balances | Balances were 5000.0, 3000.0 and 12000.0. | Pass |
| 4 | List doctors | `2` | Three doctors with their specializations | Senior Cardiologist, Neurologist and Surgeon appeared. | Pass |
| 5 | Find by ID | `5 1` | Show the first patient | Patient #1, Arman Nurlanov, age 30. | Pass |
| 6 | Charge | `6 1 2000` | 5000 + 2000 = 7000 | Success. Balance: 7000.0 | Pass |
| 7 | Payment | `7 1 3000` | 7000 − 3000 = 4000 | Success. Balance: 4000.0 | Pass |
| 8 | Overpayment | `7 1 5000` | Reject and keep 4000 | Error: rejected. Balance: 4000.0 | Pass |
| 9 | Invalid charge | `6 1 0` | Reject and keep 4000 | Error: rejected. Balance: 4000.0 | Pass |
| 10 | Invalid charge | `6 1 -10` | Reject and keep 4000 | Error: rejected. Balance: 4000.0 | Pass |
| 11 | Invalid charge | `6 1 NaN` | Reject and keep 4000 | Error: rejected. Balance: 4000.0 | Pass |
| 12 | Invalid charge | `6 1 Infinity` | Reject and keep 4000 | Error: rejected. Balance: 4000.0 | Pass |
| 13 | Invalid payment | `7 1 0` | Reject and keep 4000 | Error: rejected. Balance: 4000.0 | Pass |
| 14 | Invalid payment | `7 1 -10` | Reject and keep 4000 | Error: rejected. Balance: 4000.0 | Pass |
| 15 | Invalid payment | `7 1 NaN` | Reject and keep 4000 | Error: rejected. Balance: 4000.0 | Pass |
| 16 | Invalid payment | `7 1 Infinity` | Reject and keep 4000 | Error: rejected. Balance: 4000.0 | Pass |
| 17 | Update doctor | `8 4 Dermatologist` | Change doctor #4 | Success: specialization updated | Pass |
| 18 | Appointments | `4` | Show the new specialty and linked records | Room 101 showed patient #1 and doctor #4 (Dermatologist). Rooms 205 and 310 showed the other two pairs. | Pass |
| 19 | Departments | `3` | List doctors in their departments | Internal Medicine showed #4 and #5. Surgery showed #6. | Pass |
| 20 | Unknown ID | `5 999` | Report missing person and continue | Error: person not found. Menu returned. | Pass |
| 21 | Unknown ID | `6 999` | Report missing patient and continue | Error: patient not found. Menu returned. | Pass |
| 22 | Unknown ID | `8 999` | Report missing doctor and continue | Error: doctor not found. Menu returned. | Pass |
| 23 | Invalid menu choice | `abc` | Reject and continue | Error: invalid menu option. Menu returned. | Pass |
| 24 | Invalid menu choice | `9` | Reject and continue | Error: invalid menu option. Menu returned. | Pass |
| 25 | Exit | `0` | Stop normally | Goodbye! Exit code 0. | Pass |

## Repeat the test

From the folder containing the eight Java files, run `javac *.java` and then `java Main`. These files use the default package. Paste the following input when the menu appears.

```text
1
2
5
1
6
1
2000
7
1
3000
7
1
5000
6
1
0
6
1
-10
6
1
NaN
6
1
Infinity
7
1
0
7
1
-10
7
1
NaN
7
1
Infinity
8
4
Dermatologist
4
3
5
999
6
999
8
999
abc
9
0
```

<details>
<summary>Console output with repeated menu listings removed</summary>

```text
===== HOSPITAL MANAGEMENT SYSTEM =====
--- All people (overriding demo) ---
Patient #1
  Name: Arman Nurlanov, Age: 30
  Diagnosis: Hypertension
  Balance: 5000.0
Patient #2
  Name: Dana Serikova, Age: 25
  Diagnosis: Migraine
  Balance: 3000.0
Patient #3
  Name: Timur Aliyev, Age: 41
  Diagnosis: Appendicitis
  Balance: 12000.0
Doctor #4
  Name: Daniyar Akhmetov, Age: 45
  Specialization: Cardiologist
  Salary: 600000.0
Doctor #5
  Name: Aigerim Sadykova, Age: 38
  Specialization: Neurologist
  Salary: 550000.0
Doctor #6
  Name: Ruslan Kim, Age: 50
  Specialization: Surgeon
  Salary: 700000.0
--- Specialization change demo ---
Appointment: Date: 12.01.2027, Time: 10:00, Room: 101
  Patient: ID: 1, Name: Arman Nurlanov, Age: 30, Diagnosis: Hypertension, Balance: 5000.0
  Doctor: ID: 4, Name: Daniyar Akhmetov, Age: 45, Specialization: Cardiologist, Salary: 600000.0
Appointment: Date: 12.01.2027, Time: 10:00, Room: 101
  Patient: ID: 1, Name: Arman Nurlanov, Age: 30, Diagnosis: Hypertension, Balance: 5000.0
  Doctor: ID: 4, Name: Daniyar Akhmetov, Age: 45, Specialization: Senior Cardiologist, Salary: 600000.0
--- Validation demo ---
ID: 7, Name: Unknown, Age: 0, Specialization: Not assigned, Salary: 0.0
Age after setAge(-5): 38
Choose: Patient #1
  Name: Arman Nurlanov, Age: 30
  Diagnosis: Hypertension
  Balance: 5000.0
Patient #2
  Name: Dana Serikova, Age: 25
  Diagnosis: Migraine
  Balance: 3000.0
Patient #3
  Name: Timur Aliyev, Age: 41
  Diagnosis: Appendicitis
  Balance: 12000.0
Choose: Doctor #4
  Name: Daniyar Akhmetov, Age: 45
  Specialization: Senior Cardiologist
  Salary: 600000.0
Doctor #5
  Name: Aigerim Sadykova, Age: 38
  Specialization: Neurologist
  Salary: 550000.0
Doctor #6
  Name: Ruslan Kim, Age: 50
  Specialization: Surgeon
  Salary: 700000.0
Choose: ID: Patient #1
  Name: Arman Nurlanov, Age: 30
  Diagnosis: Hypertension
  Balance: 5000.0
Choose: Patient ID: Amount: Success. Balance: 7000.0
Choose: Patient ID: Amount: Success. Balance: 4000.0
Choose: Patient ID: Amount: Error: rejected. Balance: 4000.0
Choose: Patient ID: Amount: Error: rejected. Balance: 4000.0
Choose: Patient ID: Amount: Error: rejected. Balance: 4000.0
Choose: Patient ID: Amount: Error: rejected. Balance: 4000.0
Choose: Patient ID: Amount: Error: rejected. Balance: 4000.0
Choose: Patient ID: Amount: Error: rejected. Balance: 4000.0
Choose: Patient ID: Amount: Error: rejected. Balance: 4000.0
Choose: Patient ID: Amount: Error: rejected. Balance: 4000.0
Choose: Patient ID: Amount: Error: rejected. Balance: 4000.0
Choose: Doctor ID: New specialization: Success: specialization updated
Choose: Appointment: Date: 12.01.2027, Time: 10:00, Room: 101
  Patient: ID: 1, Name: Arman Nurlanov, Age: 30, Diagnosis: Hypertension, Balance: 4000.0
  Doctor: ID: 4, Name: Daniyar Akhmetov, Age: 45, Specialization: Dermatologist, Salary: 600000.0
Appointment: Date: 13.01.2027, Time: 11:30, Room: 205
  Patient: ID: 2, Name: Dana Serikova, Age: 25, Diagnosis: Migraine, Balance: 3000.0
  Doctor: ID: 5, Name: Aigerim Sadykova, Age: 38, Specialization: Neurologist, Salary: 550000.0
Appointment: Date: 14.01.2027, Time: 09:00, Room: 310
  Patient: ID: 3, Name: Timur Aliyev, Age: 41, Diagnosis: Appendicitis, Balance: 12000.0
  Doctor: ID: 6, Name: Ruslan Kim, Age: 50, Specialization: Surgeon, Salary: 700000.0
Choose: Department: Internal Medicine
  ID: 4, Name: Daniyar Akhmetov, Age: 45, Specialization: Dermatologist, Salary: 600000.0
  ID: 5, Name: Aigerim Sadykova, Age: 38, Specialization: Neurologist, Salary: 550000.0
Department: Surgery
  ID: 6, Name: Ruslan Kim, Age: 50, Specialization: Surgeon, Salary: 700000.0
Choose: ID: Error: person not found
Choose: Patient ID: Error: patient not found
Choose: Doctor ID: Error: doctor not found
Choose: Error: invalid menu option
Choose: Error: invalid menu option
Choose: Goodbye!
```
</details>
