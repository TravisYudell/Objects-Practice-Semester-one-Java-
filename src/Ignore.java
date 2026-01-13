public class Ignore {
//Payroll class

    int employeeID;
    double hoursWorked;
    double hourlyRate;

    //constructor
    public Ignore(int ID, double HW){
        employeeID = ID;
        hoursWorked = HW;
        hourlyRate = 10;
    }

    public double getHours( ) {
        return hoursWorked;
    }

    public void setHours( double hours ) {
        hoursWorked = hours;
    }

    public double getRate( ) {
        return hourlyRate;
    }

    public double calcPay() {
        double pay = hoursWorked  * hourlyRate;
        return pay;
    }
}
