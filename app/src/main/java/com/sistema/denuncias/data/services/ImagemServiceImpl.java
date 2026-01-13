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

    public Imagem anexarImagem(byte[] arquivo) {
        ImagemEntity imagemEntity = new ImagemEntity();
        imagemEntity.setArquivo(arquivo);

        // Capturar o id da imagem gerado pelo banco
        long idGerado = imagemDao.anexarImagem(imagemEntity);

        Imagem imagem = new Imagem(arquivo);
        imagem.setId(idGerado);
        imagem.setArquivo(arquivo);

        return imagem;
    }
}
