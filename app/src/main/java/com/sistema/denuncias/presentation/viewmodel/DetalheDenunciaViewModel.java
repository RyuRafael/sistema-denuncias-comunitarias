package com.sistema.denuncias.presentation.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.sistema.denuncias.domain.usecases.denuncia.BuscarDenunciaPorIdUseCase;
import com.sistema.denuncias.domain.usecases.denuncia.DenunciaOutput;

public class DetalheDenunciaViewModel extends ViewModel {

    private final BuscarDenunciaPorIdUseCase buscarDenunciaPorIdUseCase;

    // MutableLiveData para exibir  mensagens de erro, denúncia não encontrada
    private final MutableLiveData<String> erro = new MutableLiveData<>();

    // LiveData para mensagem de sucesso, denúncia carregada
    private final MutableLiveData<DenunciaOutput> sucesso = new MutableLiveData<>();

    public DetalheDenunciaViewModel(BuscarDenunciaPorIdUseCase buscarDenunciaPorIdUseCase) {
        this.buscarDenunciaPorIdUseCase = buscarDenunciaPorIdUseCase;
    }

    // gets de erro e sucesso
    public LiveData<String> getErro(){
        return erro;
    }
    public  LiveData<DenunciaOutput> getSucesso(){
        return sucesso;
    }

    // Método chamado pela UI para carregar os dados da denúncia pelo ID

    public void carregarDenuncia(Long idDenuncia){
        if(idDenuncia == null){
            erro.setValue("Denúncia não encontrada"); // mensagem de erro
            return;
        }

        try {
            // chama o método do use case para encontrar denúncia pelo id
            Long id = idDenuncia;
            DenunciaOutput output = buscarDenunciaPorIdUseCase.buscarDenuncia(id);
            sucesso.setValue(output); // notifica a Ui/DetalheDenunciaActivity com sucesso

        } catch (RuntimeException e) {
            erro.setValue(e.getMessage());
        }
    }
}
