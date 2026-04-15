package SpringJDBC.BankCustomerSystem_SpringJDBC;

import java.util.List;
import org.springframework.jdbc.core.JdbcTemplate;

public class CustomerDAO {

	    private JdbcTemplate jdbcTemplate;

	    public void setJdbcTemplate(JdbcTemplate jdbcTemplate) {
	        this.jdbcTemplate = jdbcTemplate;
	    }

	  
	    public void addCustomer(Customer c) {
	        jdbcTemplate.update(
	            "INSERT INTO customer VALUES (?, ?, ?, ?)",c.getCustomerId(), c.getName(), c.getAccountNo(), c.getBalance());
	        System.out.println("Customer Added!");
	    }

	  
	    public void deposit(String accNo, double amount) {
	        jdbcTemplate.update(
	            "UPDATE customer SET balance = balance + ? WHERE accountNo=?",
	            amount, accNo);
	        System.out.println("Amount Deposited!");
	        
	    }

	 
	    public void withdraw(String accNo, double amount) {
	        jdbcTemplate.update(
	            "UPDATE customer SET balance = balance - ? WHERE accountNo=?",
	            amount, accNo);
	        System.out.println("Amount Withdrawn!");
	    }

	   
	    public void transfer(String fromAcc, String toAcc, double amount) {
	        withdraw(fromAcc, amount);
	        deposit(toAcc, amount);
	        System.out.println("Transfer Successful!");
	    }

	 
	    public void showAll() {
	        List<Customer> list = jdbcTemplate.query(
	            "SELECT * FROM customer",
	            (rs, rowNum) -> new Customer(
	                rs.getInt("customerId"),
	                rs.getString("name"),
	                rs.getString("accountNo"),
	                rs.getDouble("balance")
	            )
	        );

	        for (Customer c : list) {
	            System.out.println(c.getCustomerId() + " " +
	                               c.getName() + " " +
	                               c.getAccountNo() + " " +
	                               c.getBalance());
	        }
	    }

	 
	    public void searchCustomer(String accNo) {
	        List<Customer> list = jdbcTemplate.query(
	            "SELECT * FROM customer WHERE accountNo=?",
	            (rs, rowNum) -> new Customer(
	                rs.getInt("customerId"),
	                rs.getString("name"),
	                rs.getString("accountNo"),
	                rs.getDouble("balance")
	            ),
	            accNo);

	        if (list.isEmpty()) {
	            System.out.println("Customer Not Found");
	        } else {
	            Customer c = list.get(0);
	            System.out.println(c.getCustomerId() + " " +
	                               c.getName() + " " +
	                               c.getAccountNo() + " " +
	                               c.getBalance());
	        }
	    }
	

}
