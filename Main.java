public class Main {
    public static void main(String[] args) {
        BankAccount akun1 = new BankAccount("12345", "Melinda");
        System.out.println("Saldo awal: " + akun1.getBalance());
        akun1.deposit(500000);
        System.out.println("Saldo sekarang: " + akun1.getBalance());
        akun1.deposit(-100000);
        akun1.withdraw(600000);
        akun1.withdraw(200000);
        System.out.println("Saldo akhir: " + akun1.getBalance());
    }
}

