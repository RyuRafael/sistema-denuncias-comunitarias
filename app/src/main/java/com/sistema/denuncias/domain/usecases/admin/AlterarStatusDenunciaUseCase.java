package com.sistema.denuncias.domain.usecases.admin;

import com.sistema.denuncias.domain.entities.Denuncia;
import com.sistema.denuncias.domain.entities.Usuario;
import com.sistema.denuncias.domain.enums.StatusDenuncia;
import com.sistema.denuncias.domain.enums.TipoUsuario;
import com.sistema.denuncias.domain.repository.DenunciaRepository;
import com.sistema.denuncias.domain.repository.UsuarioRepository;

import javax.net.ssl.SSLEngineResult;

public class AlterarStatusDenunciaUseCase {

    private final DenunciaRepository denunciaRepository;

    public AlterarStatusDenunciaUseCase(DenunciaRepository denunciaRepository) {
        this.denunciaRepository = denunciaRepository;
    }


    public AdminOutPut alterarStatus(AdminInput input) {

        Denuncia denuncia = denunciaRepository.buscarDenuncia(input.idDenuncia);

        if(denuncia == null){
            throw new RuntimeException("Denúncia não encontrada");
        }
        if(denuncia.getStatus() != StatusDenuncia.PENDENTE){
            throw new RuntimeException("Denúncia não pode ser alterada");
        }

        denuncia.setStatus(StatusDenuncia.CONCLUIDO);

        return new AdminOutPut(denuncia.getId(), denuncia.getStatus());
    }
}
