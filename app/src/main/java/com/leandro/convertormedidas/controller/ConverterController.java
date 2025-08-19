package com.leandro.convertormedidas.controller;

import android.database.Cursor;

import com.leandro.convertormedidas.database.DBHelper; // Importação correta da classe DBHelper
import com.leandro.convertormedidas.mode.Conversao;
import com.leandro.convertormedidas.view.MainActivity;

import java.util.ArrayList;
import java.util.List;

public class ConverterController {
    private List<Conversao> historico = new ArrayList<>();
    private DBHelper dbHelper; // Variável para a sua classe de banco de dados

    public ConverterController(MainActivity mainActivity) {
        this.dbHelper = new DBHelper(mainActivity); // Inicializa o DBHelper
    }

    // ------------------ Conversões existentes ------------------
    public double metrosParaKm(double metros) {
        return metros / 1000;
    }

    public double kmParaMetros(double km) {
        return km * 1000;
    }

    public double kmParaMilhas(double km) {
        return km * 0.621371;
    }

    public double milhasParaKm(double milhas) {
        return milhas / 0.621371;
    }

    public double cmParaMilhas(double cm) {
        return cm / 160934.4;
    }

    public double milhasParaCm(double milhas) {
        return milhas * 160934.4;
    }

    public double milhasParaMetros(double milhas) {
        return milhas * 1609.34;
    }

    public double metrosParaMilhas(double metros) {
        return metros / 1609.34;
    }

    public double cmParaMetro(double cm) {
        return cm / 100.0;
    }

    public double metroParaCm(double metro) {
        return metro * 100.0;
    }

    public double cmParaKm(double cm) {
        return cm / 100000.0;
    }

    public double kmParaCm(double km) {
        return km * 100000.0;
    }

    // ------------------ Histórico ------------------
    // Este é o método que precisa ser corrigido
    public void adicionarHistorico(double valorEntrada, double valorSaida, String tipo) {
        // A linha abaixo é a que realmente salva no banco de dados.
        // A lista temporária (historico) não é mais necessária para a persistência.
        dbHelper.adicionarHistorico(valorEntrada, valorSaida, tipo);
    }

    // Listar histórico do banco
    public List<Conversao> getHistorico() {
        List<Conversao> lista = new ArrayList<>();
        Cursor cursor = dbHelper.getHistorico();
        while (cursor.moveToNext()) {
            // Os nomes das colunas devem corresponder aos nomes exatos na sua tabela
            int originalIndex = cursor.getColumnIndexOrThrow("valorOriginal");
            int convertidoIndex = cursor.getColumnIndexOrThrow("valorConvertido");
            int tipoIndex = cursor.getColumnIndexOrThrow("tipo");

            double valorOriginal = cursor.getDouble(originalIndex);
            double valorConvertido = cursor.getDouble(convertidoIndex);
            String tipo = cursor.getString(tipoIndex);
            lista.add(new Conversao(valorOriginal, valorConvertido, tipo));
        }
        cursor.close();
        return lista;
    }

    // Limpar histórico do banco
    public void limparHistorico() {
        dbHelper.limparHistorico();
    }
}