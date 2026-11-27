import java.util.Scanner;

public class Main {
    Scanner sc = new Scanner(System.in);

    private void menu() {
        System.out.println("====== BANCO EM JAVA ======");
        System.out.println("1 - Criar conta");
        System.out.println("2 - Consultar saldo");
        System.out.println("3 - Depositar");
        System.out.println("4 - Sacar");
        System.out.println("5 - Exibir dados");
        System.out.println("0 - Sair");
    }

    public static void main(String[] args) {
        Main system = new Main();
        Conta user = null;

        boolean proceed = true;

        while (proceed) {
            system.menu();
            System.out.print("Escolha uma opção: ");
            int option = system.sc.nextByte();
            system.sc.nextLine();

            switch (option) {
                case 1:
                    System.out.print("Digite o nome do conta: ");
                    String name = system.sc.nextLine();

                    System.out.print("Digite o número da conta: ");
                    String number = system.sc.nextLine();

                    System.out.print("Digite o saldo da conta: ");
                    double balance = Double.parseDouble(system.sc.nextLine().replace(",", "."));

                    user = new Conta(name, number, balance);

                    break;

                case 2:
                    if (user != null) {
                        System.out.println("\nSaldo: " + user.getBalance() + "\n");
                    } else {
                        System.out.println("\nNenhuma conta cadastrada!");
                    }

                    break;

                case 3:
                    if (user != null) {
                        double amount = 0;
                        while (amount <= 0) {
                            System.out.print("Digite a quantidade que deseja depositar: ");
                            amount = Double.parseDouble((system.sc.nextLine().replace(",", ".")));

                            if (amount > 0) {
                                user.addBalance(amount);
                                System.out.println("Deposito realizado com sucesso!");
                            } else {
                                System.out.println("O valor do depósito deve ser maior que zero.");
                            }
                        }
                    } else {
                        System.out.println("\nNenhuma conta cadastrada!");
                    }

                    break;

                case 4:
                    if (user != null) {
                        double amount = 0;
                        while(amount <= 0) {
                            System.out.print("Digite a quantidade que deseja sacar: ");
                            amount = Double.parseDouble((system.sc.nextLine().replace(",", ".")));

                            if (amount > 0) {
                                user.removeBalance(amount);
                                System.out.println("Saque realizado com sucesso!");
                            } else {
                                System.out.println("O valor do saque deve ser maior que zero.");
                            }
                        }
                    } else {
                        System.out.println("\nNenhuma conta cadastrada!");
                    }

                    break;

                case 5:
                    if (user != null) {
                        user.displayData();
                    } else {
                        System.out.println("\nNenhuma conta cadastrada!");
                    }

                    break;

                case 0:
                    System.exit(0);
            }
        }
    }
}
