package com.udh.zaikoling.view;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.udh.zaikoling.R;
import com.udh.zaikoling.model.Tarjeta;
import java.util.List;
public class TarjetaAdapter extends RecyclerView.Adapter<TarjetaAdapter.TarjetaViewHolder> {
    private List<Tarjeta> listaTarjetas;
    public TarjetaAdapter(List<Tarjeta> listaTarjetas) {
        this.listaTarjetas = listaTarjetas;}
    @NonNull
    @Override
    public TarjetaViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View vista = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_tarjeta, parent, false);
        return new TarjetaViewHolder(vista);}
    @Override
    public void onBindViewHolder(@NonNull TarjetaViewHolder holder, int position) {
        Tarjeta tarjeta = listaTarjetas.get(position);
        holder.tvPalabra.setText(tarjeta.getPalabra());
        holder.tvTraduccion.setText(tarjeta.getTraduccion());}
    @Override
    public int getItemCount() {
        return listaTarjetas.size();}
    public static class TarjetaViewHolder extends RecyclerView.ViewHolder {
        TextView tvPalabra;
        TextView tvTraduccion;
        public TarjetaViewHolder(@NonNull View itemView) {
            super(itemView);
            tvPalabra = itemView.findViewById(R.id.tvPalabra);
            tvTraduccion = itemView.findViewById(R.id.tvTraduccion);}}}
