public class Excercise3A {

    private int id;
    private String firstName;
    private  String lastName;
    private int salary;

    public Excercise3A(int id, String firstName, String lastName, int salary) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.salary = salary;
    }

    public Excercise3A(String lastName) {
        this.lastName = lastName;
    }

    public Excercise3A() {
    }

    // Getters and Setters
    public int getID() {
        return id;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }
    public String getName() {
        return firstName + " " + lastName;
    }

    public int getSalary() {
        return salary;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    // Returns salary * 12
    public int getAnnualSalary() {
        return salary * 12;
    }

    public int raiseSalary(int percent) {
      
        this.salary = this.salary + (this.salary * percent / 100);
        return this.salary;
    }

    @Override
    public String toString() {
        return "Employee[id=" + id + ",name=" + getName() + ",salary=" + salary + "]";
    }
}
