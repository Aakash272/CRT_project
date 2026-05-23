package com.Rcoem_B4.Nagpur.Repository;

import com.Rcoem_B4.Nagpur.model.UserModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<UserModel, Long> {
UserModel getByName(String name);
UserModel getByEmail(String email);
}
