package com.sistema.denuncias.presentation.viewmodelfactory;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;

import com.sistema.denuncias.domain.usecases.usuario.CriarContaUseCase;
import com.sistema.denuncias.presentation.viewmodel.CadastroViewModel;

public class CadastroViewModelFactory implements ViewModelProvider.Factory {

    private final CriarContaUseCase criarContaUseCase;

    public CadastroViewModelFactory(CriarContaUseCase criarContaUseCase) {
        this.criarContaUseCase = criarContaUseCase;
    }

    public <T extends ViewModel> T create(Class<T> modelClass){
        if(modelClass.isAssignableFrom(CadastroViewModel.class)){
            return (T) new CadastroViewModel(criarContaUseCase);
        }
        throw new IllegalArgumentException("ViewModel não encontrado");
    }
}
