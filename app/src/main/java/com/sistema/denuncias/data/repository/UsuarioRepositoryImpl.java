package com.sistema.denuncias.data.repository;

import com.sistema.denuncias.data.database.dao.UsuarioDao;
import com.sistema.denuncias.data.database.entities.DenunciaEntity;
import com.sistema.denuncias.data.database.entities.UsuarioEntity;
import com.sistema.denuncias.domain.entities.Usuario;
import com.sistema.denuncias.domain.enums.TipoUsuario;
import com.sistema.denuncias.domain.repository.UsuarioRepository;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


public class UsuarioRepositoryImpl implements UsuarioRepository {

    private final UsuarioDao usuarioDao;

    public UsuarioRepositoryImpl(UsuarioDao usuarioDao) {
        this.usuarioDao = usuarioDao;
    }


    // Salvar usuário no banco de dados
    @Override
    public Usuario salvar(Usuario usuario) {

        UsuarioEntity entity = toEntity(usuario);

        usuarioDao.salvar(entity);

        usuario.setId(entity.getId());
        return usuario;
    }

    // Verificar se o email já existe
    @Override
    public Usuario buscarEmail(String email) {

        UsuarioEntity entity = usuarioDao.buscarPorEmail(email);

        if(entity == null){
        return null;}
        return toDomain(entity);
    }

    // Verificar se o usuário existe
    @Override
    public Usuario buscarPorId(Long id) {

      UsuarioEntity entity = usuarioDao.buscarPorId(id);

      if(entity == null){
          return null;
      }
      return toDomain(entity);
    }

    // Listar todos os usuários cadastrados
    public List<Usuario> listaTodosUsuarios() {
        List<UsuarioEntity> entityList = usuarioDao.listarTodos();
        List<Usuario> usuarios = new ArrayList<>();

        for(UsuarioEntity lista: entityList){
            usuarios.add(toDomain(lista));
        }
        return usuarios;
    }

    // Enviar dados do usuário para toEntity
    private UsuarioEntity toEntity(Usuario usuario){
        UsuarioEntity entity = new UsuarioEntity();

        entity.setId(usuario.getId());
        entity.setNome(usuario.getNome());
        entity.setEmail(usuario.getEmail());
        entity.setSenhaHash(usuario.getSenha());
        entity.setCep(usuario.getCep());
        entity.setTipoUsuario(TipoUsuario.CIDADAO.name());
        entity.setBloqueado(usuario.isBloqueado());

        return entity;
    }

    // Envia dados do banco e retorna para o usuário
    private Usuario toDomain(UsuarioEntity entity){
        Usuario usuario = new Usuario(
                entity.getId(),
                entity.getNome(),
                entity.getEmail(),
                entity.getSenhaHash(),
                entity.getCep(),
                entity.isBloqueado()
        );
        usuario.setTipo(TipoUsuario.valueOf(entity.getTipoUsuario()));

        return usuario;
    }
}
