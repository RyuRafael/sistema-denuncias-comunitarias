package com.sistema.denuncias.presentation.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.sistema.denuncias.domain.entities.Denuncia;
import com.sistema.denuncias.domain.usecases.denuncia.ListarDenunciasUseCase;

import java.util.List;

public class HomeViewModel extends ViewModel {

    private ListarDenunciasUseCase listarDenunciasUseCase;

    private final MutableLiveData<List<Denuncia>> denuncias = new MutableLiveData<>();
    private final MutableLiveData<String> erro = new  MutableLiveData<>();

    public HomeViewModel(ListarDenunciasUseCase listarDenunciasUseCase) {
        this.listarDenunciasUseCase = listarDenunciasUseCase;
    }

    public LiveData<List<Denuncia>> getDenuncias() {
        return denuncias;
    }
    public LiveData<String> getErro() {
        return erro;
    }
    public void carregarDenuncias(){
        try {
            List<Denuncia> list = listarDenunciasUseCase.listarDenuncias(); // lista denúncias
            denuncias.setValue(list);
        }catch (RuntimeException e){
            erro.setValue(e.getMessage());
        }
    }

}
