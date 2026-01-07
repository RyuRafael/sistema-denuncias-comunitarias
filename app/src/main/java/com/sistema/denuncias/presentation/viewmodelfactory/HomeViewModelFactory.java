package com.sistema.denuncias.presentation.viewmodelfactory;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;

import com.sistema.denuncias.domain.usecases.denuncia.ListarDenunciasUseCase;
import com.sistema.denuncias.presentation.viewmodel.HomeViewModel;

public class HomeViewModelFactory implements ViewModelProvider.Factory {

    private final ListarDenunciasUseCase listarDenunciasUseCase;

    public HomeViewModelFactory(ListarDenunciasUseCase listarDenunciasUseCase) {
        this.listarDenunciasUseCase = listarDenunciasUseCase;
    }

    public <T extends ViewModel> T create(Class<T> modelClass){
        if(modelClass.isAssignableFrom(HomeViewModel.class)){
            return (T) new HomeViewModel(listarDenunciasUseCase);
        }
        throw new IllegalArgumentException("ViewModel desconhecido");
    }
}
