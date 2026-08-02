public class Employee {
    private int id;
    private String name;
    private int age;
    private double salary;
    public Employee(int id,String name,int age, int salary){
        this.id = id;
        this.name = name;
        this.age = age;
        this.salary = salary;

    }
    // Getters
    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public int getId() {
        return id;
    }

    public double getSalary() {
        return salary;
    }

    // Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }
    @Override
    public String toString() {
        return "ID: " + id +
                ", Name: " + name +
                ", Age: " + age +
                ", Salary: $" + salary;
    }
}
