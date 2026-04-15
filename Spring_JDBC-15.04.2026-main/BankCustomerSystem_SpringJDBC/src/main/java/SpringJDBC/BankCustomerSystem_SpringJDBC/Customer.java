package SpringJDBC.BankCustomerSystem_SpringJDBC;

public class Customer {
	
	    private int customerId;
	    private String name;
	    private String accountNo;
	    private double balance;

	    public Customer() {}

	    public Customer(int customerId, String name, String accountNo, double balance) {
	        this.customerId = customerId;
	        this.name = name;
	        this.accountNo = accountNo;
	        this.balance = balance;
	    }

		public int getCustomerId() {
			return customerId;
		}

		public void setCustomerId(int customerId) {
			this.customerId = customerId;
		}

		public String getName() {
			return name;
		}

		public void setName(String name) {
			this.name = name;
		}

		public String getAccountNo() {
			return accountNo;
		}

		public void setAccountNo(String accountNo) {
			this.accountNo = accountNo;
		}

		public double getBalance() {
			return balance;
		}

		public void setBalance(double balance) {
			this.balance = balance;
		}

}
