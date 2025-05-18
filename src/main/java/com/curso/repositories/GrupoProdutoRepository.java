package com.curso.repositories;

import com.curso.domains.GrupoProduto;
import com.curso.domains.Produto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface GrupoProdutoRepository extends  JpaRepository <GrupoProduto,Integer>{




}