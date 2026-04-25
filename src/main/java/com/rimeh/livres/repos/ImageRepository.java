package com.rimeh.livres.repos;

import org.springframework.data.jpa.repository.JpaRepository;

import com.rimeh.livres.entities.Image;

public interface ImageRepository extends JpaRepository<Image , Long> {

}
