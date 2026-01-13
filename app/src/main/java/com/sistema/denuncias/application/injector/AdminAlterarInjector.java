package com.sistema.denuncias.application.injector;

import android.content.Context;

import com.sistema.denuncias.application.auth.AuthSession;
import com.sistema.denuncias.application.auth.AuthSessionImpl;
import com.sistema.denuncias.data.database.AppDatabase;
import com.sistema.denuncias.data.database.dao.DenunciaDao;
import com.sistema.denuncias.data.database.dao.ImagemDao;
import com.sistema.denuncias.data.database.dao.LocalizacaoDao;
import com.sistema.denuncias.data.repository.DenunciaRepositoryImpl;
import com.sistema.denuncias.domain.repository.DenunciaRepository;
import com.sistema.denuncias.domain.usecases.admin.AlterarStatusDenunciaUseCase;
import com.sistema.denuncias.domain.usecases.denuncia.BuscarDenunciaPorIdUseCase;
import com.sistema.denuncias.presentation.viewmodelfactory.AdminAlterarDenunciaViewModelFactory;

public final class AdminAlterarInjector {

    public AdminAlterarInjector() {
    }

    public static AdminAlterarDenunciaViewModelFactory providerAlterar(Context context){
        // Denuncia
        AppDatabase db = AppDatabase.getInstance(context);
        DenunciaDao denunciaDao = db.denunciaDao();
        ImagemDao imagemDao = db.imagemDao();
        LocalizacaoDao localizacaoDao = db.localizacaoDao();
        DenunciaRepository denunciaRepository = new DenunciaRepositoryImpl(denunciaDao, imagemDao, localizacaoDao);
        // Auth
        AuthSession authSession = AuthInjector.provideAuthSession();
        AlterarStatusDenunciaUseCase alterarStatusDenunciaUseCase = new AlterarStatusDenunciaUseCase(denunciaRepository, authSession);
        BuscarDenunciaPorIdUseCase buscarDenunciaPorIdUseCase = new BuscarDenunciaPorIdUseCase(denunciaRepository);
        AdminAlterarDenunciaViewModelFactory factory = new AdminAlterarDenunciaViewModelFactory(alterarStatusDenunciaUseCase, buscarDenunciaPorIdUseCase);

        return factory;
    }
}
