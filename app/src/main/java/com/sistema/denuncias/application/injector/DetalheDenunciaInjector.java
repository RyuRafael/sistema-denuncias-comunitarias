package com.sistema.denuncias.application.injector;

import android.content.Context;

import com.sistema.denuncias.data.database.AppDatabase;
import com.sistema.denuncias.data.repository.DenunciaRepositoryImpl;
import com.sistema.denuncias.domain.repository.DenunciaRepository;
import com.sistema.denuncias.domain.usecases.denuncia.BuscarDenunciaPorIdUseCase;
import com.sistema.denuncias.presentation.viewmodelfactory.DetalheDenunciaViewModelFactory;

public class DetalheDenunciaInjector {
    public static DetalheDenunciaViewModelFactory providerDetalheDenunciaVMF(Context context) {
        AppDatabase db = AppDatabase.getInstance(context);

        DenunciaRepository repository = new DenunciaRepositoryImpl(
                db.denunciaDao(),
                db.imagemDao(),
                db.localizacaoDao()
        );

        BuscarDenunciaPorIdUseCase useCase = new BuscarDenunciaPorIdUseCase(repository);
        return new DetalheDenunciaViewModelFactory(useCase);
    }
}