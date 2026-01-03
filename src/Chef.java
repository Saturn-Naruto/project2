public class Chef extends Staff {
    private String type;

    public Chef(String name, int id, double salary, String type) {
        super(name, id, salary);
        this.type = type;
    }

    @Override
    public void work() {
        System.out.println(getName() + " is cooking " + type + " food");
    }

    @Override
    public void showInfo() {
        System.out.println("Chef - ID: " + getId() + ", Name: " + getName() +
                ", Type: " + type + ", Salary: " + getSalary());
    }

    public void makeSpecial() {
        System.out.println(getName() + " made special dish");
    }
}