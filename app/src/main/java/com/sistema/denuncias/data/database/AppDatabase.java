package com.sistema.denuncias.data.database;

import androidx.room.BuiltInTypeConverters;
import androidx.room.Database;
import androidx.room.RoomDatabase;
import androidx.room.TypeConverters;


import com.sistema.denuncias.data.database.dao.AlertaDao;
import com.sistema.denuncias.data.database.dao.DenunciaDao;
import com.sistema.denuncias.data.database.dao.ImagemDao;
import com.sistema.denuncias.data.database.dao.LocalizacaoDao;
import com.sistema.denuncias.data.database.dao.UsuarioDao;
import com.sistema.denuncias.data.database.entities.AlertaEntity;
import com.sistema.denuncias.data.database.entities.DenunciaEntity;
import com.sistema.denuncias.data.database.entities.ImagemEntity;
import com.sistema.denuncias.data.database.entities.LocalizacaoEntity;
import com.sistema.denuncias.data.database.entities.UsuarioEntity;

@Database(
        entities = {
                UsuarioEntity.class,
                DenunciaEntity.class,
                AlertaEntity.class,
                ImagemEntity.class,
                LocalizacaoEntity.class

        },
        version = 1
)

public abstract class AppDatabase extends RoomDatabase {

    public abstract UsuarioDao usuarioDao();
    public abstract DenunciaDao denunciaDao();
    public abstract AlertaDao alertaDao();
    public abstract ImagemDao imagemDao();
    public abstract LocalizacaoDao localizacaoDao();

}
