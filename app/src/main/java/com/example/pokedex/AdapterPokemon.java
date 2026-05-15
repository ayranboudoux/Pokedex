package com.example.pokedex;

import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;
import java.util.Map;
import java.util.Set;

public class AdapterPokemon extends RecyclerView.Adapter<AdapterPokemon.ViewHolder> {

    private List<PokemonInfo> lista;
    private Set<String> capturados;
    private Map<String, PokemonInfo> mapa;

    public AdapterPokemon(List<PokemonInfo> lista, Set<String> capturados, Map<String, PokemonInfo> mapa) {
        this.lista = lista;
        this.capturados = capturados;
        this.mapa = mapa;
    }

    @NonNull
    @Override
    public AdapterPokemon.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return null;
    }

    @Override
    public void onBindViewHolder(@NonNull AdapterPokemon.ViewHolder holder, int position) {

    }

    @Override
    public int getItemCount() {
        return 0;
    }
}
