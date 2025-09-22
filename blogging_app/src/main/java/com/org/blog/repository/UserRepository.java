package com.org.blog.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.org.blog.entity.User;

@Repository
public interface UserRepository extends JpaRepository<User,Integer>{

}
