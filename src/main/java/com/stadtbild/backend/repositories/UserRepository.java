package com.stadtbild.backend.repositories;

import com.stadtbild.backend.entities.User;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends CrudRepository<User, Integer> {
    User findByMailAddressAndPassword(String mail, String password);
}
