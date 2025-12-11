package com.sachin.journalApp.repository;

import com.sachin.journalApp.Entity.JournalEntry;
import com.sachin.journalApp.Entity.User;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface UserRepository extends MongoRepository<User, ObjectId> {
    User findByUserName(String username);

    void deleteByUserName(String name);
}

