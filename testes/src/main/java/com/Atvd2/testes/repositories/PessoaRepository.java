package com.Atvd2.testes.repositories;

import com.Atvd2.testes.models.PessoaModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PessoaRepository extends JpaRepository<PessoaModel, Long> {
}