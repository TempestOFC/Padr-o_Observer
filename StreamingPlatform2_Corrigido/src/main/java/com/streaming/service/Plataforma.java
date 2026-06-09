package com.streaming.service;

import com.streaming.model.Conteudo;
import com.streaming.model.Usuario;
import com.streaming.observer.Observer;
import com.streaming.observer.Subject;
import java.util.ArrayList;
import java.util.List;

public class Plataforma implements Subject {
    private List<Observer> observers;
    private List<Conteudo> catalogo;

    public Plataforma() {
        this.observers = new ArrayList<>();
        this.catalogo = new ArrayList<>();
    }

    @Override
    public void registrarObserver(Observer observer) {
        observers.add(observer);
        System.out.println("Usuário registrado na plataforma.");
    }

    @Override
    public void removerObserver(Observer observer) {
        observers.remove(observer);
        System.out.println("Usuário removido da plataforma.");
    }

    @Override
    public void notificarObservers(Conteudo conteudo) {
        for (Observer obs : observers) {
            if (obs instanceof Usuario) {
                Usuario usuario = (Usuario) obs;
                if (usuario.getGenerosInscritos().contains(conteudo.getGenero())) {
                    usuario.update(conteudo);
                }
            }
        }
    }

    public void adicionarConteudo(Conteudo conteudo) {
        catalogo.add(conteudo);
        System.out.println("\n📽️ Plataforma: novo conteúdo adicionado - " + conteudo.getTitulo() 
                           + " (" + conteudo.getGenero() + ")");
        notificarObservers(conteudo);
    }

    public void listarCatalogo() {
        System.out.println("\n=== Catálogo da Plataforma ===");
        for (Conteudo c : catalogo) {
            System.out.println("- " + c.getTitulo() + " [" + c.getGenero() + "]");
        }
    }
}