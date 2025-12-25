package openclose;

public class EmployeePartTime implements Employee {

    private String fullname;
    private int hoursWorked;

    public EmployeePartTime(String fullname, int hoursWorked) {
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

        double hourValue = 20000;
        double salary = hourValue * hoursWorked;

        if (hoursWorked > 160) {
            double effortCompensation = 5000;
            int extraDays = hoursWorked - 160;
            salary += effortCompensation * extraDays;
        }

        return salary;
    }
}
