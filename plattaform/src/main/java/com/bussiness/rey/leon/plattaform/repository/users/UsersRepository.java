package com.bussiness.rey.leon.plattaform.repository.users;
import com.bussiness.rey.leon.plattaform.model.users.User;
import com.bussiness.rey.leon.plattaform.repository.users.custom.UserRepositoryCustom;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface UsersRepository extends JpaRepository<User, Long>, JpaSpecificationExecutor, UserRepositoryCustom {

}
