
package com.udh.zaikoling.view;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.udh.zaikoling.R;
import com.udh.zaikoling.model.Tarjeta;

import java.util.List;

public class TarjetaGestionAdapter extends RecyclerView.Adapter<TarjetaGestionAdapter.ViewHolder> {

    private List<Tarjeta> listaTarjetas;
    private OnTarjetaListener listener;

    public interface OnTarjetaListener {
        void onEditar(Tarjeta tarjeta);
        void onEliminar(Tarjeta tarjeta);
    }

    public TarjetaGestionAdapter(List<Tarjeta> listaTarjetas, OnTarjetaListener listener) {
        this.listaTarjetas = listaTarjetas;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View vista = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_tarjeta_gestion, parent, false);
        return new ViewHolder(vista);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Tarjeta tarjeta = listaTarjetas.get(position);

        holder.tvPalabra.setText(tarjeta.getPalabra());
        holder.tvTraduccion.setText(tarjeta.getTraduccion());
        holder.tvNivel.setText(tarjeta.getNivel());

        holder.btnEditar.setOnClickListener(v -> listener.onEditar(tarjeta));
        holder.btnEliminar.setOnClickListener(v -> listener.onEliminar(tarjeta));
    }

    @Override
    public int getItemCount() {
        return listaTarjetas.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        TextView tvPalabra, tvTraduccion, tvNivel;
        Button btnEditar, btnEliminar;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            tvPalabra = itemView.findViewById(R.id.tvPalabra);
            tvTraduccion = itemView.findViewById(R.id.tvTraduccion);
            tvNivel = itemView.findViewById(R.id.tvNivel);
            btnEditar = itemView.findViewById(R.id.btnEditar);
            btnEliminar = itemView.findViewById(R.id.btnEliminar);
        }
    }
}
