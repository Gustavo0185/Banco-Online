package com.example.caixaeletronico;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.textfield.TextInputEditText;

public class SenhaScreen extends AppCompatActivity {

    private EditText email;
    private EditText senha;
    private Button btnEntrar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_senha_screen);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        email = findViewById(R.id.emailtxb);
        senha = findViewById(R.id.senhatxb);
        btnEntrar = findViewById(R.id.entrarbtn);

        btnEntrar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                final int senhacadastrada = 12345;
                final String emailcad = "gustavo@gmail.com";

                String emailatual = email.getText().toString().trim();
                String senhaStr   = senha.getText().toString().trim();

                if (emailatual.isEmpty() || senhaStr.isEmpty()) {
                    Toast.makeText(SenhaScreen.this, "Preencha e-mail e senha", Toast.LENGTH_SHORT).show();
                    return;
                }

                int senhaatual;
                try {
                    senhaatual = Integer.parseInt(senhaStr);
                } catch (NumberFormatException e) {
                    Toast.makeText(SenhaScreen.this, "Senha deve ser numérica", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (senhaatual == senhacadastrada && emailcad.equalsIgnoreCase(emailatual)) {
                    AtividadeTelaP();
                } else {
                    Toast.makeText(SenhaScreen.this, "Dados incorretos", Toast.LENGTH_SHORT).show();
                }
            }
        });

    }

    private void AtividadeTelaP(){
        Intent intent = new Intent(SenhaScreen.this,SaqueScreen.class);
        startActivity(intent);
        finish();
    }
}