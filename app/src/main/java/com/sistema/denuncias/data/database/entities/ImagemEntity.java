package com.sistema.denuncias.data.database.entities;


import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "imagem")
public class ImagemEntity {

    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id_imagem")
    private Long id;

    @ColumnInfo(name = "url")
    private String url;

    @ColumnInfo(name = "arquivo", typeAffinity = ColumnInfo.BLOB)
    private byte[] arquivo;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public byte[] getArquivo() {
        return arquivo;
    }

    public void setArquivo(byte[] arquivo) {
        this.arquivo = arquivo;
    }
}
