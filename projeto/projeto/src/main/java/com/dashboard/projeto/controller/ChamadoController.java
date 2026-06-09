package com.dashboard.projeto.controller;
import com.dashboard.projeto.model.Chamado;
import org.springframework.web.bind.annotation .*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/chamados")
public class ChamadoController {
    // Simulando o nosso Banco de Dados na Memória RAM
private List<Chamado> bancoDeDados = new ArrayList<>( );

// Quando o Front-end pedir dados (GET), o Java devolve a lista
@GetMapping
public List<Chamado> listarChamados( ) {
return bancoDeDados;
}

// Quando o Front-end enviar dados (POST), o Java cria um novo chamado
@PostMapping
public Chamado criarChamado(@RequestBody Chamado novoChamado) {
Chamado c = new Chamado(novoChamado.getTitulo(), novoChamado. getDescricao( ));
bancoDeDados.add(c);
return c;
}
}
