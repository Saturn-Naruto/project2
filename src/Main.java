import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    static ArrayList<Staff> list = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;

        do {
            System.out.println("\n1. Add Staff");
            System.out.println("2. View All");
            System.out.println("3. Add Chef");
            System.out.println("4. Add Waiter");
            System.out.println("5. Show Work");
            System.out.println("6. Check Types");
            System.out.println("7. Exit");
            System.out.print("Choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch(choice) {
                case 1:
                    addStaff();
                    break;
                case 2:
                    viewAll();
                    break;
                case 3:
                    addChef();
                    break;
                case 4:
                    addWaiter();
                    break;
                case 5:
                    showWork();
                    break;
                case 6:
                    checkTypes();
                    break;
                case 7:
                    System.out.println("Bye");
                    break;
                default:
                    System.out.println("Wrong choice");
            }
        } while(choice != 7);
    }

    static void addStaff() {
        System.out.print("Name: ");
        String name = sc.nextLine();
        System.out.print("ID: ");
        int id = sc.nextInt();
        System.out.print("Salary: ");
        double salary = sc.nextDouble();
        sc.nextLine();

        Staff s = new Staff(name, id, salary);
        list.add(s);
        System.out.println("Staff added");
    }

    static void addChef() {
        System.out.print("Name: ");
        String name = sc.nextLine();
        System.out.print("ID: ");
        int id = sc.nextInt();
        System.out.print("Salary: ");
        double salary = sc.nextDouble();
        sc.nextLine();
        System.out.print("Food type: ");
        String type = sc.nextLine();

        Chef c = new Chef(name, id, salary, type);
        list.add(c);
        System.out.println("Chef added");
    }

    static void addWaiter() {
        System.out.print("Name: ");
        String name = sc.nextLine();
        System.out.print("ID: ");
        int id = sc.nextInt();
        System.out.print("Salary: ");
        double salary = sc.nextDouble();
        System.out.print("Tables: ");
        int tables = sc.nextInt();
        sc.nextLine();

        Waiter w = new Waiter(name, id, salary, tables);
        list.add(w);
        System.out.println("Waiter added");
    }

    static void viewAll() {
        if(list.isEmpty()) {
            System.out.println("No data");
            return;
        }

        for(Staff s : list) {
            s.showInfo();
        }
    }

    static void showWork() {
        for(Staff s : list) {
            s.work();
        }
    }

    static void checkTypes() {
        for(Staff s : list) {
            if(s instanceof Chef) {
                System.out.println(s.getName() + " is Chef");
                Chef c = (Chef) s;
                c.makeSpecial();
            } else if(s instanceof Waiter) {
                System.out.println(s.getName() + " is Waiter");
                Waiter w = (Waiter) s;
                w.takeOrder();
            } else {
                System.out.println(s.getName() + " is Staff");
            }
        }
    }
}