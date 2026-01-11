package com.sistema.denuncias.application.injector;

import android.content.Context;

import com.sistema.denuncias.application.auth.AuthSession;
import com.sistema.denuncias.application.auth.AuthSessionImpl;
import com.sistema.denuncias.data.database.AppDatabase;
import com.sistema.denuncias.data.database.dao.DenunciaDao;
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
        DenunciaRepository denunciaRepository = new DenunciaRepositoryImpl(denunciaDao);
        // Auth
        AuthSession authSession = new AuthSessionImpl();
        AlterarStatusDenunciaUseCase alterarStatusDenunciaUseCase = new AlterarStatusDenunciaUseCase(denunciaRepository, authSession);
        BuscarDenunciaPorIdUseCase buscarDenunciaPorIdUseCase = new BuscarDenunciaPorIdUseCase(denunciaRepository);

        return new AdminAlterarDenunciaViewModelFactory(alterarStatusDenunciaUseCase, buscarDenunciaPorIdUseCase);
    }
}
