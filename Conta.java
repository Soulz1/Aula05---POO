package aula05;

public class Conta {
    private String titular;
    public int numConta;
    protected String tipo;
    private float saldo;
    private String status;

    public Conta(String t, int n, float s, String tp, String st) { // Construtor - Inicializa os atributos
        this.saldo = s;
        this.numConta = n;
        this.titular = t;
        this.tipo = tp;
        this.status = st;
    }

    public boolean abrirConta() {
        if ("Corrente".equals(this.tipo)) {
            this.saldo = this.saldo + 50;
        } else if ("Poupança".equals(this.tipo)) {
            this.saldo = this.saldo + 150;
        }
        this.status = "Aberta";
        return true;
    }

    public boolean fecharConta() {
        if (this.saldo > 0) {
            System.out.println("Conta ainda tem dinheiro");
            return false;
        } else if (this.saldo < 0) {
            System.out.println("Conta em débito");
            return false;
        }

        this.status = "Fechada";
        return true;
    }

    public void depositar(float valor) {
        if ("Fechada".equals(this.status)) {
            System.out.println("Impossível depositar em uma conta fechada");
            return;
        } else if (valor <= 0) {
            System.out.println("Valor inválido para depósito");
            return;
        } else {
            this.saldo += valor;
            System.out.println("Saldo depositado é de: " + getSaldo());
        }
    }

    public void sacar(float valor) {
        if ("Fechada".equals(this.status)) {
            System.out.println("Impossível sacar de uma conta fechada");
            return;
        } else if (this.saldo < valor) {
            System.out.println("Saldo insuficiente para saque");
            return;
        } else {
            this.saldo -= valor;
        }
    }

    public String getTitular() { // Getter - Método de acesso
        return this.titular;
    }
    public void setTitular(String t) { // Setter - Método modificador
        this.titular = t;
    }

    public int getNumConta() {
        return this.numConta;
    }

    public void setNumConta(int n) {
        this.numConta = n;
    }

    public float getSaldo() {
        return this.saldo;
    }

    public void setSaldo(float s) {
        this.saldo = s;
    }

    public String getStatusConta() {
        return this.status;
    }

    public void setStatus(String s) {
        this.status = s;
    }

    public String getTipo() {
        return this.tipo;
    }

    public void setTipo(String t) {
        this.tipo = t;
    }

    public void status() {
        System.out.println("Conta de " + this.titular);
        System.out.println("Número: " + this.numConta);
        System.out.println("Saldo: " + this.saldo);
        System.out.println("Tipo: " + this.tipo);
        System.out.println("Status: " + this.status);
    }

}


