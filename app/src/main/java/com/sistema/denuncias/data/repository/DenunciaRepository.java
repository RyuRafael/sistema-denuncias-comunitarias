package com.sistema.denuncias.data.repository;

import com.sistema.denuncias.domain.entities.Denuncia;

public interface DenunciaRepository {
    Denuncia salvar(Denuncia denuncia);
}
