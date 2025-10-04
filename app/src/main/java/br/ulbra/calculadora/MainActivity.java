package br.ulbra.calculadora;


import android.os.Bundle;
import android.view.*;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;


public class MainActivity extends AppCompatActivity {
    EditText distancia,consumo,preco;
    Button btcalcular;
    TextView resultado;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        distancia = findViewById(R.id.distancia);
        consumo = findViewById(R.id.consumo);
        preco = findViewById(R.id.preco);
        btcalcular = findViewById(R.id.btcalcular);
        resultado = findViewById(R.id.resultado);

        btcalcular.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                double d = Double.parseDouble(distancia.getText().toString());
                double c = Double.parseDouble(consumo.getText().toString());
                double p = Double.parseDouble(preco.getText().toString());

                double litros = d / c;
                double custo = litros * p;

                resultado.setText("litros :" + litros +"Custo: R$" + custo );


            }
        });



    }
}