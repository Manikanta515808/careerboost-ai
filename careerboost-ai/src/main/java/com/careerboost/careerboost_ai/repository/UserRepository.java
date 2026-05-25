package com.careerboost.careerboost_ai.repository;

import com.careerboost.careerboost_ai.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User,Long> {
}
