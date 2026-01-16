package com.sistema.denuncias.data.database.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import com.sistema.denuncias.data.database.entities.AlertaEntity;

import java.util.List;

@Dao
public interface AlertaDao {

    @Insert()
    void salvar(AlertaEntity alerta);

    @Query("SELECT * FROM alerta")
    List<AlertaEntity> listaAlerta();

    @Query("DELETE FROM alerta WHERE id_alerta = :idAlerta ")
       void excluirAlerta(Long idAlerta);
}
