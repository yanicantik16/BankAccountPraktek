public class Main {
    public static void main(String[] args) {

    BankAccount akun = new
BankAccount("357910", "Triyani");
    akun.deposit(700000);
    akun.deposit(-90000);
    akun.withdraw(1000000);
    System.out.println("Saldo akhir:" + akun.getBalance());
  }
}
