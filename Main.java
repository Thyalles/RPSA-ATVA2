// 1. Target
interface ProcessadorPagamento {
    void processar(double valor);
}

// 2. Adaptee
class SistemaLegadoPayPal {
    public void executePayment(double amount, String currency) {
        System.out.println("Pagamento de " + amount + " " + currency + " realizado via PayPal Antigo.");
    }
}

// 3. Adapter
class PayPalAdapter implements ProcessadorPagamento {
    private SistemaLegadoPayPal payPalAntigo;

    public PayPalAdapter(SistemaLegadoPayPal payPalAntigo) {
        this.payPalAntigo = payPalAntigo;
    }

    @Override
    public void processar(double valor) {
        payPalAntigo.executePayment(valor, "BRL");
    }
}

// 4. Demonstração
public class Main {
    public static void main(String[] args) {
        SistemaLegadoPayPal servicoAntigo = new SistemaLegadoPayPal();
        
        ProcessadorPagamento processador = new PayPalAdapter(servicoAntigo);
        
        processador.processar(150.00);
    }
}