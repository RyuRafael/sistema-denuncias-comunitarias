package com.sistema.denuncias.presentation.viewmodelfactory;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;

import com.sistema.denuncias.domain.usecases.denuncia.BuscarDenunciaPorIdUseCase;
import com.sistema.denuncias.presentation.viewmodel.DetalheDenunciaViewModel;

public class DetalheDenunciaViewModelFactory implements ViewModelProvider.Factory {

    private final BuscarDenunciaPorIdUseCase buscarDenunciaPorIdUseCase;

    public DetalheDenunciaViewModelFactory(BuscarDenunciaPorIdUseCase buscarDenunciaPorIdUseCase) {
        this.buscarDenunciaPorIdUseCase = buscarDenunciaPorIdUseCase;
    }

    public <T extends ViewModel> T create(Class<T> modelClass){
        if(modelClass.isAssignableFrom(DetalheDenunciaViewModelFactory.class)){
            return (T) new DetalheDenunciaViewModel(buscarDenunciaPorIdUseCase);
        }
        throw new IllegalArgumentException("ViewModel desconhecido");
    }
}
