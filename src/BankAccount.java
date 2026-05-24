public class BankAccount {


        protected String account;
        protected double balance;

        public BankAccount(String account, double balance) {
            this.account = account;
            this.balance = balance;
        }

        // Getters
        public String getAccount() {
            return account;
        }

        public double getBalance() {
            return balance;
        }

        // Setters
        public void setAccount(String account) {
            this.account = account;
        }

        public void setBalance(double balance) {
            this.balance = balance;
        }
    }

