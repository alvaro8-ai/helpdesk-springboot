package com.dashboard.projeto.model;

import java.util.UUID;

public class Chamado {
    // 1. Atributos (As características)
private String id;
private String titulo;
private String descricao;
private String status;

// 2. Construtor (A regra de nascimento)
public Chamado(String titulo, String descricao) {
// A classe UUID gera um identificador único universal (ex: 550e8400-e29b-41d4-a716-446655440000)
this.id = UUID.randomUUID( ).toString( );
this.titulo = titulo;
this.descricao = descricao;
this.status = "Aberto"; // Todo chamado começa como "Aberto"

}

// 3. Getters (As portas de leitura para o Spring Boot)
public String getId( ) { return id; }
public String getTitulo() { return titulo; }
public String getDescricao() { return descricao; }
public String getStatus() { return status; }

}
