public class TesteEncapsulamento {
    public static void main(String[] args){
        ContaBancaria conta = new ContaBancaria();

        conta.setNumeroConta("12345-6");
        conta.setTitular("Lucas Heitor");


        conta.depositar(1000);
        conta.sacar(750);

        conta.depositar(0);
        conta.sacar(5000);

        System.out.println("Titular: " + conta.getTitular());
        System.out.println("Número da Conta: " + conta.getNumeroConta());
        System.out.println("Saldo atual: R$" + conta.getSaldo());
    }
}
