package order_management_api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import order_management_api.model.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
}
