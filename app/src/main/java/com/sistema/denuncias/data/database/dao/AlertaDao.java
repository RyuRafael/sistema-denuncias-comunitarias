package com.sistema.denuncias.data.database.dao;

import androidx.room.Insert;
import androidx.room.Query;

import com.sistema.denuncias.data.database.entities.AlertaEntity;

import java.util.List;

public interface AlertaDao {

    @Insert()
    void salvar(AlertaEntity alerta);

    @Query("SELECT * FROM alerta")
    List<AlertaEntity> listaAlerta();
}
