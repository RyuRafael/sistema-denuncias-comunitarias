package com.sistema.denuncias.data.database.dao;

import androidx.room.Insert;

import com.sistema.denuncias.data.database.entities.LocalizacaoEntity;

public interface LocalizacaoDao {

    @Insert()
    void anexarLocalizacao(LocalizacaoEntity localizacao);
}
