package pt.ul.fc;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class SimulacaoTest {

    private Simulacao novaSimulacao() {
        return new Simulacao(new Bola(2.5, 8, 0.0, 0.0));
    }

    @Test
    void posicaoInicial() {
        Simulacao simulacao = novaSimulacao();
        Bola bola = simulacao.getBola();
        assertTrue(bola.getVy() < 0, "A bola ganha velocidade: " + bola.getVy() );
      
    }
}