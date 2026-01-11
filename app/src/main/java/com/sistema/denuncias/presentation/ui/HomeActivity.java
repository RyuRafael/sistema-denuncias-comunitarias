package com.sistema.denuncias.presentation.ui;


import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.sistema.denuncias.R;
import com.sistema.denuncias.data.database.AppDatabase;
import com.sistema.denuncias.data.database.dao.DenunciaDao;
import com.sistema.denuncias.data.repository.DenunciaRepositoryImpl;
import com.sistema.denuncias.domain.repository.DenunciaRepository;
import com.sistema.denuncias.domain.usecases.denuncia.ListarDenunciasUseCase;
import com.sistema.denuncias.presentation.ui.adapter.DenunciaAdapter;
import com.sistema.denuncias.presentation.viewmodel.HomeViewModel;
import com.sistema.denuncias.presentation.viewmodelfactory.HomeViewModelFactory;

public class HomeActivity extends AppCompatActivity {

    private HomeViewModel homeViewModel;
    private DenunciaAdapter adapter;
    private RecyclerView rvList;
    private FloatingActionButton fabNovaDenuncia;


    protected void onCreate(Bundle salvarEstadoInstancia){
        super.onCreate(salvarEstadoInstancia);
        setContentView(R.layout.activity_home);

        rvList = findViewById(R.id.rvList);
        fabNovaDenuncia = findViewById(R.id.fabNovaDenuncia);

        adapter = new DenunciaAdapter(idDenuncia -> {
            Intent intent = new Intent(this, DetalheDenunciaActivity.class);
            intent.putExtra("idDenuncia", idDenuncia);
            startActivity(intent);
        });

        rvList.setLayoutManager(new LinearLayoutManager(this));
        rvList.setAdapter(adapter);

        // Instâncias necessaria para conseguir instanciar o viewModel
        AppDatabase db = AppDatabase.getInstance(this);
        DenunciaDao denunciaDao = db.denunciaDao();
        DenunciaRepository denunciaRepository = new DenunciaRepositoryImpl(denunciaDao);
        ListarDenunciasUseCase listarDenunciasUseCase = new ListarDenunciasUseCase(denunciaRepository);
        HomeViewModelFactory factory = new HomeViewModelFactory(listarDenunciasUseCase);
        homeViewModel = new ViewModelProvider(this, factory).get(HomeViewModel.class);

        configurarObservadores();
        configurarClique();

        homeViewModel.carregarDenuncias();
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
}
