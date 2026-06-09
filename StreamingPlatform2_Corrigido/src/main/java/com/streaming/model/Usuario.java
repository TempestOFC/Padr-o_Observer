package com.streaming.model;

import com.streaming.observer.Observer;
import java.util.ArrayList;
import java.util.List;

public class Usuario implements Observer {
    private String nome;
    private List<Genero> generosInscritos;

    public Usuario(String nome) {
        this.nome = nome;
        this.generosInscritos = new ArrayList<>();
    }

    public void inscreverGenero(Genero genero) {
        generosInscritos.add(genero);
        System.out.println(nome + " se inscreveu no gênero " + genero);
    }

    public void desinscreverGenero(Genero genero) {
        generosInscritos.remove(genero);
        System.out.println(nome + " desinscreveu-se do gênero " + genero);
    }

    public List<Genero> getGenerosInscritos() {
        return generosInscritos;
    }

    public String getNome() {
        return nome;
    }

    @Override
    public void update(Conteudo conteudo) {
        System.out.println("📢 NOTIFICAÇÃO para " + nome + ": Novo conteúdo '" 
                + conteudo.getTitulo() + "' (Gênero: " + conteudo.getGenero() + ") foi adicionado!");
    }
}