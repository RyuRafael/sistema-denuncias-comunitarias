package com.sistema.denuncias.domain.usecases.denuncia;

import com.sistema.denuncias.domain.entities.Denuncia;
import com.sistema.denuncias.domain.repository.DenunciaRepository;

import java.util.List;

public class ListarDenunciasUseCase {

    private final DenunciaRepository denunciaRepository;

    public ListarDenunciasUseCase(DenunciaRepository denunciaRepository) {
        this.denunciaRepository = denunciaRepository;
    }

    public List<Denuncia> listarDenuncias(){

        return denunciaRepository.listarDenuncias();
    }
}
