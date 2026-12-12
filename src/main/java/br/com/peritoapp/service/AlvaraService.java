package br.com.peritoapp.service;

import br.com.peritoapp.model.Alvara;
import br.com.peritoapp.repository.AlvaraRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class AlvaraService {

    private final AlvaraRepository alvaraRepository;

    public AlvaraService(AlvaraRepository alvaraRepository) {
        this.alvaraRepository = alvaraRepository;
    }

    public Alvara salvar(Alvara alvara) {

        if (alvara == null) {
            throw new IllegalArgumentException(
                    "Os dados do alvará não foram informados.");
        }

        if (alvara.getNome() == null
                || alvara.getNome().trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "O nome do beneficiário é obrigatório.");
        }

        if (alvara.getTipo() == null
                || alvara.getTipo().trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "O tipo do alvará é obrigatório.");
        }

        if (alvara.getProcesso() == null
                || alvara.getProcesso().trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "O número do processo é obrigatório.");
        }

        if (alvara.getValor() == null || alvara.getValor() <= 0) {
            throw new IllegalArgumentException(
                    "Informe um valor válido para o alvará.");
        }

        if (alvara.getDataAlvara() == null) {
            throw new IllegalArgumentException(
                    "A data do alvará é obrigatória.");
        }

        alvara.setNome(alvara.getNome().trim());
        alvara.setTipo(alvara.getTipo().trim());
        alvara.setProcesso(alvara.getProcesso().trim());

        return alvaraRepository.save(alvara);
    }

    public List<Alvara> listarTodos() {
        return alvaraRepository.findAll();
    }

    public void excluir(Integer id) {

        Alvara alvara = alvaraRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(
                "Alvará não encontrado."
        ));

        alvaraRepository.delete(alvara);
    }
}
