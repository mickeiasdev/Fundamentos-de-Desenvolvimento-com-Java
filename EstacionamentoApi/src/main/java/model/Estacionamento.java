package model;

import java.time.LocalDateTime;

public class Estacionamento {
    private int capacidadeTotal = 10;
    private int vagasOcupadas;

    public boolean registrarEntrada(Veiculo veiculo) {
        if (vagasOcupadas == capacidadeTotal) return false;

        veiculo.setHorarioEntrada(LocalDateTime.now());
        vagasOcupadas++;
        return true;
    }

    public double registrarSaida(Veiculo veiculo) {
        veiculo.setHorarioSaida(LocalDateTime.now());
        vagasOcupadas--;

        long minutos = veiculo.calcularTempo();
        return calcularValor(minutos);
    }

    public double calcularValor(long minutos) {
        if (minutos <= 15) return 0;

        double tempo = Math.ceil(minutos / 60);
        return tempo * 5.0;
    }

    //sobrecarga de metodos + recursao
    public double calcularTempo(Veiculo veiculo) {
        long minutos = veiculo.calcularTempo();
        return calcularValor(minutos);
    }

    public Estacionamento(int capacidadeTotal) {
        setCapacidadeTotal(capacidadeTotal);
    }

    public int getCapacidadeTotal() {
        return capacidadeTotal;
    }

    public int getVagasOcupadas() {
        return vagasOcupadas;
    }

    public void setVagasOcupadas(int vagasOcupadas) {
        this.vagasOcupadas = vagasOcupadas;
    }

    public void setCapacidadeTotal(int capacidadeTotal) {
        this.capacidadeTotal = capacidadeTotal;
    }
}
