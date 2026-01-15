package com.sistema.denuncias.presentation.viewmodelfactory;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;

import com.sistema.denuncias.domain.usecases.admin.PublicarAlertaUseCase;
import com.sistema.denuncias.presentation.viewmodel.PublicarAlertaViewModel;

public class PublicarAlertaViewModelFactory implements ViewModelProvider.Factory{

    private final PublicarAlertaUseCase publicarAlertaUseCase;

    public PublicarAlertaViewModelFactory(PublicarAlertaUseCase publicarAlertaUseCase) {
        this.publicarAlertaUseCase = publicarAlertaUseCase;
    }

    public <T extends ViewModel> T create(Class<T> modelClass) {
        if(modelClass.isAssignableFrom(PublicarAlertaViewModel.class)){
            return (T) new PublicarAlertaViewModel(publicarAlertaUseCase);
    }
        throw new IllegalArgumentException("Classe não encontrada");
    }
}
