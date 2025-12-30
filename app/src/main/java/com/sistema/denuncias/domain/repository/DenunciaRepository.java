package com.sistema.denuncias.domain.repository;

import com.sistema.denuncias.domain.entities.Denuncia;

import java.util.List;

public interface DenunciaRepository {

    // Salvar Denúncia
    Denuncia salvar(Denuncia denuncia);

    // Listar Denúncia por id
    Denuncia buscarDenuncia(Long idDenuncia);

    // Listar todas as denúncias
    List<Denuncia> listarDenuncias();

    // Listar todas as denúncias de um usuário
    List<Denuncia> listarDenunciasUser(Long idUsuario);
}
