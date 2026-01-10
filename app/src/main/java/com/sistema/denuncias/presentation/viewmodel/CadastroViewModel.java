package com.sistema.denuncias.presentation.viewmodel;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.sistema.denuncias.domain.usecases.usuario.CriarContaInput;
import com.sistema.denuncias.domain.usecases.usuario.CriarContaOutPut;
import com.sistema.denuncias.domain.usecases.usuario.CriarContaUseCase;

public class CadastroViewModel extends ViewModel {

    // Chamar useCase para criar conta
    private final CriarContaUseCase criarContaUseCase;

    // LiveData para informar o android do erro
    private final MutableLiveData<String> erro = new MutableLiveData<>();

    // MutableLiveData para exibir  mensagens de sucesso
    private final MutableLiveData<CriarContaOutPut> sucesso = new MutableLiveData<>();


    public CadastroViewModel(CriarContaUseCase criarContaUseCase) {
        this.criarContaUseCase = criarContaUseCase;
    }

    // get de erro/sucesso
    public MutableLiveData<String> getErro() {
        return erro;
    }

    public MutableLiveData<CriarContaOutPut> getSucesso() {
        return sucesso;
    }

    // Função utilizada pelo activity para obter dados da tela
    public void registrar(String nome, String email, String senha, String cep){

        // Verificação dos atributos de Registro
        if(nome == null || nome.isBlank()){
            erro.setValue("Nome obrigatório");
            return;
        }
        if(email == null || email.isBlank()){
            erro.setValue("Email obrigatório");
            return;
        }
        if(senha == null || senha.isBlank()){
            erro.setValue("Senha obrigatório");
            return;
        }
        if(cep == null || cep.isBlank()){
            erro.setValue("Cep obrigatório");
            return;
        }

        try {
            CriarContaInput input = new CriarContaInput(nome, email, senha, cep);
            CriarContaOutPut outPut = criarContaUseCase.criar(input); // Cadastra novo usuário
            sucesso.setValue(outPut);
        }catch (RuntimeException e){
            erro.setValue(e.getMessage());
        }
    }
}
