package br.com.peritoapp.repository;

import br.com.peritoapp.model.Perito;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PeritoRepository extends JpaRepository<Perito, Long> {

    Optional<Perito> findByCpf(String cpf);

    boolean existsByCpf(String cpf);

    boolean existsByEmail(String email);
}
