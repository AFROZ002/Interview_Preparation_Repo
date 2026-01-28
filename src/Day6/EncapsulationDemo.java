package Day6;

class BankAccount{
    private double balance;

    public BankAccount(double initialBalance) {
        if(initialBalance >= 0) {
            this.balance = initialBalance;
        }
    }
    public double getBalance(){
        return balance;
    }

    public void deposit(double amount){
        if(amount>0){
            balance=balance+amount;
        }
        else {
            System.out.println("Deposit amount must be positive.");
        }
    }
    public void withdraw(double amount){
        if(amount>0 && amount<=balance){
            balance=balance-amount;
        }else {
            System.out.println("Invalid withdrawal amount.");
        }
    }


}
public class EncapsulationDemo {
    public static void main(String[] args) {
        BankAccount ac=new BankAccount(5000);
        System.out.println("Initial Balance: "+ac.getBalance());

        ac.deposit(2000);
        System.out.println("Balance after deposit: "+ac.getBalance());

        ac.withdraw(4000);
        System.out.println("Balance after withdrawal: "+ac.getBalance());

//        ac.balance=10000; // This line will cause a compilation error

    }

}
