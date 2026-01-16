package com.sistema.denuncias.data.repository;

import com.sistema.denuncias.data.database.dao.AlertaDao;
import com.sistema.denuncias.data.database.entities.AlertaEntity;
import com.sistema.denuncias.domain.entities.Alerta;
import com.sistema.denuncias.domain.entities.Usuario;
import com.sistema.denuncias.domain.enums.NivelPerigo;
import com.sistema.denuncias.domain.repository.AlertaRepository;

import java.util.ArrayList;
import java.util.List;

public class AlertaRepositoryImpl implements AlertaRepository {

    private final AlertaDao alertaDao;

    public AlertaRepositoryImpl(AlertaDao alertaDao) {
        this.alertaDao = alertaDao;
    }

    // Salvar alertas
    public Alerta salvar(Alerta alerta) {

        AlertaEntity entity = toEntity(alerta);
        alertaDao.salvar(entity);
        alerta.setId(entity.getId());

        return alerta;
    }

    public List<Alerta> listaAlerta() {

        List<AlertaEntity> entityList = alertaDao.listaAlerta();
        List<Alerta> alertas = new ArrayList<>();

        for(AlertaEntity entity: entityList){
            alertas.add(toDomain(entity));
        }

        return alertas;
    }

    // Excluir alerta
    @Override
    public void excluirAlerta(Long idAlerta) {

        alertaDao.excluirAlerta(idAlerta);
    }

    // Enviar dados do objeto para toEntity

    private AlertaEntity toEntity(Alerta alerta){

        AlertaEntity entity = new AlertaEntity();

        String nivelPerigo = alerta.getNivelPerigo().name();

        entity.setId(alerta.getId());
        entity.setIdUsuario(alerta.getUsuario().getId());
        entity.setTitulo(alerta.getTitulo());
        entity.setDescricao(alerta.getDescricao());
        entity.setNivelPerigo(nivelPerigo);
        entity.setDataHora(alerta.getDataHora());

        return entity;
    }

    // Reconstruir o objetos com dados do banco de dados

    private Alerta toDomain(AlertaEntity entity){

        Alerta alerta = new Alerta();
        Usuario usuario = new Usuario();
        usuario.setId(entity.getId());

        alerta.setId(entity.getId());
        alerta.setTitulo(entity.getTitulo());
        alerta.setDescricao(entity.getDescricao());
        alerta.setNivelPerigo(NivelPerigo.valueOf(entity.getNivelPerigo()));
        alerta.setDataHora(entity.getDataHora());

        return alerta;
    }
}
