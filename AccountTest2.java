public class AccountTest2 {
    public static void main(String[] args) {
        SavingsAccount2 account1 = new SavingsAccount2();
        account1.nama = "celyn";
        account1.saldo = 1000.0;
        account1.bunga = 0.02;
        account1.cetak();
        account1.deposit(15000);
        account1.withdraw();
        account1.calkulateInterest();


SavingsAccount2 account2 = new SavingsAccount2();
      account2.nama = "fahmi";
        account2.saldo = 1000.0;
        account2.bunga = 0.02;
        account2.cetak();
        account2.deposit(15000);
        account2.withdraw();
        account2.calkulateInterest();
   
        
    

    }
}

