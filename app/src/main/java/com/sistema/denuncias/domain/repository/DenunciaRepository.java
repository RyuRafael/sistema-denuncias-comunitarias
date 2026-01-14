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

    int denunciasFalsas(Long idUsuario);

    // Listar todas as denúncias de um usuário
    List<Denuncia> listarDenunciasUser(Long idUsuario);

    void alterar(Denuncia denuncia);
}
