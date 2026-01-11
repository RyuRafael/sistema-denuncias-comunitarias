package com.sistema.denuncias.data.database;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;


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

    private static AppDatabase INSTANCE;

    public abstract UsuarioDao usuarioDao();
    public abstract DenunciaDao denunciaDao();
    public abstract AlertaDao alertaDao();
    public abstract ImagemDao imagemDao();
    public abstract LocalizacaoDao localizacaoDao();

    public static AppDatabase getInstance(Context context) {
        if (INSTANCE == null) {
            INSTANCE = Room.databaseBuilder(
                    context.getApplicationContext(),
                    AppDatabase.class,
                    "sistema_denuncias.db"
            ).allowMainThreadQueries().build();
        }
        return INSTANCE;
    }

}
