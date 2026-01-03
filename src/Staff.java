public class Staff {
    private String name;
    private int id;
    protected double salary;

    public Staff(String name, int id, double salary) {
        this.name = name;
        this.id = id;
        this.salary = salary;
    }

    public void setName(String name) {
        if (name == null || name.length() == 0) {
            System.out.println("Name cannot be empty");
            return;
        }
        this.name = name;
    }

    public void setId(int id) {
        if (id <= 0) {
            System.out.println("ID must be positive");
            return;
        }
        this.id = id;
    }

    public void setSalary(double salary) {
        if (salary < 1000) {
            System.out.println("Salary too low");
            return;
        }
        this.salary = salary;
    }

    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    public double getSalary() {
        return salary;
    }

    public void work() {
        System.out.println(name + " is working");
    }

    public void showInfo() {
        System.out.println("ID: " + id + ", Name: " + name + ", Salary: " + salary);
    }
}