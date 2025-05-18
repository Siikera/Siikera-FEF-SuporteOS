package com.curso.repositories;


import com.curso.domains.Person;
import com.curso.domains.ServiceOrder;
import jakarta.persistence.Entity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

@Entity
public interface ServiceOrderRepository extends JpaRepository<ServiceOrder, UUID> {



}
