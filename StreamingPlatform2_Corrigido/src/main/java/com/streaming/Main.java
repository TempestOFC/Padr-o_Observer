package com.streaming;

import com.streaming.model.*;
import com.streaming.service.Plataforma;

public class Main {
    public static void main(String[] args) {
        Plataforma plataforma = new Plataforma();

        Usuario joao = new Usuario("João");
        Usuario maria = new Usuario("Maria");
        Usuario carlos = new Usuario("Carlos");
        Usuario ana = new Usuario("Ana");
        Usuario pedro = new Usuario("Pedro");

        joao.inscreverGenero(Genero.ACAO);
        maria.inscreverGenero(Genero.ANIME);
        carlos.inscreverGenero(Genero.TERROR);
        ana.inscreverGenero(Genero.COMEDIA);
        pedro.inscreverGenero(Genero.ACAO);

        plataforma.registrarObserver(joao);
        plataforma.registrarObserver(maria);
        plataforma.registrarObserver(carlos);
        plataforma.registrarObserver(ana);
        plataforma.registrarObserver(pedro);

        plataforma.adicionarConteudo(new Conteudo("John Wick", Genero.ACAO));
        plataforma.adicionarConteudo(new Conteudo("Naruto", Genero.ANIME));
    }
}
