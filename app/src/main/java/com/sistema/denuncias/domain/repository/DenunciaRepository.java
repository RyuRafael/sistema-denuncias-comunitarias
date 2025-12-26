package com.sistema.denuncias.domain.repository;

import com.sistema.denuncias.domain.entities.Denuncia;

import java.util.List;

public interface DenunciaRepository {
    Denuncia salvar(Denuncia denuncia);
    List<Denuncia> listarDenuncias(Long idUsuario);
}
