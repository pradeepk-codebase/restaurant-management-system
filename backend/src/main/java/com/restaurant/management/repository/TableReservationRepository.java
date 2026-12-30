package com.restaurant.management.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.restaurant.management.entity.TableReservation;

public interface TableReservationRepository extends JpaRepository<TableReservation,Long>{

}
