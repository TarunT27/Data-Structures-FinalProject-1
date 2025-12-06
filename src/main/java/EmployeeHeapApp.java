import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class EmployeeHeapApp {
    public static void main(String[] args) {
        String inputFile = "Employee.txt";
        String outputFile = "SortedEmployee.txt";
        Employee[] employees = readEmployeesFromFile(inputFile);
        if (employees.length == 0) {
            System.out.println("No employees to sort.");
            return;
        }
        heapSort(employees);
        writeEmployeesToFile(outputFile, employees);
        System.out.println("Sorted employees written to " + outputFile);
    }

    public static Employee[] readEmployeesFromFile(String filename) {
        List<Employee> list = new ArrayList<>();
        try {
            List<String> lines = Files.readAllLines(Path.of(filename));
            for (int i = 0; i + 5 < lines.size(); i += 6) {
                String id = lines.get(i).trim();
                String name = lines.get(i + 1).trim();
                double salary = Double.parseDouble(lines.get(i + 2).trim());
                String department = lines.get(i + 3).trim();
                String position = lines.get(i + 4).trim();
                int yearsOfService = Integer.parseInt(lines.get(i + 5).trim());
                list.add(new Employee(id, name, salary, department, position, yearsOfService));
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Invalid number format in file: " + e.getMessage());
        }
        return list.toArray(new Employee[0]);
    }

    public static void writeEmployeesToFile(String filename, Employee[] employees) {
        try (BufferedWriter writer = Files.newBufferedWriter(Path.of(filename))) {
            for (int i = 0; i < employees.length; i++) {
                writer.write(employees[i].getId());
                writer.newLine();
                writer.write(employees[i].getName());
                writer.newLine();
                writer.write(String.valueOf(employees[i].getSalary()));
                writer.newLine();
                writer.write(employees[i].getDepartment());
                writer.newLine();
                writer.write(employees[i].getPosition());
                writer.newLine();
                writer.write(String.valueOf(employees[i].getYearsOfService()));
                if (i < employees.length - 1) {
                    writer.newLine();
                }
            }
        } catch (IOException e) {
            System.out.println("Error writing file: " + e.getMessage());
        }
    }

    public static void heapSort(Employee[] arr) {
        int n = arr.length;
        for (int i = n / 2 - 1; i >= 0; i--) {
            heapify(arr, n, i);
        }
        for (int i = n - 1; i > 0; i--) {
            Employee temp = arr[0];
            arr[0] = arr[i];
            arr[i] = temp;
            heapify(arr, i, 0);
        }
    }

    public static void heapify(Employee[] arr, int n, int i) {
        int largest = i;
        int left = 2 * i + 1;
        int right = 2 * i + 2;
        if (left < n && arr[left].compareTo(arr[largest]) > 0) {
            largest = left;
        }
        if (right < n && arr[right].compareTo(arr[largest]) > 0) {
            largest = right;
        }
        if (largest != i) {
            Employee swap = arr[i];
            arr[i] = arr[largest];
            arr[largest] = swap;
            heapify(arr, n, largest);
        }
    }
}
