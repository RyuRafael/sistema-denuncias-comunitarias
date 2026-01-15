package com.sistema.denuncias.application.injector;

import android.content.Context;

import com.sistema.denuncias.application.auth.AuthSession;
import com.sistema.denuncias.data.database.AppDatabase;
import com.sistema.denuncias.data.database.dao.AlertaDao;
import com.sistema.denuncias.data.database.dao.UsuarioDao;
import com.sistema.denuncias.data.repository.AlertaRepositoryImpl;
import com.sistema.denuncias.data.repository.UsuarioRepositoryImpl;
import com.sistema.denuncias.domain.repository.AlertaRepository;
import com.sistema.denuncias.domain.repository.UsuarioRepository;
import com.sistema.denuncias.domain.usecases.admin.PublicarAlertaUseCase;
import com.sistema.denuncias.presentation.viewmodelfactory.PublicarAlertaViewModelFactory;

public final class PublicarAlertaInjector {

    public PublicarAlertaInjector(){
    }

    public static PublicarAlertaViewModelFactory getPublicarAlertaViewModelFactory(Context context) {

        AppDatabase db = AppDatabase.getInstance(context);
        AlertaDao alertaDao = db.alertaDao();
        UsuarioDao usuarioDao = db.usuarioDao();

        UsuarioRepository usuarioRepository = new UsuarioRepositoryImpl(usuarioDao);
        AlertaRepository alertaRepository = new AlertaRepositoryImpl(alertaDao);
        AuthSession authSession = AuthInjector.provideAuthSession();


        PublicarAlertaUseCase publicarAlertaUseCase = new PublicarAlertaUseCase(alertaRepository, authSession, usuarioRepository);
        PublicarAlertaViewModelFactory factory = new PublicarAlertaViewModelFactory(publicarAlertaUseCase);

        return factory;
    }
}
