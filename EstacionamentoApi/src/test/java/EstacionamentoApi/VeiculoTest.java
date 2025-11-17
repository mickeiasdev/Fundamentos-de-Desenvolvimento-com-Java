package EstacionamentoApi;

import model.Veiculo;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class VeiculoTest {
    private Veiculo veiculo;
    private String placa;
    private String modelo;

    @BeforeEach
    void setup() {
        placa = "ABC1234";
        modelo = "Fusca";
        veiculo = new Veiculo(placa, modelo);
    }

    @Test
    void criacaoVeiculoComEntradaSaida() {
        LocalDateTime horarioEntrada = LocalDateTime.now().minusHours(2);
        veiculo.setHorarioEntrada(horarioEntrada);
        LocalDateTime horarioSaida = LocalDateTime.now();
        veiculo.setHorarioSaida(horarioSaida);
        long qntMinutosReal = 120;

        long qntMinutosEstacionado = veiculo.calcularTempo();

        assertEquals(qntMinutosReal, qntMinutosEstacionado);
        assertEquals(horarioEntrada, veiculo.getHorarioEntrada());
        assertEquals(horarioSaida, veiculo.getHorarioSaida());
    }

    @Test
    void criacaoVeiculoSemHoraEntrada() {
        LocalDateTime horarioSaida = LocalDateTime.now();
        veiculo.setHorarioSaida(horarioSaida);
        long qntMinutosReal = 0;

        long qntMinutosEstacionado = veiculo.calcularTempo();

        assertEquals(qntMinutosReal, qntMinutosEstacionado);
    }

    @Test
    void criacaoVeiculoSemHoraSaida() {
        LocalDateTime horarioEntrada = LocalDateTime.now().minusHours(2);
        veiculo.setHorarioEntrada(horarioEntrada);
        long qntMinutosReal = 0;

        long qntMinutosEstacionado = veiculo.calcularTempo();

        assertEquals(qntMinutosReal, qntMinutosEstacionado);
    }

    @Test
    void criacaoVeiculoPlacaModelo() {
        assertEquals(placa, veiculo.getPlaca());
        assertEquals(modelo, veiculo.getModelo());
    }
}
