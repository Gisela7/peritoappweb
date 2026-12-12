package br.com.peritoapp.repository;

import br.com.peritoapp.model.Alvara;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AlvaraRepository extends JpaRepository<Alvara, Integer> {

}
