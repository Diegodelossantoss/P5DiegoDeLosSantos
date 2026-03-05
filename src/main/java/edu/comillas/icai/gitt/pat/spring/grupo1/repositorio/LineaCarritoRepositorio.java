package edu.comillas.icai.gitt.pat.spring.grupo1.repositorio;

import edu.comillas.icai.gitt.pat.spring.grupo1.modelo.LineaCarrito;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LineaCarritoRepositorio extends JpaRepository<LineaCarrito, Integer> {
}