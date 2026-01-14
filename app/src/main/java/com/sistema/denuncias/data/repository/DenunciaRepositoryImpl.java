package com.sistema.denuncias.data.repository;

import com.sistema.denuncias.data.database.dao.DenunciaDao;
import com.sistema.denuncias.data.database.dao.ImagemDao;
import com.sistema.denuncias.data.database.dao.LocalizacaoDao;
import com.sistema.denuncias.data.database.entities.DenunciaEntity;
import com.sistema.denuncias.data.database.entities.ImagemEntity;
import com.sistema.denuncias.data.database.entities.LocalizacaoEntity;
import com.sistema.denuncias.domain.entities.Denuncia;
import com.sistema.denuncias.domain.entities.Imagem;
import com.sistema.denuncias.domain.entities.Localizacao;
import com.sistema.denuncias.domain.enums.NivelUrgencia;
import com.sistema.denuncias.domain.enums.StatusDenuncia;
import com.sistema.denuncias.domain.enums.TipoOcorrencia;
import com.sistema.denuncias.domain.repository.DenunciaRepository;

import java.util.ArrayList;
import java.util.List;

public class DenunciaRepositoryImpl implements DenunciaRepository {

    private final DenunciaDao denunciaDao;
    private final ImagemDao imagemDao;
    private final LocalizacaoDao localizacaoDao;

    public DenunciaRepositoryImpl(DenunciaDao denunciaDao, ImagemDao imagemDao, LocalizacaoDao localizacaoDao) {
        this.denunciaDao = denunciaDao;
        this.imagemDao = imagemDao;
        this.localizacaoDao = localizacaoDao;
    }


    // Salvar denúncia no db

    public Denuncia salvar(Denuncia denuncia) {

        DenunciaEntity entity = toEntity(denuncia);

        if(denuncia.getImagem() != null){
            entity.setIdImagem(denuncia.getImagem().getId());
        }
        if(denuncia.getLocalizacao() != null){
            entity.setIdLocalizacao(denuncia.getLocalizacao().getId());
        }

        denunciaDao.salvar(entity);
        denuncia.setId(entity.getId());

        return denuncia;
    }

    // Implementando o método buscar denúncia

    public Denuncia buscarDenuncia(Long idDenuncia) {

        DenunciaEntity entity = denunciaDao.buscarDenuncia(idDenuncia);
        
        if(entity == null){
            return null;
        }
        
        return toDomain(entity);
    }

    // Recupera total de denúncias falsas
    public int denunciasFalsas(Long idUsuario){
        int total = denunciaDao.quantidadeDenunciasFalsas(idUsuario);
        return total;
    }
    // Implementando o método de listar todas as denúncias

    public List<Denuncia> listarDenuncias() {
        List<DenunciaEntity> entityList = denunciaDao.listarDenuncias();
        List<Denuncia> denuncias = new ArrayList<>();

        for(DenunciaEntity lista: entityList){
            denuncias.add(toDomain(lista));
        }

        return denuncias;
    }

    // Implementando o método de listar denúncias do usuário

    public List<Denuncia> listarDenunciasUser(Long idUsuario) {
        List<DenunciaEntity> entityList = denunciaDao.denunciasUsuario(idUsuario);
        List<Denuncia> denuncias = new ArrayList<>();

        for(DenunciaEntity lista: entityList){
            denuncias.add(toDomain(lista));
        }
        return  denuncias;
    }

    // Alterar Status da denúncia
    @Override
    public void alterar(Denuncia denuncia) {
        DenunciaEntity entity = new DenunciaEntity();

        String status= denuncia.getStatus().name();

        denunciaDao.alterar(status, denuncia.getId());
    }

    // Enviar dados da denúncia para toEntity
    private DenunciaEntity toEntity(Denuncia denuncia){
        DenunciaEntity entity = new DenunciaEntity();

        String tipoOcorrencia = denuncia.getTipoOcorrencia().name();
        String nivelUrgencia = denuncia.getNivelUrgencia().name();
        String statusDenuncia = denuncia.getStatus().name();

        entity.setId(denuncia.getId());
        entity.setIdUsuario(denuncia.getUsuario().getId());
        entity.setTipoOcorrencia(tipoOcorrencia);
        entity.setNivelUrgencia(nivelUrgencia);
        entity.setDescricao(denuncia.getDescricao());
        entity.setStatusDenuncia(statusDenuncia);
        entity.setVericidade(denuncia.isVericidade());
        entity.setDataHora(denuncia.getDataHora());

        return entity;
    }

    // Pega dados do banco de dados e reconstrói o usuário
    private Denuncia toDomain(DenunciaEntity entity){

        Denuncia denuncia = new Denuncia(); // Sobre carga com construtor vazio
                                            // Apenas para populaçaõ do banco

        denuncia.setId(entity.getId());
        denuncia.setTipoOcorrencia(TipoOcorrencia.valueOf(entity.getTipoOcorrencia()));
        denuncia.setNivelUrgencia(NivelUrgencia.valueOf(entity.getNivelUrgencia()));
        denuncia.setDescricao(entity.getDescricao());
        denuncia.setStatus(StatusDenuncia.valueOf(entity.getStatusDenuncia()));
        denuncia.setVericidade(entity.isVericidade());
        denuncia.setDataHora(entity.getDataHora());


        if (entity.getIdImagem() != null) {
            ImagemEntity imgEnt = imagemDao.buscarPorId(entity.getIdImagem());
            if (imgEnt != null) {
                Imagem imagem = new Imagem(imgEnt.getArquivo());
                imagem.setId(imgEnt.getId());
                imagem.setArquivo(imgEnt.getArquivo());
                denuncia.setImagem(imagem);
            }
        }

        if (entity.getIdLocalizacao() != null) {
            LocalizacaoEntity locEnt = localizacaoDao.buscarPorId(entity.getIdLocalizacao());
            if (locEnt != null) {
                Localizacao loc = new Localizacao(locEnt.getLatitude(), locEnt.getLongitude());
                loc.setId(locEnt.getId());
                denuncia.setLocalizacao(loc);
            }
        }

        return denuncia;
    }
}
