public class ContaBancaria {
    private String numeroConta;
    private String titular;
    private double saldo;

    public String getNumeroConta() {
        return numeroConta;
    }
    public void setNumeroConta(String numeroConta) {
        if (numeroConta != null && !numeroConta.isEmpty()) {
            this.numeroConta = numeroConta;
            System.out.println("Número da conta definido com sucesso.");
        } else {
            System.out.println("Número da conta inválido. Não pode ser nulo ou vazio.");
        }
    }

    public String getTitular() {
        return titular;
    }
    public void setTitular(String titular) {
        if (titular != null && !titular.isEmpty()){
            this.titular = titular;
            System.out.println("Titular definido com sucesso.");
        } else {
            System.out.println("Titular inválido. Não pode ser nulo ou vazio.");
        }
        
    }
    public double getSaldo() {
        return saldo;
    }
    public void depositar(double valor) {
        if (valor > 0) {
            saldo += valor;
            System.out.println("Depósito no valor de " + valor + " realizado com sucesso.");
        } else {
            System.out.println("Valor de depósito inválido.");
        }
    }

    public void sacar(double valor) {
        if (valor > 0 && valor <= saldo) {
            saldo -= valor;
            System.out.println("Saque no valor de " + valor + " realizado com sucesso.");
        } else {
            System.out.println("Saque inválido. Verifique o valor e o saldo disponível.");
        }
    }
    
}
