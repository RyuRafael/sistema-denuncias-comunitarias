package com.sistema.denuncias.presentation.viewmodel;

import android.os.Build;

import androidx.annotation.RequiresApi;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.sistema.denuncias.domain.enums.NivelPerigo;
import com.sistema.denuncias.domain.usecases.admin.AdminInput;
import com.sistema.denuncias.domain.usecases.admin.AdminOutPut;
import com.sistema.denuncias.domain.usecases.admin.PublicarAlertaUseCase;

public class PublicarAlertaViewModel extends ViewModel {

    private final PublicarAlertaUseCase publicarAlertaUseCase;
    private final MutableLiveData<String> erro = new MutableLiveData<>();
    private final MutableLiveData<AdminOutPut> sucesso = new MutableLiveData<>();

    public PublicarAlertaViewModel(PublicarAlertaUseCase publicarAlertaUseCase) {
        this.publicarAlertaUseCase = publicarAlertaUseCase;
    }

    public LiveData<String> getErro() {
        return erro;
    }

    public LiveData<AdminOutPut> getSucesso() {
        return sucesso;
    }

    @RequiresApi(api = Build.VERSION_CODES.O)
    public void publicar(String titulo, String descricao, NivelPerigo nivelPerigo){

        if(titulo == null || titulo.isBlank()){
            erro.setValue("Título é obrigatório");
            return;
        }
        if(descricao == null || descricao.isBlank()){
            erro.setValue("Descrição é obrigatória");
            return;
        }
        if(nivelPerigo == null){
            erro.setValue("Nível de perigo é obrigatório");
            return;
        }

        try {
            AdminInput input = new AdminInput(titulo, descricao, nivelPerigo);
            AdminOutPut output = publicarAlertaUseCase.publicarAlerta(input);
            sucesso.setValue(output);
        } catch (RuntimeException e) {
            erro.setValue(e.getMessage());
        }
    }
}