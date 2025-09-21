package abstractfactory;

public class FabricaFatura implements FabricaAbstrata {

    @Override
    public Boleto createBoleto() {
        return new BoletoCartao() ;
    }

    @Override
    public Fatura createFatura() {
        return new FaturaCartao() ;
    }


}
