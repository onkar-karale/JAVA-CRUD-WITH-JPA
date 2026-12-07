package com.onkar.demojava.repository;

import com.onkar.demojava.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}

/*
 1. It has no-body, and that's the point.
 2. The UserRepository interface extends JpaRepository, which provides CRUD operations for the User entity.
 3. It allows you to perform database operations such as saving, retrieving, updating, and deleting User records.
 4. That means extending JpaRepository<User, Long> gives you save, findAll, findById, deleteById, count and more.
 5. The Long type parameter indicates that the primary key of the User entity is of type Long.
 6. The two type parameters mean "this repository handles User rows, and their id is a Long". Spring writes the implementation at startup.
 7. In Mongoose terms, this is User.find() and User.create() without writing any of the model code.
 */