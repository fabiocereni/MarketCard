package ch.supsi.web.cardgames.controller;

import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import java.io.IOException;
import java.net.URI;
import java.nio.charset.Charset;

@Controller
public class MainController {

    @GetMapping()
    public ResponseEntity<String> index() throws IOException {
        final Resource resource = new ClassPathResource("templates/index.html");
        
        final String contentAsString = resource.getContentAsString(Charset.defaultCharset());
        
        return ResponseEntity.ok().body(contentAsString);
    }
    
    @GetMapping("/card/new")
    public ResponseEntity<Resource> newCard() {
        final Resource resource = new ClassPathResource("templates/cardSaleForm.html");
        return ResponseEntity.ok().body(resource);
    }

}
