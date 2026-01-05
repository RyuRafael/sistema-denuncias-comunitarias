package com.sistema.denuncias.domain.usecases.admin;

import com.sistema.denuncias.application.auth.AuthSession;
import com.sistema.denuncias.domain.entities.Denuncia;
import com.sistema.denuncias.domain.repository.DenunciaRepository;

public class AlterarStatusDenunciaUseCase {

    private final DenunciaRepository denunciaRepository;
    private final AuthSession authSession;

    public AlterarStatusDenunciaUseCase(DenunciaRepository denunciaRepository, AuthSession authSession) {
        this.denunciaRepository = denunciaRepository;
        this.authSession = authSession;
    }


    public void alterarStatus(Long idDenuncia) {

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
        denuncia.alterarStatus();

        denunciaRepository.salvar(denuncia);
    }
}
