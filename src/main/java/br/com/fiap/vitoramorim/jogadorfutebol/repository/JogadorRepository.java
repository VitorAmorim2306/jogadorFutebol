package br.com.fiap.vitoramorim.jogadorfutebol.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.fiap.vitoramorim.jogadorfutebol.model.Jogador;

public interface JogadorRepository extends JpaRepository<Jogador, Long>{

}
