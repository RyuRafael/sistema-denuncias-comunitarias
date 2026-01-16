package com.sistema.denuncias.application.injector;

import android.content.Context;

import com.sistema.denuncias.data.database.AppDatabase;
import com.sistema.denuncias.data.database.dao.AlertaDao;
import com.sistema.denuncias.data.repository.AlertaRepositoryImpl;
import com.sistema.denuncias.domain.repository.AlertaRepository;
import com.sistema.denuncias.domain.usecases.admin.ExcluirAlertaUseCase;
import com.sistema.denuncias.presentation.viewmodelfactory.ExcluirAlertaViewModelFactory;

public final class ExcluirAlertaInjector {

    public ExcluirAlertaInjector() {
    }

    public static ExcluirAlertaViewModelFactory providerExcluirAlertaVMF(Context context) {
        AppDatabase db = AppDatabase.getInstance(context);

        AlertaDao alertaDao = db.alertaDao();
        AlertaRepository alertaRepository = new AlertaRepositoryImpl(alertaDao);
        ExcluirAlertaUseCase excluirAlertaUseCase = new ExcluirAlertaUseCase(alertaRepository);
        ExcluirAlertaViewModelFactory factory = new ExcluirAlertaViewModelFactory(excluirAlertaUseCase);

        return factory;
    }
}

