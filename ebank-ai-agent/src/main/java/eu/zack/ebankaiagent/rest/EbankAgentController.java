package eu.zack.ebankaiagent.rest;

import eu.zack.ebankaiagent.agents.EbankAIAgent;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.awt.*;

@RestController
public class EbankAgentController {
    private final EbankAIAgent ebankAIAgent;

    public EbankAgentController(EbankAIAgent ebankAIAgent){
        this.ebankAIAgent= ebankAIAgent;
    }


    @GetMapping(value = "/chat", produces = MediaType.TEXT_PLAIN_VALUE)
    public String chat(String query){
        return ebankAIAgent.chat(query);
    }
}
