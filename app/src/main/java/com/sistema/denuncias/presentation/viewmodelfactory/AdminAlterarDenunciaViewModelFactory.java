package com.sistema.denuncias.presentation.viewmodelfactory;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;

import com.sistema.denuncias.domain.usecases.admin.AlterarStatusDenunciaUseCase;
import com.sistema.denuncias.domain.usecases.denuncia.BuscarDenunciaPorIdUseCase;
import com.sistema.denuncias.presentation.viewmodel.AdminAlterarDenunciaViewModel;

public class AdminAlterarDenunciaViewModelFactory implements ViewModelProvider.Factory {

    private final AlterarStatusDenunciaUseCase alterarStatusDenunciaUseCase;
    private final BuscarDenunciaPorIdUseCase buscarDenunciaPorIdUseCase;

    public AdminAlterarDenunciaViewModelFactory(AlterarStatusDenunciaUseCase alterarStatusDenunciaUseCase, BuscarDenunciaPorIdUseCase buscarDenunciaPorIdUseCase) {
        this.alterarStatusDenunciaUseCase = alterarStatusDenunciaUseCase;
        this.buscarDenunciaPorIdUseCase = buscarDenunciaPorIdUseCase;
    }

    public <T extends ViewModel> T create(Class<T> modelClass){
        if(modelClass.isAssignableFrom(AdminAlterarDenunciaViewModel.class)){
            return (T) new AdminAlterarDenunciaViewModel(alterarStatusDenunciaUseCase, buscarDenunciaPorIdUseCase);
        }
        throw new IllegalArgumentException("ViewModel não encontrado");
    }
}
