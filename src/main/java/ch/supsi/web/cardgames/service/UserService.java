package ch.supsi.web.cardgames.service;

import ch.supsi.web.cardgames.exception.BadRequestException;
import ch.supsi.web.cardgames.model.Cart;
import ch.supsi.web.cardgames.model.User;
import ch.supsi.web.cardgames.model.UserRole;
import ch.supsi.web.cardgames.repository.CartRepository;
import ch.supsi.web.cardgames.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private PasswordEncoder BCPasswordEncoder;

    private final UserRepository userRepository;
    private final CartRepository cartRepository;

    public UserService(UserRepository userRepository, CartRepository cartRepository) {
        this.userRepository = userRepository;
        this.cartRepository = cartRepository;
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public User findUserByUsername(String username) {
        return userRepository.findByUsername(username);
    }

    public User createUser(User user) throws BadRequestException {

        checkUserValidity(user);

        // Set the role to USER by default
        if(user.getRole() == null)
            user.setRole(UserRole.USER);

        Cart cart = new Cart();
        cart.setOwner(user);
        cartRepository.save(cart);

        String encodedPw = BCPasswordEncoder.encode(user.getPassword());
        user.setPassword(encodedPw);
        return userRepository.save(user);
    }

    private void checkUserValidity(User user) throws BadRequestException {
        if (user == null) {
            throw new BadRequestException("User cannot be null");
        }

        if (user.getFirstName() == null || user.getFirstName().isEmpty()) {
            throw new BadRequestException("First name cannot be empty");
        }

        if (user.getLastName() == null || user.getLastName().isEmpty()) {
            throw new BadRequestException("Last name cannot be empty");
        }

        if (user.getUsername() == null || user.getUsername().isEmpty()) {
            throw new BadRequestException("Username cannot be empty");
        }

        // should also check password rules
        if (user.getPassword() == null || user.getPassword().isEmpty()) {
            throw new BadRequestException("Password cannot be empty");
        }

        // check if the username already exists
        if (this.findUserByUsername(user.getUsername()) != null) {
            throw new BadRequestException("Username already exists");
        }
    }

}
