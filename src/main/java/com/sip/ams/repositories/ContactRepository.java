package com.sip.ams.repositories;

import com.sip.ams.entities.Contact;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface ContactRepository extends CrudRepository<Contact,Integer> {
    boolean existsByEmail(String email);
}