package com.sistema.denuncias.domain.services;

import com.sistema.denuncias.domain.entities.Imagem;

public interface ImagemService {

    Imagem anexarImagem(byte[] arquivo);
}
