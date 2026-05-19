public class Excercise3test {
    public static void main(String[] args) {
   
        Employee john = new Employee(101, "John", "Doe", 4500);
        Employee james = new Employee(102, "James", "Smith", 5000);

        System.out.println("--- Initial Employee Details ---");
        System.out.println(john);
        System.out.println(james);
        System.out.println();

        // Print the Annual salaries of both employees
        System.out.println("--- Annual Salaries ---");
        System.out.println(john.getName() + "'s Annual Salary: $" + john.getAnnualSalary());
        System.out.println(james.getName() + "'s Annual Salary: $" + james.getAnnualSalary());
        System.out.println();

        // Give them both a 20% raise in salary
        System.out.println("--- Applying 20% Raise ---");
        int johnNewSalary = john.raiseSalary(20);
        int jamesNewSalary = james.raiseSalary(20);

        System.out.println(john.getName() + "'s New Monthly Salary: $" + johnNewSalary);
        System.out.println(james.getName() + "'s New Monthly Salary: $" + jamesNewSalary);
        System.out.println();
        
        System.out.println("--- Updated Employee Details ---");
        System.out.println(john);
        System.out.println(james);
    }
}
