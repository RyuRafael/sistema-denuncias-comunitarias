package com.sistema.denuncias.data.repository;

import com.sistema.denuncias.domain.entities.Denuncia;
import com.sistema.denuncias.domain.repository.DenunciaRepository;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class DenunciaRepositoryImpl implements DenunciaRepository {

    // TODO: Implementação temporaria usando lista como memória.
    List<Denuncia> denuncias = new ArrayList<>();

    // Implementando o método salvar denúncia
    @Override
    public Denuncia salvar(Denuncia denuncia) {
        if(denuncia.getId() == null){
            denuncia.setId((long)(denuncias.size() + 1));
            }
        denuncias.add(denuncia);

        return denuncia;
    }

    // Implementando o método buscar denúncia
    @Override
    public Denuncia buscarDenuncia(Long idDenuncia) {

        for(Denuncia list: denuncias){
            if(list.getId().equals(idDenuncia)){
                return list;
            }
        }
        return null;
    }

    // Implementando o método de listar todas as denúncias
    @Override
    public List<Denuncia> listarDenuncias() {
        return denuncias;
    }

    // Implementando o método de listar denúncias do usuário
    @Override
    public List<Denuncia> listarDenunciasUser(Long idUsuario) {

        List<Denuncia> denunciasUsuario = new ArrayList<>();

        for(Denuncia list: denuncias){
            if(list.getUsuario().getId().equals(idUsuario)){
                denunciasUsuario.add(list);
            }
        }
        return denunciasUsuario;
    }
}
