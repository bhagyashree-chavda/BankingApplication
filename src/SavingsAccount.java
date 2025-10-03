
    public class SavingsAccount extends BankAccount {
        private double interestRate = 0.03; // 3% interest

        public SavingsAccount(String accountNumber, double balance) {
            super(accountNumber, balance);
        }

        public double getInterestRate() {
            return interestRate;
        }

        public void setInterestRate(double interestRate) {
            this.interestRate = interestRate;
        }

        @Override
        public void deposit(double amount) {
            if (amount > 0) {
                super.deposit(amount);
            } else {
                System.out.println("Deposit amount must be positive.");
            }
        }

        @Override
        public void applyInterest() {
            double interest = getBalance() * interestRate;
            setBalance(getBalance() + interest);
            System.out.printf("Interest of $%.2f applied to savings account %s%n", interest, getAccountNumber());
        }
    }


