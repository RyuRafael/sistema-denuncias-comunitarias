package com.sistema.denuncias.domain.services;

import com.sistema.denuncias.domain.entities.Localizacao;

public interface LocalizacaoService {

    Localizacao criarLocalizacao(Double latitude, Double longitude);
}
