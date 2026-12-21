import java.util.Scanner;
public class digitalWalletSimulator{

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("ENTER YOUR NAME: ");
        String name = scanner.nextLine();
        System.out.print("ENTER YOUR AGE: ");
        int age = scanner.nextInt();
        scanner.nextLine();
        System.out.print("ENTER YOUR IFSC CODE: ");
        String IFSC = scanner.nextLine();


//        ===== DIGITAL WALLET =====
//
//        1. Check Balance
//        2. Deposit Money
//        3. Withdraw Money
//        4. Exit
//      Enter your choice:

        //OBJECTS DECLARATION
        bankAccount account = new bankAccount();

        //MAKING AN ACCOUNT WITH USER-DEFINED VALUES
        account.name = name;
        account.Balance = 0;
        account.age = age;

        while(true) {
        //MENU SELECTION
        System.out.println("\n=====DIGITAL WALLET=====");
        System.out.println("1. Check Balance");
        System.out.println("2. Deposit Money");
        System.out.println("3. Withdraw Money");
        System.out.println("4. Exit");
        System.out.println("  ");
        System.out.println("ENTER YOUR CHOICE: ");
        int choice = scanner.nextInt();
        if (choice > 4 || choice<0 || choice==0)
            System.out.println("Invalid choice!");



            switch (choice) {
                case 1:
                    System.out.println("Your current Balance is: " + account.Balance);
                    continue;
                case 2:
                    System.out.print("Enter Money to be deposited: ");
                    int depositing = scanner.nextInt();
                    account.Balance += depositing;
                    System.out.println("MONEY SUCCESSFULLY DEPOSITED!");
                    continue;
                case 3:
                    System.out.print("Enter Money for withdrawal: ");
                    int withdrawing = scanner.nextInt();
                    if (account.Balance <= 0 || account.Balance<withdrawing) {
                        System.out.println("INSUFFICIENT AMOUNT REQUESTED!");
                        System.out.print("YOUR CURRENT BALANCE IS: " + account.Balance);

                    }else{
                    account.Balance -= withdrawing;

                    }
                    continue;
                case 4:
                    scanner.close();
                    return;
                default:
                    System.out.println(".");
            }


        }
    }

}
class bankAccount{
    int Balance;
    String name;
    int age;
    int deposit;
    int withdraw;
}