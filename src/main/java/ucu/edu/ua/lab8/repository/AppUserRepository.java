package ucu.edu.ua.lab8.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import ucu.edu.ua.lab8.model.AppUser;

@Repository
public interface AppUserRepository extends JpaRepository<AppUser, Integer> {

}
