package com.sistema.denuncias.domain.usecases.denuncia;

import com.sistema.denuncias.domain.entities.Denuncia;
import com.sistema.denuncias.domain.repository.DenunciaRepository;

public class BuscarDenunciaPorIdUseCase {

    private final DenunciaRepository denunciaRepository;

    public BuscarDenunciaPorIdUseCase(DenunciaRepository denunciaRepository) {
        this.denunciaRepository = denunciaRepository;
    }

    public DenunciaOutput buscarDenuncia(Long idDenuncia){
        Denuncia denuncia = denunciaRepository.buscarDenuncia(idDenuncia);

        if(denuncia == null){
            throw new RuntimeException("Denúncia não encontrada");
        }

        DenunciaOutput output = new DenunciaOutput(

                denuncia.getTipoOcorrencia(),
                denuncia.getDescricao(),
                denuncia.getStatus(),
                denuncia.getNivelUrgencia(),
                denuncia.getDataHora(),
                denuncia.getImagem() != null ? denuncia.getImagem().getArquivo() : null,
                denuncia.getLocalizacao() != null ? denuncia.getLocalizacao().getLatitude() : null,
                denuncia.getLocalizacao() != null ? denuncia.getLocalizacao().getLongitude() : null
        );

        return output;
    }
}
