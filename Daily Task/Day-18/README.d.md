# Normalisation Workshop: `college_registrations` (0NF $\rightarrow$ 3NF)

## 1. Unnormalised (0NF)
Flat spreadsheet with repeating, comma-separated values per row (causes insertion, update, and deletion anomalies).
* **Schema:** `college_registrations(Student_ID, Student_Name, Courses, Faculty_Names, Course_Fees)`

---

## 2. First Normal Form (1NF)
**Rule:** Atomic (single) values per cell; define a Primary Key.
* **Action:** Split comma-separated courses into separate rows.
* **Schema:** `Registrations_1NF(Student_ID [PK], Course_ID [PK], Student_Name, Student_Email, Department, Course_Title, Course_Fee, Faculty_ID, Faculty_Name, Faculty_Email, Semester)`

---

## 3. Second Normal Form (2NF)
**Rule:** In 1NF + remove **Partial Dependencies** (non-key attributes depending on only part of a composite PK).
* **Action:** Split student-only and course-only attributes into separate tables.
* **Tables:**
  * `Students(Student_ID [PK], Student_Name, Student_Email, Department)`
  * `Courses_2NF(Course_ID [PK], Course_Title, Course_Fee, Faculty_ID, Faculty_Name, Faculty_Email)`
  * `Registrations(Registration_ID [PK], Student_ID [FK], Course_ID [FK], Semester)`

---

## 4. Third Normal Form (3NF)
**Rule:** In 2NF + remove **Transitive Dependencies** (non-key attributes depending on other non-key attributes).
* **Action:** `Course_ID` $\rightarrow$ `Faculty_ID` $\rightarrow$ `Faculty_Name, Faculty_Email`. Move faculty details into their own table.
* **Final 3NF Tables:**
  1. `Students(Student_ID [PK], Student_Name, Student_Email, Department)`
  2. `Faculty(Faculty_ID [PK], Faculty_Name, Faculty_Email)`
  3. `Courses(Course_ID [PK], Course_Title, Course_Fee, Faculty_ID [FK])`
  4. `Registrations(Registration_ID [PK], Student_ID [FK], Course_ID [FK], Semester)`

---