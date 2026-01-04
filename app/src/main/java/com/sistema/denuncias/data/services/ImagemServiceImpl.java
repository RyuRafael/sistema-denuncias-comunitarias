package com.sistema.denuncias.data.services;

import com.sistema.denuncias.data.database.dao.ImagemDao;
import com.sistema.denuncias.data.database.entities.ImagemEntity;
import com.sistema.denuncias.domain.entities.Imagem;
import com.sistema.denuncias.domain.services.ImagemService;

public class ImagemServiceImpl implements ImagemService {

    private final ImagemDao imagemDao;

    public ImagemServiceImpl(ImagemDao imagemDao) {
        this.imagemDao = imagemDao;
    }

    @Override
    public Imagem anexarImagem(byte[] arquivo) {

        if (arquivo == null || arquivo.length == 0) {
            throw new RuntimeException("Arquivo de imagem inválido");
        }

        ImagemEntity imagemEntity = new ImagemEntity();
        imagemEntity.setArquivo(arquivo);
        imagemDao.anexarImagem(imagemEntity);

        Imagem imagem = new Imagem(arquivo);
        imagem.setId(imagemEntity.getId());
        imagem.setArquivo(imagemEntity.getArquivo());

        return imagem;
    }
}
