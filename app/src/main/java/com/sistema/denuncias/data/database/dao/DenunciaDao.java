package com.sistema.denuncias.data.database.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import com.sistema.denuncias.data.database.entities.DenunciaEntity;

import java.util.List;

@Dao
public interface DenunciaDao {

    // Salvar nova denúncia
    @Insert()
    void salvar(DenunciaEntity denuncia);

    // Selecionar denúncias por id
    @Query("SELECT * FROM denuncia WHERE id_denuncia = :id LIMIT 1")
    DenunciaEntity buscarDenuncia(Long id);

    // Selecionar todas as denúncias
    @Query("SELECT * FROM denuncia")
    List<DenunciaEntity> listarDenuncias();

    // Selecionar todas as denúncias de um usuário
    @Query("SELECT * FROM denuncia WHERE id_usuario = :idUsuario LIMIT 1")
    List<DenunciaEntity> denunciasUsuario(Long idUsuario);

    @Query("SELECT COUNT(*) FROM denuncia WHERE vericidade = 0 AND id_usuario = :idUsuario")
    int quantidadeDenunciasFalsas(Long idUsuario);

    // Alterar status da denúncia
    @Query("UPDATE denuncia SET status_denuncia = :novoStatus Where id_denuncia = :idDenuncia")
    void alterar(String novoStatus, Long idDenuncia);
}
