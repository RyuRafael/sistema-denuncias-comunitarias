package com.sistema.denuncias.application.injector;

import android.content.Context;

import com.sistema.denuncias.data.database.AppDatabase;
import com.sistema.denuncias.data.database.dao.DenunciaDao;
import com.sistema.denuncias.data.database.dao.ImagemDao;
import com.sistema.denuncias.data.database.dao.LocalizacaoDao;
import com.sistema.denuncias.data.repository.DenunciaRepositoryImpl;
import com.sistema.denuncias.domain.repository.DenunciaRepository;
import com.sistema.denuncias.domain.usecases.denuncia.ListarDenunciasUseCase;
import com.sistema.denuncias.presentation.viewmodelfactory.HomeViewModelFactory;

public final class HomeInjector {
    public HomeInjector() {
    }

    public static HomeViewModelFactory providerHomeVMF(Context context) {

        AppDatabase db = AppDatabase.getInstance(context);
        DenunciaDao denunciaDao = db.denunciaDao();
        ImagemDao imagemDao = db.imagemDao();
        LocalizacaoDao localizacaoDao = db.localizacaoDao();
        DenunciaRepository denunciaRepository = new DenunciaRepositoryImpl(denunciaDao, imagemDao, localizacaoDao);
        ListarDenunciasUseCase listarDenunciasUseCase = new ListarDenunciasUseCase(denunciaRepository);
        HomeViewModelFactory factory = new HomeViewModelFactory(listarDenunciasUseCase);

        return factory;
    }
}