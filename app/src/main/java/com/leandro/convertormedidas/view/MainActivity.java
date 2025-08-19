package com.leandro.convertormedidas.view;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.leandro.convertormedidas.R;
import com.leandro.convertormedidas.controller.ConverterController;
import com.leandro.convertormedidas.mode.Conversao;

import java.text.DecimalFormat;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private EditText editValor;
    private Spinner spinnerTipo;
    private TextView txtResultado, txtHistorico;
    private Button btnConverter, btnLimpar;

    private ConverterController controller;
    private final DecimalFormat df = new DecimalFormat("#.######");

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Inicializar Controller com contexto para banco
        controller = new ConverterController(this);

        // Views
        editValor = findViewById(R.id.editValor);
        spinnerTipo = findViewById(R.id.spinnerTipo);
        txtResultado = findViewById(R.id.txtResultado);
        txtHistorico = findViewById(R.id.txtHistorico);
        btnConverter = findViewById(R.id.btnConverter);
        btnLimpar = findViewById(R.id.btnLimpar);

        // Spinner
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                this,
                R.array.tipos_conversao,
                android.R.layout.simple_spinner_item
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerTipo.setAdapter(adapter);

        // Carregar histórico do banco
        atualizarHistorico();

        // Botão Converter
        btnConverter.setOnClickListener(v -> {
            String valorStr = editValor.getText().toString().trim();
            if (valorStr.isEmpty()) {
                Toast.makeText(this, "Digite um valor", Toast.LENGTH_SHORT).show();
                return;
            }

            double valor;
            try {
                valor = Double.parseDouble(valorStr);
                if (valor == 0) {
                    Toast.makeText(this, "O valor não pode ser zero", Toast.LENGTH_SHORT).show();
                    return;
                }
            } catch (NumberFormatException e) {
                Toast.makeText(this, "Valor inválido", Toast.LENGTH_SHORT).show();
                return;
            }

            // Verificação de nulo antes de chamar toString()
            Object itemSelecionado = spinnerTipo.getSelectedItem();
            if (itemSelecionado == null) {
                Toast.makeText(this, "Selecione um tipo de conversão", Toast.LENGTH_SHORT).show();
                return;
            }
            String tipo = itemSelecionado.toString();

            if (tipo.equals("Selecione o tipo de conversão")) {
                Toast.makeText(this, "Selecione um tipo de conversão", Toast.LENGTH_SHORT).show();
                return;
            }

            double resultado = calcular(tipo, valor);

            // Salvar no banco
            controller.adicionarHistorico(valor, resultado, tipo);

            // Mostrar resultado
            txtResultado.setText(getString(R.string.resultado) + " " + df.format(resultado));

            // Atualizar histórico
            atualizarHistorico();
        });

        // Botão Limpar histórico
        btnLimpar.setOnClickListener(v -> {
            controller.limparHistorico();
            atualizarHistorico();
            txtResultado.setText(getString(R.string.resultado));
        });
    }

    // Método que calcula com base na seleção do Spinner
    private double calcular(String tipo, double valor) {
        switch (tipo) {
            case "Metros para Km":
                return controller.metrosParaKm(valor);
            case "Km para Metros":
                return controller.kmParaMetros(valor);
            case "Cm para Metro":
                return controller.cmParaMetro(valor);
            case "Metro para Cm":
                return controller.metroParaCm(valor);
            case "Cm para Km":
                return controller.cmParaKm(valor);
            case "Km para Cm":
                return controller.kmParaCm(valor);
            case "Km para Milhas":
                return controller.kmParaMilhas(valor);
            case "Milhas para Km":
                return controller.milhasParaKm(valor);
            case "Metro para Milhas":
                return controller.metrosParaMilhas(valor);
            case "Milhas para Metro":
                return controller.milhasParaMetros(valor);
            case "Cm para Milhas":
                return controller.cmParaMilhas(valor);
            case "Milhas para Cm":
                return controller.milhasParaCm(valor);
            default:
                return 0;
        }
    }

    // Atualiza o TextView com histórico do banco
    private void atualizarHistorico() {
        List<Conversao> lista = controller.getHistorico();
        StringBuilder sb = new StringBuilder();
        for (Conversao c : lista) {
            sb.append(c.toString()).append("\n");
        }
        txtHistorico.setText(sb.toString());
    }
}