package com.sistema.denuncias.presentation.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.sistema.denuncias.domain.usecases.usuario.FazerLoginInput;
import com.sistema.denuncias.domain.usecases.usuario.FazerLoginOutPut;
import com.sistema.denuncias.domain.usecases.usuario.FazerLoginUseCase;

public class LoginViewModel extends ViewModel {

    private final FazerLoginUseCase fazerLoginUseCase;
    // MutableLiveData para exibir  mensagens de erro
    private final MutableLiveData<String> erro = new MutableLiveData<>();

    // MutableLiveData para exibir  mensagens de sucesso
    private final MutableLiveData<FazerLoginOutPut> sucesso = new MutableLiveData<>();

    public LoginViewModel(FazerLoginUseCase fazerLoginUseCase) {
        this.fazerLoginUseCase = fazerLoginUseCase;
    }

    // gets de erro e sucesso
    public LiveData<String> getErro(){
        return erro;
    }

    public LiveData<FazerLoginOutPut> getSucesso(){
        return sucesso;
    }

    // Recupera email e senha da Ui
    public void login(String email, String senha){

        if(email == null || email.isEmpty()){
            erro.setValue("E-mail obrigatório");
            return;
        }
        if(senha == null || senha.isEmpty()){
            erro.setValue("Senha obrigatória");
            return;
        }

        try {
            FazerLoginInput input = new FazerLoginInput(email, senha);
            FazerLoginOutPut outPut = fazerLoginUseCase.autenticar(input); // Faz login
            sucesso.setValue(outPut);
        }catch (RuntimeException e){
            erro.setValue(e.getMessage());
        }
    }
}
