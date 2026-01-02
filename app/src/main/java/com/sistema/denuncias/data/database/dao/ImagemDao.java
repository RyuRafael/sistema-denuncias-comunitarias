package com.sistema.denuncias.data.database.dao;

import androidx.room.Insert;

import com.sistema.denuncias.data.database.entities.ImagemEntity;

public interface ImagemDao {

    @Insert()
    void anexarImagem(ImagemEntity imagemEntity);
}
