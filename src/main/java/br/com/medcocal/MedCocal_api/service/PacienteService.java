
package br.com.medcocal.medcocal_api.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.com.medcocal.medcocal_api.dto.PacienteAtualizaDTO;
import br.com.medcocal.medcocal_api.dto.PacienteCadastroDTO;
import br.com.medcocal.medcocal_api.dto.PacienteRespostaDTO;
import br.com.medcocal.medcocal_api.model.Paciente;
import br.com.medcocal.medcocal_api.repository.PacienteRepository;

@Service
public class PacienteService {

    private final PacienteRepository pacienteRepository;

    public PacienteService(PacienteRepository pacienteRepository) {
        this.pacienteRepository = pacienteRepository;
    }

    // Cadastrar paciente
    @Transactional
    public PacienteRespostaDTO cadastrar(PacienteCadastroDTO dto) {

        Paciente paciente = new Paciente();

        paciente.setNome(dto.nome());
        paciente.setEmail(dto.email());
        paciente.setSenha(dto.senha());
        paciente.setTelefone(dto.telefone());
        paciente.setCpf(dto.cpf());
        paciente.setDataNascimento(dto.dataNascimento());

        Paciente salvo = pacienteRepository.save(paciente);

        return new PacienteRespostaDTO(salvo);
    }

    // Listar todos os pacientes
    @Transactional(readOnly = true)
    public List<PacienteRespostaDTO> listarTodos() {

        return pacienteRepository.findAll()
                .stream()
                .map(PacienteRespostaDTO::new)
                .toList();
    }

    // Buscar paciente por ID
    @Transactional(readOnly = true)
    public PacienteRespostaDTO buscarPorId(Long id) {

        Paciente paciente = pacienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(
                        "Paciente não encontrado com ID: " + id));

        return new PacienteRespostaDTO(paciente);
    }

    // Atualizar paciente
    @Transactional
    public PacienteRespostaDTO atualizar(Long id, PacienteAtualizaDTO dto) {

        Paciente paciente = pacienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(
                        "Paciente não encontrado com ID: " + id));

        if (dto.nome() != null) {
            paciente.setNome(dto.nome());
        }

        if (dto.cpf() != null) {
            paciente.setCpf(dto.cpf());
        }

        if (dto.telefone() != null) {
            paciente.setTelefone(dto.telefone());
        }

        Paciente atualizado = pacienteRepository.save(paciente);

        return new PacienteRespostaDTO(atualizado);
    }

    // Excluir paciente
    @Transactional
    public void remover(Long id) {

        Paciente paciente = pacienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(
                        "Paciente não encontrado com ID: " + id));

        pacienteRepository.delete(paciente);
    }
}
