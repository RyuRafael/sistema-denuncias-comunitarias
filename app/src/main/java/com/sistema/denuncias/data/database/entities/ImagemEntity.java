package com.sistema.denuncias.data.database.entities;


import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "imagem")
public class ImagemEntity {

    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id_imagem")
    private Long id;

    @ColumnInfo(name = "id_denuncia")
    private Long idDenuncia;

    @ColumnInfo(name = "url")
    private String url;

    @ColumnInfo(name = "arquivo")
    private byte[] arquivo;
}
