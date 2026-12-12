package br.com.peritoapp.controller;

import br.com.peritoapp.model.Perito;
import br.com.peritoapp.service.PeritoService;
import java.util.Map;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/peritos")
@CrossOrigin(origins = "*")
public class PeritoController {

    private final PeritoService peritoService;

    public PeritoController(PeritoService peritoService) {
        this.peritoService = peritoService;
    }

    @PostMapping("/cadastro")
    public ResponseEntity<?> cadastrar(@RequestBody Perito perito) {

        try {
            Perito novoPerito = peritoService.salvar(perito);

            return ResponseEntity.ok(Map.of(
                    "id", novoPerito.getId(),
                    "nome", novoPerito.getNome(),
                    "cpf", novoPerito.getCpf(),
                    "email", novoPerito.getEmail(),
                    "banco", novoPerito.getBanco(),
                    "agencia", novoPerito.getAgencia(),
                    "conta", novoPerito.getConta()
            ));

        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/listar")
    public ResponseEntity<?> listar() {

        return ResponseEntity.ok(
                peritoService.listarTodos()
        );

    }

    @DeleteMapping("/excluir/{id}")
    public ResponseEntity<?> excluir(@PathVariable Long id) {

        try {
            peritoService.excluir(id);

            return ResponseEntity.ok("Perito excluído com sucesso.");

        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }

    }
}
