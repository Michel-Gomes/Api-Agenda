package br.com.cotiinfomatica.api_agenda.repositories;

import br.com.cotiinfomatica.api_agenda.entities.Compromisso;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface CompromissoRepository extends JpaRepository<Compromisso, UUID> {
}
