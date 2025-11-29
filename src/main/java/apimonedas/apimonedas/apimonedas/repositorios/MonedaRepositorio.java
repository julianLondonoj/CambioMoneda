package apimonedas.apimonedas.apimonedas.repositorios;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import apimonedas.apimonedas.apimonedas.entidades.Moneda;

@Repository
public interface MonedaRepositorio extends JpaRepository<Moneda, Integer> {
    
    Optional<Moneda> findBySigla(String sigla);
}
