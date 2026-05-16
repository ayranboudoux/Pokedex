package com.example.pokedex;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;

public class MainActivity extends AppCompatActivity {

    private Spinner spinner;
    private RecyclerView recycler;
    private List<PokemonInfo> lista;
    private Set<String> capturados;
    private Map<String, PokemonInfo> mapa;
    private AdapterPokemon adapter;
    Random random = new Random();
    String[] geracoes = {
            "Kanto", "Johto", "Hoenn"
    };


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        spinner = findViewById(R.id.spinnerGeracao);
        recycler = findViewById(R.id.recycler);
        capturados = new HashSet<>();
        mapa = new HashMap<>();
        lista = gerarCatalogo();
        adapter = new AdapterPokemon(lista, capturados, mapa);
        recycler.setLayoutManager(new GridLayoutManager(this, 3));
        recycler.setAdapter(adapter);
        spinner.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, geracoes));
    }
    private List<PokemonInfo> gerarCatalogo(){
        ArrayList<PokemonInfo> pokemons = new ArrayList<>();
        //KANTO
        pokemons.add(new PokemonInfo(1, "Bulbasaur", "Planta/Veneno", "Kanto"));
        pokemons.add(new PokemonInfo(2, "Ivysaur", "Planta/Veneno", "Kanto"));
        pokemons.add(new PokemonInfo(3, "Venusaur", "Planta/Veneno", "Kanto"));
        pokemons.add(new PokemonInfo(4, "Charmander", "Fogo", "Kanto"));
        pokemons.add(new PokemonInfo(5, "Charmelon", "Fogo", "Kanto"));
        pokemons.add(new PokemonInfo(6, "Charizard", "Fogo/Voador", "Kanto"));
        pokemons.add(new PokemonInfo(7, "Squirtle", "Água", "Kanto"));
        pokemons.add(new PokemonInfo(8, "Wartortle", "Água", "Kanto"));
        pokemons.add(new PokemonInfo(9, "Batloise", "Água", "Kanto"));

        //JONTO
        pokemons.add(new PokemonInfo(152, "Chikorita", "Planta", "Jonto"));
        pokemons.add(new PokemonInfo(153, "Bayleeg", "Planta", "Jonto"));
        pokemons.add(new PokemonInfo(154, "Meganium", "Planta", "Jonto"));
        pokemons.add(new PokemonInfo(155, "Cyndaquil", "Fogo", "Jonto"));
        pokemons.add(new PokemonInfo(156, "Quilava", "Fogo", "Jonto"));
        pokemons.add(new PokemonInfo(157, "Typhlosion", "Fogo", "Jonto"));
        pokemons.add(new PokemonInfo(158, "Totodile", "Água", "Jonto"));
        pokemons.add(new PokemonInfo(159, "Croconaw", "Água", "Jonto"));
        pokemons.add(new PokemonInfo(160, "Feraligator", "Água", "Jonto"));

        //HOENN
        pokemons.add(new PokemonInfo(252, "Treecko", "Planta", "Hoenn"));
        pokemons.add(new PokemonInfo(253, "Groovyle", "Planta", "Hoenn"));
        pokemons.add(new PokemonInfo(254, "Sceptile", "Planta", "Hoenn"));
        pokemons.add(new PokemonInfo(255, "Torchic", "Fogo", "Hoenn"));
        pokemons.add(new PokemonInfo(256, "Combusken", "Fogo/Lutador", "Hoenn"));
        pokemons.add(new PokemonInfo(257, "Blaziken", "Fogo/Lutador", "Hoenn"));
        pokemons.add(new PokemonInfo(258, "Mudkip", "Água", "Hoenn"));
        pokemons.add(new PokemonInfo(259, "Marshtomp", "Água/Terra", "Hoenn"));
        pokemons.add(new PokemonInfo(260, "Swampert", "Água/Terra", "Hoenn"));
        for(PokemonInfo p: pokemons){
            mapa.put(p.getNome(), p);
        }
        return pokemons;
    }

    public void explorar(View v){
        String geracao = spinner.getSelectedItem().toString();
        ArrayList<PokemonInfo> pool = new ArrayList<>();
        for (PokemonInfo p : lista) {
            if(p.getGeracao().equals(geracao)){
                pool.add(p);
            }
        }
        PokemonInfo sorteado = pool.get(random.nextInt(pool.size()));
        capturados.add(sorteado.getNome());
        sorteado.registrarEncontro();
        Toast.makeText(this, "Encontrou " + sorteado.getNome(), Toast.LENGTH_SHORT).show();
        adapter.notifyDataSetChanged();
    }

    public void resetar(View v){
        capturados.clear();
        for (PokemonInfo p : lista) {
            while(p.getEncontros() > 0){
                p.registrarEncontro();
                break;
            }
        }
        adapter.notifyDataSetChanged();
    }
}