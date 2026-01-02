package com.sistema.denuncias.data.database.entities;


import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "localizacao")
public class LocalizacaoEntity {

    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id_localizacao")
    private Long id;

    @ColumnInfo(name = "id_denuncia")
    private Long idDenuncia;

    @ColumnInfo(name = "latitude")
    private double latitude;

    @ColumnInfo(name = "longitude")
    private double longitude;
}
