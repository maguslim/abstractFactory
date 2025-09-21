package abstractfactory;


import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class PessoaTest {
    @Test
    public void deveEmitirBoleto() {
        FabricaAbstrata fabricaAbstrata = new FabricaBoleto();
        Pessoa pessoa = new Pessoa(fabricaAbstrata);
        assertEquals("Boleto Emitido: ", pessoa.emitirBoleto());
    }

    @Test
    public void deveEmitirFatura() {
        FabricaAbstrata fabricaAbstrata = new FabricaFatura();
        Pessoa pessoa = new Pessoa(fabricaAbstrata);
        assertEquals("Fatura Emitida: ", pessoa.emitirFatura());
    }
}