package com.sistema.denuncias.presentation.viewmodel;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.sistema.denuncias.domain.usecases.admin.ExcluirAlertaUseCase;

public class ExcluirAlertaViewModel extends ViewModel {

    private final ExcluirAlertaUseCase excluirAlertaUseCase;

    private final MutableLiveData<String> erro = new MutableLiveData<>();
    private final MutableLiveData<String> sucesso = new MutableLiveData<>();


    public ExcluirAlertaViewModel(ExcluirAlertaUseCase excluirAlertaUseCase) {
        this.excluirAlertaUseCase = excluirAlertaUseCase;
    }

    public MutableLiveData<String> getErro() {
        return erro;
    }

    public MutableLiveData<String> getSucesso() {
        return sucesso;
    }

    public void excluir(Long id){

        if(id == null){
            erro.setValue("Id não informado");
            return;
        }

        try {
            excluirAlertaUseCase.excluirAlerta(id);
            sucesso.setValue("Alerta excluído com sucesso");
        } catch (RuntimeException e) {
            erro.setValue(e.getMessage());
        }
    }
}
