package com.sistema.denuncias.presentation.ui;


import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.sistema.denuncias.R;
import com.sistema.denuncias.application.auth.AuthSession;
import com.sistema.denuncias.application.injector.AuthInjector;
import com.sistema.denuncias.application.injector.HomeInjector;
import com.sistema.denuncias.presentation.ui.adapter.DenunciaAdapter;
import com.sistema.denuncias.presentation.viewmodel.HomeViewModel;


public class HomeActivity extends AppCompatActivity {

    private HomeViewModel homeViewModel;
    private DenunciaAdapter adapter;
    private RecyclerView rvList;
    private FloatingActionButton fabNovaDenuncia; // botão flutuante nova denúncia


    protected void onCreate(Bundle salvarEstadoInstancia){
        super.onCreate(salvarEstadoInstancia);
        setContentView(R.layout.activity_home);

        rvList = findViewById(R.id.rvList);
        fabNovaDenuncia = findViewById(R.id.fabNovaDenuncia);

        adapter = new DenunciaAdapter(idDenuncia -> {
            Intent intent;

            if(isAdmin()){
                intent = new Intent(this, AdminAlterarDenunciaActivity.class);
            }
            else{
                intent = new Intent(this, DetalheDenunciaActivity.class);
            }

            intent.putExtra("idDenuncia", idDenuncia);
            startActivity(intent);
        });

        rvList.setLayoutManager(new LinearLayoutManager(this));
        rvList.setAdapter(adapter);

        homeViewModel = new ViewModelProvider(this, HomeInjector.providerHomeVMF(this)).get(HomeViewModel.class);

        configurarObservadores();
        configurarClique();
        homeViewModel.carregarDenuncias();
        configurarBottomNavigation();
    }

    public void configurarObservadores(){
        homeViewModel.getDenuncias().observe(this, denuncias -> {
            adapter.setDenuncia(denuncias);
        });

        homeViewModel.getErro().observe(this, mensagem ->{
            if(mensagem != null){
                Toast.makeText(this, mensagem, Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void configurarClique() {
        fabNovaDenuncia.setOnClickListener(v -> {
            startActivity(
                    new Intent(this, RegistrarDenunciaActivity.class)
            );
        });
    }

    // Verificar se o usuário que está logado é um administrador
    private boolean isAdmin(){
        AuthSession authSession = AuthInjector.provideAuthSession();

        return authSession.isAdmin();
    }

    // Configurar botão para navegar para tela de alertas
    private void configurarBottomNavigation() {

        BottomNavigationView bottomNav = findViewById(R.id.bottomNavigation);
        bottomNav.setSelectedItemId(R.id.nav_home);

        bottomNav.setOnItemSelectedListener(item -> {
            int id = item.getItemId();

            if (id == R.id.nav_alertas) {
                // Volta para a lista de denúncias
                startActivity(new Intent(this, AlertasActivity.class)); // Ou o nome da sua Activity de denúncias
                finish(); // Fecha a tela de alertas para não acumular na pilha
                return true;
            }
            return id == R.id.nav_home;
        });
    }

    // Atualiza a lista de Denúncias quando registada uma nova denúncia
    @Override
    protected void onResume() {
        super.onResume();
        if (homeViewModel != null) {
            homeViewModel.carregarDenuncias();
        }}
}
