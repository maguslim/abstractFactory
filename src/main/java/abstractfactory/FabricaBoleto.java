package abstractfactory;

public class FabricaBoleto implements FabricaAbstrata{
    @Override
    public Boleto createBoleto() {
        return new BoletoCartao() ;
    }

    @Override
    public Fatura createFatura() {
        return new FaturaCartao() ;
    }


}
