package com.example.bank;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

import java.util.List;
import java.util.Map;

@RestController
public class HapController {
    private final HapService hapService;
    private final HapWebClientService hapWebClientService;

    public HapController(HapService hapService, HapWebClientService hapWebClientService){
        this.hapService = hapService;
        this.hapWebClientService = hapWebClientService;
    }

    @GetMapping("hap/webClient/getBy/{id}")
    public ResponseEntity<Person> getByIdWebClient(@PathVariable String id){
        Person person = hapWebClientService.getByIdWebClient(id);

        return ResponseEntity.ok(person);
    }

    @GetMapping("/hap/getBy/{id}")
    public ResponseEntity<Person> getById(@PathVariable String id){
        Person person = hapService.getById(id);
        return ResponseEntity.ok(person);
    }

    @GetMapping("/hap/all")
    public ResponseEntity<List<Person>> getAllClients() {
        List<Person> all = hapService.getAll();
        return ResponseEntity.ok(all);
    }

    @GetMapping("/webClient/getAll")
    public ResponseEntity<List<Person>> getAllWebClient(){
        List<Person> all = hapWebClientService.getAllWebClient();
        return ResponseEntity.ok(all);
    }

    @GetMapping("/flux/all")
    public ResponseEntity<Flux<Person>> getFluxAll(){
        Flux<Person> all = hapWebClientService.getFluxAll();
        return ResponseEntity.ok(all);
    }

    @GetMapping("/hap/getNames")
    public ResponseEntity<Map<String, String>> getNames(){
        Map<String, String> names = hapService.getNames();
        return ResponseEntity.ok(names);
    }

    @GetMapping("/hap/namesInUpper")
    public ResponseEntity<List<String>> getNamesUpper(){
        List<String> namesUpper = hapService.getNamesUpper();
        return ResponseEntity.ok(namesUpper);
    }
}
