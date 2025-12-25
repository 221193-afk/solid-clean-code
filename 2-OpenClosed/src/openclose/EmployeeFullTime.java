package openclose;

public class EmployeeFullTime implements Employee {

    private String fullname;
    private int hoursWorked;

    public EmployeeFullTime(String fullname, int hoursWorked) {
        this.fullname = fullname;
        this.hoursWorked = hoursWorked;
    }

    @Override
    public String getFullname() {
        return fullname;
    }

    @Override
    public int getHoursWorked() {
        return hoursWorked;
    }

    @Override
    public double calculateSalary() {
        double hourValue = 30000;
        return hourValue * hoursWorked;
    }
}
