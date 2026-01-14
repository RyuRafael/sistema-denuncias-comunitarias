package com.sistema.denuncias.application.injector;

import android.content.Context;

import com.sistema.denuncias.data.database.AppDatabase;
import com.sistema.denuncias.data.database.dao.AlertaDao;
import com.sistema.denuncias.data.repository.AlertaRepositoryImpl;
import com.sistema.denuncias.domain.repository.AlertaRepository;
import com.sistema.denuncias.domain.usecases.admin.ListarAlertasUseCase;
import com.sistema.denuncias.presentation.viewmodelfactory.AlertaViewModelFactory;

public final class AlertaInjector {
    public AlertaInjector() {
    }

    public static AlertaViewModelFactory providerAlertaVMF(Context context) {
        AppDatabase db = AppDatabase.getInstance(context);

        AlertaDao alertaDao = db.alertaDao();
        AlertaRepository alertaRepository = new AlertaRepositoryImpl(alertaDao);
        ListarAlertasUseCase listarAlertasUseCase = new ListarAlertasUseCase(alertaRepository);
        AlertaViewModelFactory factory = new AlertaViewModelFactory(listarAlertasUseCase);

        return factory;
    }
}
