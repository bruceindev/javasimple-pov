public class Conta {
    
    private String numero;
    private String titular;
    private double saldo;

    public Conta(String numero, String titular){
        this.numero = numero;
        this.titular = titular;
        saldo = 0.0;
    }

    public void depositar(double valor){

        valorPositivo(valor);
        saldo += valor;

    }

    public void sacar(double valor){

        valorPositivo(valor);
        verificarSaldo(valor);

        saldo -= valor;

    }

    public void transferir(Conta conta, double valor){

        valorPositivo(valor);
        verificarSaldo(valor);
        mesmaOrigem(conta);

        this.sacar(valor);
        conta.depositar(valor);

        System.out.println("O valor de: R$" + valor + ", foi transferido para " + conta.titular);

    }

    public void valorPositivo(double valor){
        if(valor <= 0){
            throw new IllegalArgumentException("O valor deve ser positivo.");
        }
    }

    public void verificarSaldo(double valor){
        if(valor > saldo){
            throw new IllegalArgumentException("O valor é maior que o saldo. Saldo atual: R$" + this.getSaldo());
        }
    }

    public void mesmaOrigem(Conta conta){
        if(this == conta){
            throw new IllegalArgumentException("A conta de origem e destino não podem ser a mesma.");
        }
    }

    public double getSaldo() {
        return saldo;
    }

    public static void main(String[] args) {

        try {

            Conta conta = new Conta("20", "Bruce");
            Conta conta2 = new Conta("175", "Bufu Regularis");
    
            conta.depositar(500);
            conta.sacar(400);
    
            conta.transferir(conta, 100);
            System.out.println("Saldo atual da conta 1: R$" + conta.getSaldo());
            
        } catch (IllegalArgumentException e) {
            System.out.println("Erro no sistema: " + e.getMessage());
        }

    }

}


