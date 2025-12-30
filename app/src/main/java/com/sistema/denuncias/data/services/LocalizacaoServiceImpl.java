package com.sistema.denuncias.data.services;

import com.sistema.denuncias.domain.entities.Localizacao;
import com.sistema.denuncias.domain.services.LocalizacaoService;

public class LocalizacaoServiceImpl implements LocalizacaoService {

    // TODO: Implementação temporária.
    // Futuramente a localização poderá ser obtida através do gps
    @Override
    public Localizacao criarLocalizacao(Double latitude, Double longitude) {
        Localizacao localizacao = new Localizacao(latitude,longitude);
        return localizacao;
    }
}
