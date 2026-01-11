package com.sistema.denuncias.presentation.viewmodel;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.sistema.denuncias.domain.enums.StatusDenuncia;
import com.sistema.denuncias.domain.usecases.admin.AlterarStatusDenunciaOutPut;
import com.sistema.denuncias.domain.usecases.admin.AlterarStatusDenunciaUseCase;
import com.sistema.denuncias.domain.usecases.denuncia.BuscarDenunciaPorIdUseCase;
import com.sistema.denuncias.domain.usecases.denuncia.DenunciaOutput;

public class AdminAlterarDenunciaViewModel extends ViewModel {

    private final AlterarStatusDenunciaUseCase alterarStatusDenunciaUseCase;
    private final BuscarDenunciaPorIdUseCase buscarDenunciaPorIdUseCase;

    private final MutableLiveData<String> erro = new MutableLiveData<>();
    private final MutableLiveData<AlterarStatusDenunciaOutPut> sucesso = new MutableLiveData<>();

    // MutableLiveData para exibir  mensagens de erro, denúncia não encontrada
    private final MutableLiveData<String> erroDetalhes = new MutableLiveData<>();

    // LiveData para mensagem de sucesso, denúncia carregada
    private final MutableLiveData<DenunciaOutput> sucessoDetalhes = new MutableLiveData<>();

    public AdminAlterarDenunciaViewModel(AlterarStatusDenunciaUseCase alterarStatusDenunciaUseCase, BuscarDenunciaPorIdUseCase buscarDenunciaPorIdUseCase) {
        this.alterarStatusDenunciaUseCase = alterarStatusDenunciaUseCase;
        this.buscarDenunciaPorIdUseCase = buscarDenunciaPorIdUseCase;
    }


    public MutableLiveData<String> getErro() {
        return erro;
    }

    public MutableLiveData<AlterarStatusDenunciaOutPut> getSucesso() {
        return sucesso;
    }

    public MutableLiveData<String> getErroDetalhes() {
        return erroDetalhes;
    }

    public MutableLiveData<DenunciaOutput> getSucessoDetalhes() {
        return sucessoDetalhes;
    }

    public void carregarDetalhes(Long id){

        if(id == null){
            erroDetalhes.setValue("Denúncia não encontrada"); // mensagem de erro
            return;
        }

        try {
            // chama o método do use case para encontrar denúncia pelo id
            DenunciaOutput output = buscarDenunciaPorIdUseCase.buscarDenuncia(id);
            sucessoDetalhes.setValue(output); // notifica a Ui/DetalheDenunciaActivity com sucesso

        } catch (RuntimeException e) {
            erroDetalhes.setValue(e.getMessage());
        }

    }

    public void alterar(Long id, StatusDenuncia statusDenuncia){

        if(id == null){
            erro.setValue("Denúncia não encontrada");
            return;
        }
        if(statusDenuncia == null){
            erro.setValue("Status inválido");
            return;
        }

        try {
            AlterarStatusDenunciaOutPut outPut = alterarStatusDenunciaUseCase.alterarStatus(id, statusDenuncia);
            sucesso.setValue(outPut);

        }catch (RuntimeException e){
            erro.setValue(e.getMessage());
        }
    }
}
