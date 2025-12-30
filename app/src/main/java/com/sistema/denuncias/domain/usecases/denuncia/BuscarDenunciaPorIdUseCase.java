package com.sistema.denuncias.domain.usecases.denuncia;

import com.sistema.denuncias.domain.entities.Denuncia;
import com.sistema.denuncias.domain.repository.DenunciaRepository;

public class BuscarDenunciaPorIdUseCase {

    private final DenunciaRepository denunciaRepository;

    public BuscarDenunciaPorIdUseCase(DenunciaRepository denunciaRepository) {
        this.denunciaRepository = denunciaRepository;
    }

    public DenunciaOutput buscarDenuncia(DenunciaInput input){
        Denuncia denuncia = denunciaRepository.buscarDenuncia(input.idDenuncia);

        if(denuncia == null){
            throw new RuntimeException("Denúncia não encontrada");
        }

        return new DenunciaOutput(denuncia.getId(), denuncia.getStatus(), denuncia.getDescricao());
    }
}
