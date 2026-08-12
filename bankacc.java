package MiniProject;
class User {
    String accountNumber ;
    String ownerName ;
    double balance = 0 ;
    String accountStatus = "ACTIVE" ;    

    User (String accountNumber,String ownerName)
    this.accountNumber = accountNumber; 
    this.ownerName = ownerName ;

    void display (){
        System.out.println("--- Rekening Info ---");
        System.out.println("Name : "+this.ownerName);
        System.out.println("Acc Number : "+this. accountNumber);
        System.out.println("Balance : "+ balance);
        System.out.println("Account Status :" + accountStatus);
    }
} 


public class bankacc {
    public static void main(String[] args) {
        
    }
}
