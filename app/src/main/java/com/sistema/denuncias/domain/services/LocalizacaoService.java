package com.sistema.denuncias.domain.services;

import com.sistema.denuncias.domain.entities.Localizacao;

public interface LocalizacaoService {

    Localizacao anexarLocalizacao(Double latitude, Double longitude);
}
