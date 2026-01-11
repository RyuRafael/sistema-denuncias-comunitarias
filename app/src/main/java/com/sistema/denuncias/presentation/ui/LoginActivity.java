package com.sistema.denuncias.presentation.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.sistema.denuncias.R;
import com.sistema.denuncias.application.auth.AuthSession;
import com.sistema.denuncias.application.auth.AuthSessionImpl;
import com.sistema.denuncias.application.injector.AuthInjector;
import com.sistema.denuncias.data.database.AppDatabase;
import com.sistema.denuncias.data.database.dao.UsuarioDao;
import com.sistema.denuncias.data.repository.UsuarioRepositoryImpl;
import com.sistema.denuncias.domain.repository.UsuarioRepository;
import com.sistema.denuncias.domain.usecases.usuario.FazerLoginOutPut;
import com.sistema.denuncias.domain.usecases.usuario.FazerLoginUseCase;
import com.sistema.denuncias.presentation.viewmodel.LoginViewModel;
import com.sistema.denuncias.presentation.viewmodelfactory.LoginViewModelFactory;

public class LoginActivity extends AppCompatActivity {

    private LoginViewModel loginViewModel;

    // Variáveis que recebe os detalhes do login
    private EditText edtEmail;
    private EditText edtSenha;
    private Button btnLogin,btnCadastrar; // Botão de login/cadastro


    @Override
    protected void onCreate(Bundle salvarEstadoInstancia) {
        super.onCreate(salvarEstadoInstancia);
        setContentView(R.layout.activity_login); // Definir o Layout da tela(arquivo xml em res.layout)

        // Conecta e recupera dados que o usuário digitou pela Ui
        edtEmail = findViewById(R.id.edtEmail);
        edtSenha = findViewById(R.id.edtSenha);
        btnLogin = findViewById(R.id.btnLogin);
        btnCadastrar = findViewById(R.id.btnCadastrar);

        // Instâncias necessaria para conseguir instanciar o viewModel

        AuthSession authSession =
                AuthInjector.provideAuthSession();

        AppDatabase db = AppDatabase.getInstance(this);
        UsuarioDao usuarioDao = db.usuarioDao();

        UsuarioRepository usuarioRepository =
                new UsuarioRepositoryImpl(usuarioDao);

        FazerLoginUseCase fazerLoginUseCase =
                new FazerLoginUseCase(usuarioRepository, authSession);

        LoginViewModelFactory factory =
                new LoginViewModelFactory(fazerLoginUseCase);

        loginViewModel =
                new ViewModelProvider(this, factory)
                        .get(LoginViewModel.class);

        configurarObservadores();
        configurarClique();
    }

    // Observa o ViewModel, se der sucesso mostra mensagem, erro avisa o usuário
    private void configurarObservadores() {

        loginViewModel.getErro().observe(this, mensagem -> {
            if (mensagem != null) {
                Toast.makeText(this, mensagem, Toast.LENGTH_SHORT).show();
            }
        });

        loginViewModel.getSucesso().observe(this, output -> {
            if (output != null) {
                navegarParaHome(output);
            }
        });
    }

    // Configurar botão para fazer login
    private void configurarClique() {
        btnLogin.setOnClickListener(v -> {
            String email = edtEmail.getText().toString().trim();
            String senha = edtSenha.getText().toString().trim();
            loginViewModel.login(email, senha);
        });

        btnCadastrar.setOnClickListener(v -> {
            startActivity(
                    new Intent(this, CadastroActivity.class)
            );
        });
    }

    // Após o login, direciona para tela home
    private void navegarParaHome(FazerLoginOutPut output) {
        startActivity(new Intent(this, HomeActivity.class));
        finish();
    }
}
