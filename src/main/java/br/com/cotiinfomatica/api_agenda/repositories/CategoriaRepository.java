package br.com.cotiinfomatica.api_agenda.repositories;

import br.com.cotiinfomatica.api_agenda.entities.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface CategoriaRepository extends JpaRepository<Categoria, UUID> {
}
