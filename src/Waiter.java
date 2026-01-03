public class Waiter extends Staff {
    private int tables;

    public Waiter(String name, int id, double salary, int tables) {
        super(name, id, salary);
        this.tables = tables;
    }

    @Override
    public void work() {
        System.out.println(getName() + " is serving " + tables + " tables");
    }

    @Override
    public void showInfo() {
        System.out.println("Waiter - ID: " + getId() + ", Name: " + getName() +
                ", Tables: " + tables + ", Salary: " + getSalary());
    }

    public void takeOrder() {
        System.out.println(getName() + " took order from table");
    }
}