package com.sistema.denuncias.presentation.ui.adapter;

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

public class DenunciaAdapter extends RecyclerView.Adapter<DenunciaAdapter.ViewHolder> {

    private List<Denuncia> denuncias = new ArrayList<>();


    public void setDenuncia(List<Denuncia> denuncia) {
        this.denuncias = denuncia;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public DenunciaAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_denuncia, parent, false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull DenunciaAdapter.ViewHolder holder, int position) {
        Denuncia denuncia = denuncias.get(position);

        holder.txtTipo.setText(denuncia.getTipoOcorrencia().name());
    }

    @Override
    public int getItemCount() {
        return denuncias.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {

        TextView txtTipo;
        TextView txtDescricao;
        TextView txtStatus;

        public  ViewHolder(@NonNull View itemView){
            super(itemView);

            txtTipo = itemView.findViewById(R.id.txtTipo);
            txtDescricao = itemView.findViewById(R.id.txtDescricao);
            txtStatus = itemView.findViewById(R.id.txtStatus);
        }
    }
}
