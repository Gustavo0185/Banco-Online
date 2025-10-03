package com.example.caixaeletronico;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class SaqueScreen extends AppCompatActivity {

    private EditText valortxb;
    private Button sacarbtn;
    private TextView saldotxt;

    double saldoConta = 3000.00;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_saque_screen);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        IniciarComponentes();
        saldotxt.setText(String.format("R$ %.2f", saldoConta));

        sacarbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Double dinheiro;
                dinheiro = Double.parseDouble(valortxb.getText().toString());

                if (dinheiro < 20){
                    Toast.makeText(SaqueScreen.this,"Saque minimo de 20 Reais",Toast.LENGTH_SHORT).show();
                }else if(dinheiro >= 20){
                    saldoConta -= dinheiro;
                    saldotxt.setText(String.format("R$ %.2f", saldoConta));
                    Toast.makeText(SaqueScreen.this,"Saque Realizado com sucesso!",Toast.LENGTH_SHORT).show();
                }else {
                    Toast.makeText(SaqueScreen.this,"Insira um valor valido",Toast.LENGTH_SHORT).show();
                }
            }
        });


    }

    private void IniciarComponentes(){
        valortxb = findViewById(R.id.valortxb);
        sacarbtn = findViewById(R.id.sacarbtn);
        saldotxt = findViewById(R.id.textView3);
    }
}