package com.sistema.denuncias.data.services;

import com.sistema.denuncias.data.database.dao.LocalizacaoDao;
import com.sistema.denuncias.data.database.entities.LocalizacaoEntity;
import com.sistema.denuncias.domain.entities.Localizacao;
import com.sistema.denuncias.domain.services.LocalizacaoService;

public class LocalizacaoServiceImpl implements LocalizacaoService {

    private final LocalizacaoDao localizacaoDao;

    public LocalizacaoServiceImpl(LocalizacaoDao localizacaoDao) {
        this.localizacaoDao = localizacaoDao;
    }

    public Localizacao anexarLocalizacao(Double latitude, Double longitude) {

        LocalizacaoEntity localizacaoEntity = new LocalizacaoEntity();

        localizacaoEntity.setLatitude(latitude);
        localizacaoEntity.setLongitude(longitude);

        localizacaoDao.anexarLocalizacao(localizacaoEntity);

        Localizacao localizacao = new Localizacao(latitude, longitude);

        localizacao.setId(localizacaoEntity.getId());
        localizacao.setLatitude(localizacaoEntity.getLatitude());
        localizacao.setLongitude(localizacaoEntity.getLongitude());

        return localizacao;
    }
}
