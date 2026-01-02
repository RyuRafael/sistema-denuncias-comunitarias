package com.sistema.denuncias.data.services;

import com.sistema.denuncias.domain.entities.Imagem;
import com.sistema.denuncias.domain.services.ImagemService;

public class ImagemServiceImpl implements ImagemService {

    // TODO: Implementação temporária.
    // Futuramente este service poderá salvar a imagem em banco, storage ou API externa.
    @Override
    public Imagem anexarImagem(byte[] arquivo) {
        Imagem  imagem = new Imagem(arquivo);
        return  imagem;
    }
}
