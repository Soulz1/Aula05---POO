package aula05;

public class Aula05 {
    public static void main(String[] args) {
        Conta c1 = new Conta("Monique", 500, 5000f, "Corrente", "Ativa");
        System.out.println("Titular: " + c1.getTitular());
        System.out.println("Número: " + c1.getNumConta());
        System.out.println("Saldo: " + c1.getSaldo());
        System.out.println("Tipo: " + c1.getTipo());
        System.out.println("Status: " + c1.getStatusConta());
        c1.status();
        
        Conta c2 = new Conta(null, 0, 0, null, null);
        c2.setTitular("Carlos");
        c2.setNumConta(600);
        c2.setSaldo(3000f);
        c2.setTipo("Poupança");
        c2.setStatus("Ativa");
        c2.status();
        c2.depositar(150);
    }
}
