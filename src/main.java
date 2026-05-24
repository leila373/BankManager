public class main {

    public static void main(String[] args) {

        // Création des objets
        CheckingAccount checking = new CheckingAccount("CHK001", 1500.0, 500.0);
        SavingsAccount savings = new SavingsAccount("SVG001", 3000.0, 2.5);
        COD cod = new COD("COD001", 10000.0, 12);


        System.out.println("Checking Account:");
        System.out.println("Account: " + checking.getAccount());
        System.out.println("Balance: " + checking.getBalance());

        System.out.println("\nSavings Account:");
        System.out.println("Account: " + savings.getAccount());
        System.out.println("Balance: " + savings.getBalance());

        System.out.println("\nCOD Account:");
        System.out.println("Account: " + cod.getAccount());
        System.out.println("Balance: " + cod.getBalance());

        // Modification des attributs
        checking.setBalance(2000.0);

        System.out.println("\nUpdated Checking Balance:");
        System.out.println(checking.getBalance());
    }
}
