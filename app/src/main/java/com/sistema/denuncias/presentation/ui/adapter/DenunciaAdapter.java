package com.sistema.denuncias.presentation.ui.adapter;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.sistema.denuncias.R;
import com.sistema.denuncias.domain.entities.Denuncia;
import java.util.ArrayList;
import java.util.List;

public class DenunciaAdapter
        extends RecyclerView.Adapter<DenunciaAdapter.ViewHolder> {

    private List<Denuncia> denuncias = new ArrayList<>();

    // Interface de clique
    public interface OnDenunciaClickListener {
        void onClick(Long idDenuncia);
    }

    private final OnDenunciaClickListener listener;

    public DenunciaAdapter(OnDenunciaClickListener listener) {
        this.listener = listener;
    }

    // Recebe a lista atualizada de denúncias do viewModel
    public void setDenuncia(List<Denuncia> denuncia) {
        this.denuncias = denuncia != null ? denuncia : new ArrayList<>();
        notifyDataSetChanged();
    }


    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_denuncia, parent, false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(
            @NonNull ViewHolder holder, int position) {

        Denuncia denuncia = denuncias.get(position);

        holder.txtTipo.setText(denuncia.getTipoOcorrencia().name());
        holder.txtDescricao.setText(denuncia.getDescricao());
        holder.txtStatus.setText(denuncia.getStatus().name());

        int cor;

        switch (denuncia.getStatus()) {
            case CONCLUIDO:
                cor = Color.parseColor("#008000"); // Verde
                break;
            case PENDENTE:
                cor = Color.parseColor("#FFA500"); // Laranja
                break;
            default:
                cor = Color.parseColor("#FF0000"); // Vermelho
                break;

        }

        holder.txtStatus.setTextColor(cor);

        holder.itemView.setOnClickListener(v ->
                listener.onClick(denuncia.getId())
        );
    }

    // Diz quantos itens tem na lista
    @Override
    public int getItemCount() {
        return denuncias.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {

        TextView txtTipo, txtDescricao, txtStatus;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            txtTipo = itemView.findViewById(R.id.txtTipo);
            txtDescricao = itemView.findViewById(R.id.txtDescricao);
            txtStatus = itemView.findViewById(R.id.txtStatus);
        }
    }
}
