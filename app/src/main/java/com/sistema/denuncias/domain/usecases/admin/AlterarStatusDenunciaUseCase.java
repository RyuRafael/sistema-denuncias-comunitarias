package com.sistema.denuncias.domain.usecases.admin;

import com.sistema.denuncias.application.auth.AuthSession;
import com.sistema.denuncias.domain.entities.Denuncia;
import com.sistema.denuncias.domain.enums.StatusDenuncia;
import com.sistema.denuncias.domain.repository.DenunciaRepository;
import com.sistema.denuncias.domain.usecases.denuncia.DenunciaOutput;

public class AlterarStatusDenunciaUseCase {

    private final DenunciaRepository denunciaRepository;
    private final AuthSession authSession;

    public AlterarStatusDenunciaUseCase(DenunciaRepository denunciaRepository, AuthSession authSession) {
        this.denunciaRepository = denunciaRepository;
        this.authSession = authSession;
    }

    public AlterarStatusDenunciaOutPut alterarStatus(Long idDenuncia, StatusDenuncia status) {

        if(!authSession.isAutenticado()){
            throw new RuntimeException("Usuário não autenticado");
        }
        if(!authSession.isAdmin()){
            throw new RuntimeException("Usuário não autorizado");
        }

        Denuncia denuncia = denunciaRepository.buscarDenuncia(idDenuncia);

        if(denuncia == null){
            throw new RuntimeException("Denúncia não encontrada");
        }

        denuncia.alterarStatus(status);
        denunciaRepository.alterar(denuncia);

        AlterarStatusDenunciaOutPut output = new AlterarStatusDenunciaOutPut(

                denuncia.getTipoOcorrencia(),
                denuncia.getDescricao(),
                denuncia.getStatus(),
                denuncia.getNivelUrgencia(),
                denuncia.getDataHora(),
                denuncia.getImagem() != null ? denuncia.getImagem().getArquivo() : null,
                denuncia.getLocalizacao() != null ? denuncia.getLocalizacao().getLatitude() : null,
                denuncia.getLocalizacao() != null ? denuncia.getLocalizacao().getLongitude() : null
        );

        return  output;
    }
}
