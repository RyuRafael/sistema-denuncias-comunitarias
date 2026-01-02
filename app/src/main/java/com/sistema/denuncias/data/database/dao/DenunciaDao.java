package com.sistema.denuncias.data.database.dao;

import androidx.room.Insert;
import androidx.room.Query;

import com.sistema.denuncias.data.database.entities.DenunciaEntity;

import java.util.List;

public interface DenunciaDao {

    @Insert()
    void salvar(DenunciaEntity denuncia);

    @Query("SELECT * FROM denuncia WHERE id_denuncia = :id LIMIT 1")
    void buscarDenuncia(Long id);

    @Query("SELECT * FROM denuncia")
    List<DenunciaEntity> denuncias();

    @Query("SELECT * FROM denuncia WHERE id_usuario = :idUsuario LIMIT 1")
    List<DenunciaEntity> denunciasUsuario();
}
