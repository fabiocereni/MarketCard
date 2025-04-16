package ch.supsi.web.cardgames.service;

import ch.supsi.web.cardgames.model.Card;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.charset.Charset;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class MainService {

    public String printHTML(List<Card> cards) {
        Resource resource = new ClassPathResource("templates/index.html");
        String file = null;
        try {
            file = resource.getContentAsString(Charset.defaultCharset());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        System.out.println(cards);
        String cardList = cards.stream().map(
                card -> "<li>" + card.getName() +
                        ": " + card.getAuthor() +
                        " - " + card.getDate() +
                        " - " + card.getCondition() +
                        " - " + card.getDescription() +
                        "</li>"
            ).collect(Collectors.joining());
        file = file.replace("$$cards", cardList);
        return file;
    }

    public Resource getNewCard() {
        return new ClassPathResource("templates/cardSaleForm.html");
    }

}
