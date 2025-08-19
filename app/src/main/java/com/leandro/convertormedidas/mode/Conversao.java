package com.leandro.convertormedidas.mode;

public class Conversao {
    private double valorEntrada;
    private double valorSaida;
    private String tipoConversao;

    public Conversao(double valorEntrada, double valorSaida, String tipoConversao) {
        this.valorEntrada = valorEntrada;
        this.valorSaida = valorSaida;
        this.tipoConversao = tipoConversao;
    }

    public double getValorEntrada() {
        return valorEntrada;
    }

    public double getValorSaida() {
        return valorSaida;
    }

    public String getTipoConversao() {
        return tipoConversao;
    }

    @Override
    public String toString() {
        return valorEntrada + " (" + tipoConversao + ") = " + valorSaida;
    }
}