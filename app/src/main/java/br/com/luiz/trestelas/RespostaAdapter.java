package br.com.luiz.trestelas;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class RespostaAdapter extends RecyclerView.Adapter<RespostaAdapter.Holder> {

    private final List<Resposta> dados = new ArrayList<>();

    public void atualizar(List<Resposta> novos) {
        dados.clear();
        dados.addAll(novos);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public Holder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_resposta, parent, false);
        return new Holder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull Holder holder, int position) {
        Resposta r = dados.get(position);
        holder.nome.setText(r.getNome());
        holder.detalhes.setText(holder.itemView.getContext()
                .getString(R.string.saved_item_details, r.getCidade(), r.getCor()));
    }

    @Override
    public int getItemCount() {
        return dados.size();
    }

    static class Holder extends RecyclerView.ViewHolder {
        final TextView nome;
        final TextView detalhes;

        Holder(View itemView) {
            super(itemView);
            nome = itemView.findViewById(R.id.item_nome);
            detalhes = itemView.findViewById(R.id.item_detalhes);
        }
    }
}
