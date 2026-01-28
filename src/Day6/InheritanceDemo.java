package Day6;

class  BaseEntity{
    int id;
    String createdAt;

    void displayInfo(){
        System.out.println("ID: " + id + ", Created At: " + createdAt);
    }
}
class  ClaimEntity extends  BaseEntity{

    double claimAmount;

}

class  LoanEntity extends  BaseEntity{
    double loanAmount;
}



public class InheritanceDemo {
    public static void main(String[] args) {

        ClaimEntity claim=new ClaimEntity();
        claim.id=10;
        claim.createdAt="2024-10-01";
        claim.claimAmount=1500.75;
        System.out.println("Claim Entity Details:");
        claim.displayInfo();
        System.out.println("Claim Amount: " + claim.claimAmount);

        LoanEntity loan=new LoanEntity();
        loan.id=20;
        loan.createdAt="2024-11-01";
        loan.loanAmount=5000.00;
        System.out.println("\nLoan Entity Details:");
        loan.displayInfo();
        System.out.println("Loan Amount: " + loan.loanAmount);



    }
}
