Project: Employee Heap Sort

Files
- Employee.java: Employee data model with fields, constructors, getters/setters, compareTo, and toString.
- EmployeeHeapApp.java: Reads employees, sorts with heap sort by salary ascending, writes sorted file.
- Employee.txt: Sample input data (6 lines per employee).
- SortedEmployee.txt: Output generated after running the app.
- Flowchart.txt: ASCII flow of the application steps.

Compile
- javac Employee.java EmployeeHeapApp.java

Run
- java EmployeeHeapApp

Expected Output
- Console: "Sorted employees written to SortedEmployee.txt"
- File SortedEmployee.txt containing employees sorted by salary ascending in the same 6-line format.

Heap Sort in this Project
- Employees are loaded into an array.
- A max heap is built using salary comparison.
- Repeatedly swap the root with the last element and reduce heap size.
- Heapify maintains heap property after each swap.
- Resulting array is in ascending order by salary.

Notes
- Input file must have 6 lines per employee in order: id, name, salary, department, position, yearsOfService.
