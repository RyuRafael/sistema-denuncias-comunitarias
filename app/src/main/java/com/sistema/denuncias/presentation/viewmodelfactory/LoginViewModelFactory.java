package com.sistema.denuncias.presentation.viewmodelfactory;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;

import com.sistema.denuncias.domain.usecases.usuario.FazerLoginUseCase;
import com.sistema.denuncias.presentation.viewmodel.LoginViewModel;

public class LoginViewModelFactory implements ViewModelProvider.Factory {

    private final FazerLoginUseCase fazerLoginUseCase;

    public LoginViewModelFactory(FazerLoginUseCase fazerLoginUseCase) {
        this.fazerLoginUseCase = fazerLoginUseCase;
    }

    public <T extends ViewModel> T create(Class<T> modelClass){
        if(modelClass.isAssignableFrom(LoginViewModel.class)){
            return (T) new LoginViewModel(fazerLoginUseCase);
        }
        throw new IllegalArgumentException("ViewModel desconhecido");
    }
}
