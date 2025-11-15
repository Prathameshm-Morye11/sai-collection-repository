package com.demo.application.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.demo.application.entity.Users;

@Repository
public interface UserRepository extends MongoRepository<Users, String> {

}
