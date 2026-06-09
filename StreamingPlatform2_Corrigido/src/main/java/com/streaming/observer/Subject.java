package com.streaming.observer;

import com.streaming.model.Conteudo;

public interface Subject {
    void registrarObserver(Observer observer);
    void removerObserver(Observer observer);
    void notificarObservers(Conteudo conteudo);
}