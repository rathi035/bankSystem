package SpringJDBC.BankCustomerSystem_SpringJDBC;

import java.util.Scanner;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {

    public static void main(String[] args) {

        ApplicationContext context =new ClassPathXmlApplicationContext("applicationContext.xml");

        CustomerDAO dao = (CustomerDAO) context.getBean("customerDAO");

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n1.Add Customer");
            System.out.println("2.Deposit");
            System.out.println("3.Withdraw");
            System.out.println("4.Transfer");
            System.out.println("5.Show All");
            System.out.println("6.Enquire");
            System.out.println("7.Exit");
            
            System.out.println("Enter the choice:");
            int ch = sc.nextInt();

            switch (ch) {

                case 1:
                    System.out.print("ID: ");
                    int id = sc.nextInt();
                    System.out.print("Name: ");
                    String name = sc.next();
                    System.out.print("Account No: ");
                    String acc = sc.next();
                    System.out.print("Balance: ");
                    double bal = sc.nextDouble();

                    dao.addCustomer(new Customer(id, name, acc, bal));
                    break;

                case 2:
                    System.out.print("Account No: ");
                    String dacc = sc.next();
                    System.out.print("Amount: ");
                    double damt = sc.nextDouble();
                    dao.deposit(dacc, damt);
                    break;

                case 3:
                    System.out.print("Account No: ");
                    String wacc = sc.next();
                    System.out.print("Amount: ");
                    double wamt = sc.nextDouble();
                    dao.withdraw(wacc, wamt);
                    break;

                case 4:
                    System.out.print("From Acc: ");
                    String from = sc.next();
                    System.out.print("To Acc: ");
                    String to = sc.next();
                    System.out.print("Amount: ");
                    double t = sc.nextDouble();
                    dao.transfer(from, to, t);
                    break;

                case 5:
                    dao.showAll();
                    break;

                case 6:
                    System.out.print("Account No: ");
                    dao.searchCustomer(sc.next());
                    break;

                case 7:
                    System.exit(0);
            }
        }
    }
}
