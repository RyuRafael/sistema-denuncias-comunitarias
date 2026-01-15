package com.sistema.denuncias.presentation.ui;

import android.os.Build;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.sistema.denuncias.R;
import com.sistema.denuncias.application.injector.PublicarAlertaInjector;
import com.sistema.denuncias.domain.enums.NivelPerigo;
import com.sistema.denuncias.presentation.viewmodel.PublicarAlertaViewModel;

public class PublicarAlertaActivity extends AppCompatActivity {
    private PublicarAlertaViewModel viewModel;

    private EditText txtTitulo;
    private EditText txtDescricao;
    private Button btnPublicar;
    private RadioGroup rdgNivelPerigo;


    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_publicar_alerta);

        txtTitulo = findViewById(R.id.txtTitulo);
        txtDescricao = findViewById(R.id.txtDescricao);
        btnPublicar = findViewById(R.id.btnPublicar);
        rdgNivelPerigo = findViewById(R.id.rdgNivelPerigo);


        viewModel = new ViewModelProvider(this, PublicarAlertaInjector.getPublicarAlertaViewModelFactory(this))
                .get(PublicarAlertaViewModel.class);

        configurarObservadores();
        configurarClique();
    }

    private void configurarObservadores() {
        viewModel.getSucesso().observe(this, output -> {
            if (output != null) {
                Toast.makeText(this, "Denúncia enviada com sucesso!", Toast.LENGTH_SHORT).show();
                finish();
            }
        });

        viewModel.getErro().observe(this, erro -> {
            if (erro != null) {
                Toast.makeText(this, erro, Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void configurarClique() {
        btnPublicar.setOnClickListener(V -> {
            // Salva dados digitado atraves da Ui
            String titulo = txtTitulo.getText().toString();
            String descricao = txtDescricao.getText().toString();
            NivelPerigo nivelPerigo = obterNivelPerigoSelecionado();


            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                viewModel.publicar(titulo, descricao, nivelPerigo);
            }
        });
    }

    private NivelPerigo obterNivelPerigoSelecionado() {
        int idSelecionado = rdgNivelPerigo.getCheckedRadioButtonId();

        if (idSelecionado == R.id.rbBaixa) {
            return NivelPerigo.BAIXO;
        } else if (idSelecionado == R.id.rbMedia) {
            return NivelPerigo.MODERADO;
        } else if (idSelecionado == R.id.rbAlta) {
            return NivelPerigo.ALTO;
        } else {
            return null;
        }
    }
}