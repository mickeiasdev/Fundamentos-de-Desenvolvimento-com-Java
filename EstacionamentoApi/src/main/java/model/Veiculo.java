package model;

import java.time.Duration;
import java.time.LocalDateTime;

public class Veiculo {
    private String placa;
    private String modelo;
    private LocalDateTime horarioEntrada;
    private LocalDateTime horarioSaida;

    public Veiculo(String placa, String modelo) {
        setPlaca(placa);
        setModelo(modelo);
    }

    public long calcularTempo() {
        if (horarioEntrada == null || horarioSaida == null) return 0;
        return Duration.between(horarioEntrada, horarioSaida).toMinutes(); //toMinutes espera um long
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public LocalDateTime getHorarioEntrada() {
        return horarioEntrada;
    }

    public void setHorarioEntrada(LocalDateTime horarioEntrada) {
        this.horarioEntrada = horarioEntrada;
    }

    public LocalDateTime getHorarioSaida() {
        return horarioSaida;
    }

    public void setHorarioSaida(LocalDateTime horarioSaida) {
        this.horarioSaida = horarioSaida;
    }
}
