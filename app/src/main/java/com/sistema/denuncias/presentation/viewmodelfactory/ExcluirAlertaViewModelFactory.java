package com.sistema.denuncias.presentation.viewmodelfactory;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;

import com.sistema.denuncias.domain.usecases.admin.ExcluirAlertaUseCase;
import com.sistema.denuncias.presentation.viewmodel.ExcluirAlertaViewModel;

public class ExcluirAlertaViewModelFactory implements ViewModelProvider.Factory{

    private final ExcluirAlertaUseCase excluirAlertaUseCase;

    public ExcluirAlertaViewModelFactory(ExcluirAlertaUseCase excluirAlertaUseCase) {
        this.excluirAlertaUseCase = excluirAlertaUseCase;
    }

    public <T extends ViewModel> T create(Class<T> modelClass){
        if(modelClass.isAssignableFrom(ExcluirAlertaViewModel.class)){
            return  (T) new ExcluirAlertaViewModel(excluirAlertaUseCase);
        }
        throw  new IllegalArgumentException("ViewModel desconhecido");
    }
}
