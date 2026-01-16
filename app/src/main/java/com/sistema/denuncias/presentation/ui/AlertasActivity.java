package com.sistema.denuncias.presentation.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.sistema.denuncias.R;
import com.sistema.denuncias.application.auth.AuthSession;
import com.sistema.denuncias.application.injector.AlertaInjector;
import com.sistema.denuncias.application.injector.AuthInjector;
import com.sistema.denuncias.presentation.ui.adapter.AlertaAdapter;
import com.sistema.denuncias.presentation.viewmodel.AlertasViewModel;

public class AlertasActivity extends AppCompatActivity {

    private AlertasViewModel viewModel;
    private AlertaAdapter adapter;
    private RecyclerView rvList;
    private FloatingActionButton fabNovoAlerta;


    protected void onCreate(Bundle savedInstanceStat){
        super.onCreate(savedInstanceStat);
        setContentView(R.layout.activity_alerta);

        rvList = findViewById(R.id.rvList);
        fabNovoAlerta = findViewById(R.id.fabNovoAlerta);

        if (!isAdmin()) {
            fabNovoAlerta.setVisibility(View.GONE);
        }

        // Chamar a tela de excluir alerta
        adapter = new AlertaAdapter(idAlerta -> {
            // Verificar se o usuário é um administrador antes de abrir a tela de excluir
            if (isAdmin()) {
                Intent intent = new Intent(this, ExcluirAlertaActivity.class);
                intent.putExtra("idAlerta", idAlerta);
                startActivity(intent);
            }
        });


       rvList.setLayoutManager(new LinearLayoutManager(this));
       rvList.setAdapter(adapter);

       viewModel = new ViewModelProvider(this, AlertaInjector.providerAlertaVMF(this)).get(AlertasViewModel.class);

        configurarObservador();
        configurarClique();

        viewModel.carregarAlertas();
        configurarBottomNavigation();
    }

    private void configurarObservador(){
        viewModel.getSucesso().observe(this, alerta -> {
            adapter.setAlertas(alerta);
        });

        viewModel.getErro().observe(this, mensagem ->{
            if(mensagem != null){
                Toast.makeText(this, mensagem, Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void configurarClique() {
        fabNovoAlerta.setOnClickListener(v -> {
            startActivity(
                    new Intent(this,    PublicarAlertaActivity.class)
            );
        });
    }
        private boolean isAdmin(){
            AuthSession authSession = AuthInjector.provideAuthSession();

            return authSession.isAdmin();
        }

    private void configurarBottomNavigation() {
        BottomNavigationView bottomNav = findViewById(R.id.bottomNavigation);

        // Define o item "Alertas" como selecionado por padrão nesta tela
        bottomNav.setSelectedItemId(R.id.nav_alertas);

        bottomNav.setOnItemSelectedListener(item -> {
            int id = item.getItemId();

            if (id == R.id.nav_home) {
                // Volta para a lista de denúncias
                startActivity(new Intent(this, HomeActivity.class)); // Ou o nome da sua Activity de denúncias
                finish(); // Fecha a tela de alertas para não acumular na pilha
                return true;
            }
            return id == R.id.nav_alertas;
        });
    }

    // Atualiza a lista de alertas quando a eu excluo ou crio um novo alerta
    @Override
    protected void onResume() {
        super.onResume();
        if (viewModel != null) {
            viewModel.carregarAlertas();
        }}
}
