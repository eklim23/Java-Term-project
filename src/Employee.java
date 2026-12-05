public class Employee {
    public String name;
    public String employeeId;
    public String email;
    public String hireDate;
    public int baseSalary;
    public int remainingLeaveDays;

    protected String getName() {
        return name;
    }

    protected String getEmployeeId() {
        return employeeId;
    }

    protected void checkIn() {
    }

    protected void checkOut() {
        // Implementation for check-out
    }


    protected boolean requestLeave(int days) {
    }

    protected int calculateMonthlyPay() {
        return (Integer) null;
    }

    protected void performDuties() {
        return;
    }

       // +performDuties()* void
}