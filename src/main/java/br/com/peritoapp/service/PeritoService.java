package br.com.peritoapp.service;

import br.com.peritoapp.model.Perito;
import br.com.peritoapp.repository.PeritoRepository;
import org.springframework.stereotype.Service;

@Service
public class PeritoService {

    private final PeritoRepository peritoRepository;

    public PeritoService(PeritoRepository peritoRepository) {
        this.peritoRepository = peritoRepository;
    }

    public Perito salvar(Perito perito) {

        if (perito == null) {
            throw new IllegalArgumentException("Os dados do perito não foram informados.");
        }

        if (perito.getNome() == null || perito.getNome().trim().isEmpty()) {
            throw new IllegalArgumentException("O nome do perito é obrigatório.");
        }

        if (perito.getCpf() == null || perito.getCpf().trim().isEmpty()) {
            throw new IllegalArgumentException("O CPF do perito é obrigatório.");
        }

        if (perito.getEmail() == null || perito.getEmail().trim().isEmpty()) {
            throw new IllegalArgumentException("O e-mail do perito é obrigatório.");
        }

        String cpf = perito.getCpf().replaceAll("[^0-9]", "");

        if (!cpf.matches("\\d{11}")) {
            throw new IllegalArgumentException("O CPF deve conter 11 números.");
        }

        if (peritoRepository.existsByCpf(cpf)) {
            throw new IllegalArgumentException("Este CPF já está cadastrado.");
        }

        if (peritoRepository.existsByEmail(perito.getEmail().trim())) {
            throw new IllegalArgumentException("Este e-mail já está cadastrado.");
        }

        perito.setNome(perito.getNome().trim());
        perito.setCpf(cpf);
        perito.setEmail(perito.getEmail().trim());

        return peritoRepository.save(perito);
    }

    public java.util.List<Perito> listarTodos() {

        return peritoRepository.findAll();

    }

    public void excluir(Long id) {

        Perito perito = peritoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(
                "Perito não encontrado."
        ));

        peritoRepository.delete(perito);
    }
}
