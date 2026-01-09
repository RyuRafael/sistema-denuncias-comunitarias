package com.sistema.denuncias.presentation.viewmodelfactory;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;

import com.sistema.denuncias.domain.usecases.denuncia.RegistrarDenunciaUseCase;
import com.sistema.denuncias.presentation.viewmodel.RegistrarDenunciaViewModel;

public class RegistrarDenunciaViewModelFactory implements ViewModelProvider.Factory{

    private final RegistrarDenunciaUseCase registrarDenunciaUseCase;

    public RegistrarDenunciaViewModelFactory(RegistrarDenunciaUseCase registrarDenunciaUseCase) {
        this.registrarDenunciaUseCase = registrarDenunciaUseCase;
    }

    public <T extends ViewModel> T create(Class<T> modelClass) {
        if (modelClass.isAssignableFrom(RegistrarDenunciaViewModel.class)) {
            return (T) new RegistrarDenunciaViewModel(registrarDenunciaUseCase);
        }
        throw new IllegalArgumentException("ViewModel não encontrado");
    }
}
