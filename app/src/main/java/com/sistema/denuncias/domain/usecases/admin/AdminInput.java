package com.sistema.denuncias.domain.usecases.admin;

import com.sistema.denuncias.domain.entities.Denuncia;
import com.sistema.denuncias.domain.enums.NivelPerigo;

import java.util.ArrayList;
import java.util.List;

public class AdminInput {
    public Long idUsuario;
    public Long idDenuncia;

    public String tituloAlerta;
    public String descricaoAlerta;
    public NivelPerigo nivelPerigo;
}
