
    public class CheckingAccount extends BankAccount {
        private double overdraftLimit = 1000;

        public CheckingAccount(String accountNumber, double balance) {
            super(accountNumber, balance);
        }

        public double getOverdraftLimit() {
            return overdraftLimit;
        }

        public void setOverdraftLimit(double overdraftLimit) {
            this.overdraftLimit = overdraftLimit;
        }

        @Override
        public void withdraw(double amount) {
            if (amount > 0 && amount <= getBalance() + overdraftLimit) {
                setBalance(getBalance() - amount);
                System.out.printf("Withdrew $%.2f from checking account %s%n", amount, getAccountNumber());
            } else {
                System.out.println("Withdrawal exceeds overdraft limit for account " + getAccountNumber());
            }
        }
    }


