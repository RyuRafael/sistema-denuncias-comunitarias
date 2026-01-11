package com.sistema.denuncias.presentation.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.sistema.denuncias.R;
import com.sistema.denuncias.application.injector.CadastroInjector;
import com.sistema.denuncias.presentation.viewmodel.CadastroViewModel;
import com.sistema.denuncias.presentation.viewmodelfactory.CadastroViewModelFactory;

public class CadastroActivity extends AppCompatActivity {

    private CadastroViewModel viewModel;

    private EditText txtNome;
    private EditText txtEmail;
    private EditText txtSenha;
    private EditText txtCep;

    private Button btnCadastro;

    protected void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cadastro);

        txtNome = findViewById(R.id.txtNome);
        txtEmail = findViewById(R.id.txtEmail);
        txtSenha = findViewById(R.id.txtSenha);
        txtCep = findViewById(R.id.txtCep);
        btnCadastro = findViewById(R.id.btnCadastro);

        // Criamos a Factory através  Injector
        CadastroViewModelFactory factory = CadastroInjector.providerCadastroVMF(this);

        // Passamos a factory para o ViewModelProvider
        viewModel = new ViewModelProvider(this, factory).get(CadastroViewModel.class);


        configurarObservador();
        configurarClique();

    }

    private void configurarObservador(){
        viewModel.getSucesso().observe(this, outpute ->{
            if(outpute != null){
                Toast.makeText(this, "Conta Criada com sucesso", Toast.LENGTH_SHORT).show();

                // Após cadastro, retorna a tela de login
               startActivity(new Intent(this, LoginActivity.class));
            }
        });

        viewModel.getErro().observe(this, erro -> {
            if(erro != null){
                Toast.makeText(this, erro, Toast.LENGTH_SHORT).show();
            }
        });
    }

    // Configurar botão para Cadastrar conta
    private void configurarClique(){
        btnCadastro.setOnClickListener(V ->{
            // salva dados digitado atraves da Ui
            String nome = txtNome.getText().toString();
            String email = txtEmail.getText().toString().trim();
            String senha = txtSenha.getText().toString();
            String cep = txtCep.getText().toString();

            // Envia dados para viewModel
            viewModel.registrar(nome, email, senha, cep);
        });
    }
}
