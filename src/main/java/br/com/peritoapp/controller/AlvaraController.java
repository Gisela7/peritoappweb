package br.com.peritoapp.controller;

import br.com.peritoapp.model.Alvara;
import br.com.peritoapp.service.AlvaraService;
import java.util.Map;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/alvaras")
@CrossOrigin(origins = "*")
public class AlvaraController {

    private final AlvaraService alvaraService;

    public AlvaraController(AlvaraService alvaraService) {
        this.alvaraService = alvaraService;
    }

    @PostMapping("/cadastro")
    public ResponseEntity<?> cadastrar(@RequestBody Alvara alvara) {

        try {
            Alvara novoAlvara = alvaraService.salvar(alvara);

            return ResponseEntity.ok(Map.of(
                    "id", novoAlvara.getId(),
                    "nome", novoAlvara.getNome(),
                    "tipo", novoAlvara.getTipo(),
                    "processo", novoAlvara.getProcesso(),
                    "valor", novoAlvara.getValor(),
                    "dataAlvara", novoAlvara.getDataAlvara(),
                    "pago", novoAlvara.isPago()
            ));

        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/listar")
    public ResponseEntity<?> listar() {
        return ResponseEntity.ok(alvaraService.listarTodos());
    }

    @DeleteMapping("/excluir/{id}")
    public ResponseEntity<?> excluir(@PathVariable Integer id) {

        try {
            alvaraService.excluir(id);

            return ResponseEntity.ok("Alvará excluído com sucesso.");

        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
