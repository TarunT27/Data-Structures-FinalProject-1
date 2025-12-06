public class Employee implements Comparable<Employee> {
    private String id;
    private String name;
    private double salary;
    private String department;
    private String position;
    private int yearsOfService;

    public Employee() {
    }

    public Employee(String id, String name, double salary, String department, String position, int yearsOfService) {
        this.id = id;
        this.name = name;
        this.salary = salary;
        this.department = department;
        this.position = position;
        this.yearsOfService = yearsOfService;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public int getYearsOfService() {
        return yearsOfService;
    }

    public void setYearsOfService(int yearsOfService) {
        this.yearsOfService = yearsOfService;
    }

    @Override
    public int compareTo(Employee other) {
        return Double.compare(this.salary, other.salary);
    }

    @Override
    public String toString() {
        return "id: " + id + System.lineSeparator() +
                "name: " + name + System.lineSeparator() +
                "salary: " + salary + System.lineSeparator() +
                "department: " + department + System.lineSeparator() +
                "position: " + position + System.lineSeparator() +
                "yearsOfService: " + yearsOfService;
    }
}
