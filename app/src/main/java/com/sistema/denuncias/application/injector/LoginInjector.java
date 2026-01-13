package com.sistema.denuncias.application.injector;

import android.content.Context;

import com.sistema.denuncias.application.auth.AuthSession;
import com.sistema.denuncias.data.database.AppDatabase;
import com.sistema.denuncias.data.database.dao.UsuarioDao;
import com.sistema.denuncias.data.repository.UsuarioRepositoryImpl;
import com.sistema.denuncias.domain.repository.UsuarioRepository;
import com.sistema.denuncias.domain.usecases.usuario.FazerLoginUseCase;
import com.sistema.denuncias.presentation.viewmodelfactory.LoginViewModelFactory;

public final class LoginInjector {
    public LoginInjector() {
    }

    public static LoginViewModelFactory providerLoginVMF(Context context){

        AuthSession authSession =
                AuthInjector.provideAuthSession();

        AppDatabase db = AppDatabase.getInstance(context);
        UsuarioDao usuarioDao = db.usuarioDao();

        UsuarioRepository usuarioRepository =
                new UsuarioRepositoryImpl(usuarioDao);

        FazerLoginUseCase fazerLoginUseCase =
                new FazerLoginUseCase(usuarioRepository, authSession);

        LoginViewModelFactory factory =
                new LoginViewModelFactory(fazerLoginUseCase);

        return factory;
    }
}
