package com.sistema.denuncias.presentation.viewmodelfactory;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;

import com.sistema.denuncias.domain.usecases.admin.ListarAlertasUseCase;
import com.sistema.denuncias.presentation.viewmodel.AlertasViewModel;

public class AlertaViewModelFactory implements ViewModelProvider.Factory {

    private final ListarAlertasUseCase listarAlertasUseCase;

    public AlertaViewModelFactory(ListarAlertasUseCase listarAlertasUseCase) {
        this.listarAlertasUseCase = listarAlertasUseCase;
    }

    public <T extends ViewModel> T create(Class<T> modelClass){
        if(modelClass.isAssignableFrom(AlertasViewModel.class)){
            return (T) new AlertasViewModel(listarAlertasUseCase);
    }
        throw new IllegalArgumentException("ViewModel desconhecido");
    }
}
