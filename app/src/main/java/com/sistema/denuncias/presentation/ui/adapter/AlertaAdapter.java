package com.sistema.denuncias.presentation.ui.adapter;

import static com.sistema.denuncias.domain.enums.NivelPerigo.ALTO;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.sistema.denuncias.R;
import com.sistema.denuncias.domain.entities.Alerta;

import java.util.ArrayList;
import java.util.List;

public class AlertaAdapter extends RecyclerView.Adapter<AlertaAdapter.ViewHolder> {

    private List<Alerta> alertas = new ArrayList<>();

    public interface onAlertaClickListener {
        void onClick(Long idAlerta);
    }

    private final onAlertaClickListener listener;

    public AlertaAdapter(onAlertaClickListener listener) {
        this.listener = listener;
    }

    public void setAlertas(List<Alerta> alertas) {
        this.alertas = alertas != null ? alertas : new ArrayList<>();
        notifyDataSetChanged();
    }

    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_alerta, parent, false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AlertaAdapter.ViewHolder holder, int position) {
        Alerta alerta = alertas.get(position);

        holder.txtTitulo.setText(alerta.getTitulo());
        holder.txtDescricao.setText(alerta.getDescricao());
        holder.txtData.setText(alerta.getDataHora());
        holder.txtNivel.setText(alerta.getNivelPerigo().name());

        // Definir a cor do texto com base no nível de perigo
        int cor;
        switch (alerta.getNivelPerigo()) {
            case ALTO:
                cor = Color.RED;
                break;
            case MODERADO:
                cor = Color.parseColor("#FFA500"); // Laranja
                break;
            default:
                cor = Color.GRAY;
                break;
        }
        holder.txtNivel.setTextColor(cor);

        holder.itemView.setOnClickListener(v -> listener.onClick(alerta.getId()));

    }

    @Override
    public int getItemCount() {
        return alertas.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView txtTitulo, txtDescricao, txtData, txtNivel;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            txtTitulo = itemView.findViewById(R.id.txtTitulo);
            txtDescricao = itemView.findViewById(R.id.txtDescricao);
            txtData = itemView.findViewById(R.id.txtData);
            txtNivel = itemView.findViewById(R.id.txtNivel);
        }
    }
}
