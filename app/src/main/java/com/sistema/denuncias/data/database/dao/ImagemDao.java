package com.sistema.denuncias.data.database.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import com.sistema.denuncias.data.database.entities.ImagemEntity;

@Dao
public interface ImagemDao {

    @Insert()
    Long anexarImagem(ImagemEntity imagemEntity);

    @Query("SELECT * FROM imagem WHERE id_imagem = :id LIMIT 1")
    ImagemEntity buscarPorId(Long id);
}
