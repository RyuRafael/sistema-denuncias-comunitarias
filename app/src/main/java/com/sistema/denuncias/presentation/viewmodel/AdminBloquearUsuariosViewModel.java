package com.sistema.denuncias.presentation.viewmodel;

import androidx.lifecycle.ViewModel;

import com.sistema.denuncias.domain.usecases.admin.BloquearUsuarioUseCase;

public class AdminBloquearUsuariosViewModel extends ViewModel {

    private final BloquearUsuarioUseCase bloquearUsuarioUseCase;

    public AdminBloquearUsuariosViewModel(BloquearUsuarioUseCase bloquearUsuarioUseCase) {
        this.bloquearUsuarioUseCase = bloquearUsuarioUseCase;
    }
}
