public class BankAccount {
     
       private String accountNumber;
        private String accountHolderName;
        private double balance;
        public BankAccount(String accountNumber, String accountHolderName, double balance){
            this.accountNumber = accountNumber;
            this.accountHolderName = accountHolderName;
            this.balance = balance;
        }
        public void DisplayAccountInfo(){
            System.out.println("Account Number: " + accountNumber);
            System.out.println("Account Holder Name: " + accountHolderName);
            System.out.println("Current Balance: $" + balance);
        }
        public void Deposit(double amount){
            if(amount >0){
                balance +=amount;
                System.out.println("Deposited: $" + amount);
            }
        }
        public void Withdrow(double amount){
            if(amount>0 && amount <=balance){
                balance -= amount;
                System.out.println("Withdrowed: $" + amount);
            }
        }
        public void CheckBalance(){
            System.out.println("Current Balance: $" + balance);
        }
        public static void main(String[] agrs){
            BankAccount account = new BankAccount("12345678","Abdullah Al Mujahid",5000.0);
            account.DisplayAccountInfo();
            account.Deposit(1500.0);
            account.Withdrow(2000.0);
            account.CheckBalance();
        }

}
