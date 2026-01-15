package com.sistema.denuncias.domain.usecases.admin;

import com.sistema.denuncias.domain.enums.NivelPerigo;

public class AdminInput {
    public Long idUsuario;
    public Long idDenuncia;

    public String tituloAlerta;
    public String descricaoAlerta;
    public NivelPerigo nivelPerigo;

    public AdminInput(String tituloAlerta, String descricaoAlerta, NivelPerigo nivelPerigo) {
        this.tituloAlerta = tituloAlerta;
        this.descricaoAlerta = descricaoAlerta;
        this.nivelPerigo = nivelPerigo;
    }
}
