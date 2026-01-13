package com.sistema.denuncias.application.injector;

import android.content.Context;

import com.sistema.denuncias.application.auth.AuthSession;
import com.sistema.denuncias.application.auth.AuthSessionImpl;
import com.sistema.denuncias.data.database.AppDatabase;
import com.sistema.denuncias.data.database.dao.DenunciaDao;
import com.sistema.denuncias.data.database.dao.ImagemDao;
import com.sistema.denuncias.data.database.dao.LocalizacaoDao;
import com.sistema.denuncias.data.database.dao.UsuarioDao;
import com.sistema.denuncias.data.repository.DenunciaRepositoryImpl;
import com.sistema.denuncias.data.repository.UsuarioRepositoryImpl;
import com.sistema.denuncias.data.services.ImagemServiceImpl;
import com.sistema.denuncias.data.services.LocalizacaoServiceImpl;
import com.sistema.denuncias.domain.repository.DenunciaRepository;
import com.sistema.denuncias.domain.repository.UsuarioRepository;
import com.sistema.denuncias.domain.services.ImagemService;
import com.sistema.denuncias.domain.services.LocalizacaoService;
import com.sistema.denuncias.domain.usecases.denuncia.RegistrarDenunciaUseCase;
import com.sistema.denuncias.presentation.viewmodelfactory.RegistrarDenunciaViewModelFactory;

public final class DenunciaInjector {

    private DenunciaInjector() {}

    // Criar factory do RegistraDenunciaViewModel
    public static RegistrarDenunciaViewModelFactory provideRegistrarDenunciaViewModelFactory(Context context) {

        // Chamar banco de dados
        AppDatabase db = AppDatabase.getInstance(context);

        // Instanciar Daos
        UsuarioDao usuarioDao = db.usuarioDao();
        DenunciaDao denunciaDao = db.denunciaDao();
        ImagemDao imagemDao = db.imagemDao();
        LocalizacaoDao localizacaoDao = db.localizacaoDao();

        // Repositories
        UsuarioRepository usuarioRepository = new UsuarioRepositoryImpl(usuarioDao);

        DenunciaRepository denunciaRepository = new DenunciaRepositoryImpl(denunciaDao, imagemDao, localizacaoDao);

        // Services
        ImagemService imagemService = new ImagemServiceImpl(imagemDao);

        LocalizacaoService localizacaoService = new LocalizacaoServiceImpl(localizacaoDao);

        // Auth
        AuthSession authSession = AuthInjector.provideAuthSession();

        RegistrarDenunciaUseCase useCase =
                new RegistrarDenunciaUseCase(
                        usuarioRepository,
                        denunciaRepository,
                        imagemService,
                        localizacaoService,
                        authSession
                );
        return new RegistrarDenunciaViewModelFactory(useCase);
    }
}
