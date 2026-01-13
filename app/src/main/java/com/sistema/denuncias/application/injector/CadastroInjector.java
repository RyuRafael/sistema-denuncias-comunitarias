package com.sistema.denuncias.application.injector;

import android.content.Context;

import com.sistema.denuncias.data.database.AppDatabase;
import com.sistema.denuncias.data.database.dao.UsuarioDao;
import com.sistema.denuncias.data.repository.UsuarioRepositoryImpl;
import com.sistema.denuncias.domain.repository.UsuarioRepository;
import com.sistema.denuncias.domain.usecases.usuario.CriarContaUseCase;
import com.sistema.denuncias.presentation.viewmodelfactory.CadastroViewModelFactory;

public final class CadastroInjector {
    public CadastroInjector() {
    }

    // Criar factory do CadastroViewModel
    public static CadastroViewModelFactory providerCadastroVMF(Context context){

        AppDatabase db = AppDatabase.getInstance(context);
        UsuarioDao usuarioDao = db.usuarioDao();
        UsuarioRepository usuarioRepository = new UsuarioRepositoryImpl(usuarioDao);
        CriarContaUseCase useCase = new CriarContaUseCase(usuarioRepository);
        CadastroViewModelFactory factory = new CadastroViewModelFactory(useCase);

        return factory;
    }
}
