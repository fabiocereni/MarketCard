package ch.supsi.web.cardgames.service;

import ch.supsi.web.cardgames.exception.BadRequestException;
import ch.supsi.web.cardgames.model.*;
import ch.supsi.web.cardgames.repository.CardRepository;
import ch.supsi.web.cardgames.repository.UserRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class DBInitializerService {

    @Value("${upload.path}")
    private String uploadPath;

    private final CardRepository cardRepository;
    private final UserService userService;

    public DBInitializerService(CardRepository cardRepository, UserRepository userRepository, UserService userService) {
        this.cardRepository = cardRepository;
        this.userService = userService;
    }

    @PostConstruct
    public void init() {
        List<User> users = null;
        try {
            users = initUsers();
        } catch (BadRequestException e) {
            throw new RuntimeException(e);
        }
        initCards(users);
    }

    private List<User> initUsers() throws BadRequestException {
        long count = userService.getAllUsers().size();
        List<User> users = new ArrayList<>();
        if(count == 0) {
            users.add(userService.createUser(new User("admin", "admin", "admin", UserRole.ADMIN, "admin")));
            users.add(userService.createUser(new User("test1", "test1", "test1", UserRole.USER, "test1")));
            users.add(userService.createUser(new User("test2", "test2", "test2", UserRole.USER, "test2")));
        } else {
            users = userService.getAllUsers();
        }
        return users;
    }

    private void initCards(List<User> users) {
        long count = cardRepository.count();
        if(count == 0) {
            try {
                cardRepository.save(new Card("Red Eyes Black Dragon", "Red Eyes Black Dragon from Yu-Gi-Oh!.", LocalDate.now(), new ClassPathResource("static/image/not-found-retro.jpg").getInputStream().readAllBytes(), CardCondition.MINT, TypeOfCard.YU_GI_OH, users.get(0), BigDecimal.valueOf(10.0)));
                cardRepository.save(new Card("Blue-Eyes White Dragon", "Most iconic Yu-Gi-Oh! card", LocalDate.now(), new ClassPathResource("static/image/not-found-retro.jpg").getInputStream().readAllBytes(), CardCondition.MINT, TypeOfCard.YU_GI_OH, users.get(1), BigDecimal.valueOf(7.5)));
                cardRepository.save(new Card("Dark Magician", "Iconic spellcaster from Yu-Gi-Oh! with 2500 ATK and 2100 DEF. Shows the purple-robed magician wielding his staff, known for his powerful dark magic abilities.", LocalDate.now(), new ClassPathResource("static/image/not-found-retro.jpg").getInputStream().readAllBytes(), CardCondition.NEAR_MINT, TypeOfCard.YU_GI_OH, users.get(1), BigDecimal.valueOf(150.5)));
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }


}
