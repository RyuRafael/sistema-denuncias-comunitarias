package com.sistema.denuncias.application.injector;

import android.content.Context;

import com.sistema.denuncias.data.database.AppDatabase;
import com.sistema.denuncias.data.database.dao.ImagemDao;
import com.sistema.denuncias.data.database.dao.LocalizacaoDao;
import com.sistema.denuncias.data.repository.DenunciaRepositoryImpl;
import com.sistema.denuncias.domain.repository.DenunciaRepository;
import com.sistema.denuncias.domain.usecases.denuncia.BuscarDenunciaPorIdUseCase;
import com.sistema.denuncias.presentation.viewmodelfactory.DetalheDenunciaViewModelFactory;

public final class DetalheDenunciaInjector {
    public DetalheDenunciaInjector() {
    }

    public static DetalheDenunciaViewModelFactory providerDetalheDenunciaVMF(Context context){

        AppDatabase db = AppDatabase.getInstance(context); // Instancia do banco de dados
        ImagemDao imagemDao = db.imagemDao();
        LocalizacaoDao localizacaoDao = db.localizacaoDao();
        DenunciaRepository repository = new DenunciaRepositoryImpl(db.denunciaDao(), db.imagemDao(), db.localizacaoDao());
        BuscarDenunciaPorIdUseCase useCase = new BuscarDenunciaPorIdUseCase(repository);
        DetalheDenunciaViewModelFactory factory = new DetalheDenunciaViewModelFactory(useCase);

        return factory;
    }

}
