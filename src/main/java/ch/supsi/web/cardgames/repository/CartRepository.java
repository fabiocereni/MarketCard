package ch.supsi.web.cardgames.repository;

import ch.supsi.web.cardgames.model.Cart;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CartRepository extends JpaRepository<Cart, Long> {

}
