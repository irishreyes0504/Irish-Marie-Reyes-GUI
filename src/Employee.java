public class Employee {
    private final String employeeNumber;
    private final String employeeName;
    private final String payCoverage;

    public Employee(String employeeNumber, String employeeName, String payCoverage) {
        this.employeeNumber = employeeNumber;
        this.employeeName = employeeName;
        this.payCoverage = payCoverage;
    }

    public String getEmployeeNumber() { return employeeNumber; }
    public String getEmployeeName() { return employeeName; }
    public String getPayCoverage() { return payCoverage; }
}
