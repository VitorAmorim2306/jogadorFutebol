package br.com.fiap.vitoramorim.jogadorfutebol.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.fiap.vitoramorim.jogadorfutebol.model.Time;

public interface TimeRepository extends JpaRepository<Time, Long>{

}
