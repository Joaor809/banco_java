public class Conta {
    private String name;
    private String number;
    private double balance;

    public Conta(String name, String number, double balance) {
        this.name = name;
        this.number = number;
        this.balance = balance;
    }

    public void displayData() {
        System.out.println("\nTitular: " + name);
        System.out.println("Número da conta: " + number);
        System.out.println("Saldo: " + balance + "\n");
    }

    public double getBalance() {
        return this.balance;
    }

    public void addBalance(double balance) {
        if (balance <= 0) {
            System.out.println("O saldo a ser adicionado deve ser maior que zero.");
        } else {
            this.balance += balance;
            System.out.println("Saldo adicionado com sucesso");
        }
    }

    public void removeBalance(double balance) {
        if (balance > this.balance) {
            System.out.println("Saldo indisponível");
        } else {
            this.balance -= balance;
            System.out.println("Saldo removido com sucesso");
        }
    }
}