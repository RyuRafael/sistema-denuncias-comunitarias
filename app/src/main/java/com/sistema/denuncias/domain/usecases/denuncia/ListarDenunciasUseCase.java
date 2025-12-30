package com.sistema.denuncias.domain.usecases.denuncia;

import com.sistema.denuncias.domain.repository.DenunciaRepository;

public class ListarDenunciasUseCase {

    private final DenunciaRepository denunciaRepository;

    public ListarDenunciasUseCase(DenunciaRepository denunciaRepository) {
        this.denunciaRepository = denunciaRepository;
    }

    public DenunciaOutput listarDenuncias(){
        return new DenunciaOutput(denunciaRepository.listarDenuncias());
    }
}
