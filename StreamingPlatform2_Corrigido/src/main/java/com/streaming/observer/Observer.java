package com.streaming.observer;

import com.streaming.model.Conteudo;

public interface Observer {
    void update(Conteudo conteudo);
}