package abstractfactory;

public class FaturaCartao implements Fatura {
    public String emitir() {
        return "Fatura Emitida: ";
    }
}
