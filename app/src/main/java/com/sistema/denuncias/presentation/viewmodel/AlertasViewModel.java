package com.sistema.denuncias.presentation.viewmodel;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.sistema.denuncias.domain.entities.Alerta;
import com.sistema.denuncias.domain.usecases.admin.ListarAlertasUseCase;

import java.util.List;

public class AlertasViewModel extends ViewModel {

    private final ListarAlertasUseCase listarAlertasUseCase;

    private final MutableLiveData<String> erro = new MutableLiveData<>();
    private final MutableLiveData<List<Alerta>> sucesso = new MutableLiveData<>();

    public AlertasViewModel(ListarAlertasUseCase listarAlertasUseCase) {
        this.listarAlertasUseCase = listarAlertasUseCase;
    }

    public MutableLiveData<String> getErro() {
        return erro;
    }

    public MutableLiveData<List<Alerta>> getSucesso() {
        return sucesso;
    }

    public void carregarAlertas(){
        try {
            List<Alerta> lista = listarAlertasUseCase.listarAlerta();
            sucesso.setValue(lista);
        }catch (RuntimeException e){
            erro.setValue(e.getMessage());
        }
    }
}
