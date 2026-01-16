package com.sistema.denuncias.presentation.ui;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.sistema.denuncias.R;
import com.sistema.denuncias.application.injector.ExcluirAlertaInjector;
import com.sistema.denuncias.presentation.viewmodel.ExcluirAlertaViewModel;

public class ExcluirAlertaActivity extends AppCompatActivity {

    private ExcluirAlertaViewModel viewModel;

    private Long idAlerta;
    private Button btnExcluir;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_excluir_alerta);

        idAlerta = getIntent().getLongExtra("idAlerta", -1);

        btnExcluir = findViewById(R.id.btnExcluir);

        viewModel = new ViewModelProvider(this, ExcluirAlertaInjector.providerExcluirAlertaVMF(this)).get(ExcluirAlertaViewModel.class);

        configurarObservador();
        configurarClique();

    }

    private void configurarObservador(){
        viewModel.getSucesso().observe(this, excluir -> {
            if (excluir != null){
                Toast.makeText(this, "Alerta excluido!", Toast.LENGTH_SHORT).show();
                finish();
            }
        });

        viewModel.getErro().observe(this, erro -> {
            if (erro != null) {
                Toast.makeText(this, erro, Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void configurarClique(){
        btnExcluir.setOnClickListener(V -> {

            if (idAlerta != null) {
                opcaoExcluir();
            }
            else {
                Toast.makeText(this, "ID inválido", Toast.LENGTH_SHORT).show();
                finish();
                return;
            }

        });
    }

    // Pergunta ao usuário se deseja excluir o alerta
    private void opcaoExcluir() {
        new AlertDialog.Builder(this)
                .setTitle("Excluir Alerta")
                .setMessage("Deseja excluir este alerta?")
                .setPositiveButton("Sim", (dialog, which) -> {
                    viewModel.excluir(idAlerta);
                })
                .setNegativeButton("Não", null)
                .show();
    }
}
