package com.sistema.denuncias.data.database.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import com.sistema.denuncias.data.database.entities.LocalizacaoEntity;

@Dao
public interface LocalizacaoDao {

    @Insert()
    void anexarLocalizacao(LocalizacaoEntity localizacao);

    @Query("SELECT * FROM localizacao WHERE id_localizacao = :id LIMIT 1")
    LocalizacaoEntity buscarPorId(Long id);
}
