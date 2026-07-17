package com.uvini.lostfound.repository;

import com.uvini.lostfound.model.Item;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ItemRepository extends JpaRepository<Item, Long> {

}