    package com.sistema.denuncias.presentation.viewmodel;

    import android.os.Build;

    import androidx.annotation.RequiresApi;
    import androidx.lifecycle.LiveData;
    import androidx.lifecycle.MutableLiveData;
    import androidx.lifecycle.ViewModel;

    import com.sistema.denuncias.domain.enums.NivelUrgencia;
    import com.sistema.denuncias.domain.enums.TipoOcorrencia;
    import com.sistema.denuncias.domain.usecases.denuncia.DenunciaInput;
    import com.sistema.denuncias.domain.usecases.denuncia.DenunciaOutput;
    import com.sistema.denuncias.domain.usecases.denuncia.RegistrarDenunciaUseCase;

    import java.time.LocalDateTime;

    public class RegistrarDenunciaViewModel extends ViewModel {

        private final RegistrarDenunciaUseCase registrarDenunciaUseCase;

        // MutableLiveData para exibir  mensagens de erro
        private final MutableLiveData<String> erro = new MutableLiveData<>();

        // MutableLiveData para exibir  mensagens de sucesso
        private final MutableLiveData<DenunciaOutput> sucesso = new MutableLiveData<>();


        public RegistrarDenunciaViewModel(RegistrarDenunciaUseCase registrarDenunciaUseCase) {
            this.registrarDenunciaUseCase = registrarDenunciaUseCase;
        }

        // gets de erro e sucesso
        public LiveData<String> getErro(){
            return erro;
        }

        public LiveData<DenunciaOutput> getSucesso(){
            return sucesso;
        }

        // Função utilizada pelo activity para obter dados da tela
        @RequiresApi(api = Build.VERSION_CODES.O)
        public void registrar(TipoOcorrencia tipoOcorrencia,
                              NivelUrgencia nivelUrgencia,
                              String descricao,
                              double latitude,
                              double longitude,
                              byte[] imagem){

            if (tipoOcorrencia == null){
                erro.setValue("Tipo de ocorrência obrigatório");
                return;
            }
            if (nivelUrgencia == null){
                erro.setValue("Nível de urgência obrigatório");
                return;
            }
            if (descricao == null || descricao.isBlank()){
                erro.setValue("Descrição obrigatório");
                return;
            }
            if (imagem == null || imagem.length == 0){
                erro.setValue("Imagem obrigatória");
                return;
            }

            LocalDateTime dataHora = LocalDateTime.now();

            try {
                DenunciaInput input = new DenunciaInput(tipoOcorrencia, nivelUrgencia, descricao, dataHora, latitude, longitude, imagem);
                DenunciaOutput output = registrarDenunciaUseCase.execute(input); // Chama o useCae para registrar com os dados recebidos pela Ui
                sucesso.setValue(output);

            } catch (RuntimeException e) {
                erro.setValue(e.getMessage()); // Erro ao registrar Denúncia
            }

        }
    }
