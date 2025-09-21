package abstractfactory;

public class BoletoCartao implements Boleto {

    public String emitir() {
        return "Boleto Emitido: ";
    }
}
