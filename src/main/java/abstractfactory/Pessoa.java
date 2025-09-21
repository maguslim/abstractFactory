package abstractfactory;

public class Pessoa {

    private Boleto boleto;
    private Fatura fatura;

    public Pessoa(FabricaAbstrata fabrica) {
        this.boleto = fabrica.createBoleto();
        this.fatura = fabrica.createFatura();
    }

    public String emitirBoleto() {
        return this.boleto.emitir();
    }

    public String emitirFatura() {
        return this.fatura.emitir();
    }
}
