package com.example.a08projeto_exercicio1;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ResActivity extends AppCompatActivity {


    private TextView tvCodigo;
    private TextView tvValor;
    private TextView tvTaxa;
    private TextView tvTotal;
    private Button btnVoltar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_res);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Intent intent = getIntent();
        Bundle bundle = intent.getExtras();

        if (bundle != null) {
            long codigo = bundle.getLong("codigo");
            float valor = bundle.getFloat("valor");
            boolean vip = bundle.getBoolean("vip");

            float taxa = 0;
            float total = valor;

            if (vip) {
                taxa = valor * 0.18f;
                total = valor + taxa;
            }

            tvCodigo.setText("Código: " + codigo);
            tvValor.setText("Valor: " + valor);
            tvTaxa.setText("Taxa: " + taxa);
            tvTotal.setText("Total: "+ total);
        }

        btnVoltar.setOnClickListener(op -> voltar());
    }

    private void voltar() {
        Bundle bundle = new Bundle();

        troca(bundle);
    }

    private void troca(Bundle bundle) {
        Intent i = new Intent(ResActivity.this, MainActivity.class);
        i.putExtras(bundle);
        this.startActivity(i);
        this.finish();
    }
}