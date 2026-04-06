package com.infnet.tp2_spring.service;

import com.infnet.tp2_spring.dto.UsuarioRequestDTO;
import com.infnet.tp2_spring.dto.UsuarioResponseDTO;
import com.infnet.tp2_spring.model.Usuario;
import com.infnet.tp2_spring.repository.OrganizacaoRepository;
import com.infnet.tp2_spring.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository repository;

    @Autowired
    private OrganizacaoRepository orgRepository;

    public UsuarioResponseDTO salvar(UsuarioRequestDTO dto) {
        try {
            Usuario novoUser = new Usuario();
            novoUser.setNome(dto.getNome());
            novoUser.setEmail(dto.getEmail());
            novoUser.setSenha(dto.getSenha());

            novoUser.setStatus("ATIVO");

            OffsetDateTime agora = OffsetDateTime.now();
            novoUser.setCreatedAt(agora);
            novoUser.setUpdatedAt(agora);

            orgRepository.findById(dto.getOrganizacaoId()).ifPresent(novoUser::setOrganizacao);

            Usuario salvo = repository.save(novoUser);
            return converterParaDTO(salvo);

        } catch (Exception e) {
            System.err.println(">>>> ERRO AO SALVAR: " + e.getMessage());
            throw e;
        }
    }

    public List<UsuarioResponseDTO> listarFormatado() {
        return repository.findAll().stream()
                .map(this::converterParaDTO)
                .collect(Collectors.toList());
    }

    public UsuarioResponseDTO buscarPorId(Long id) {
        return repository.findById(id)
                .map(this::converterParaDTO)
                .orElse(null);
    }

    public void excluir(Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
        } else {
            throw new RuntimeException("Usuário não encontrado.");
        }
    }

    private UsuarioResponseDTO converterParaDTO(Usuario user) {
        UsuarioResponseDTO dto = new UsuarioResponseDTO();
        dto.setId(user.getId());
        dto.setNome(user.getNome());
        dto.setEmail(user.getEmail());

        if (user.getOrganizacao() != null) {
            dto.setNomeOrganizacao(user.getOrganizacao().getNome());
        }
        return dto;
    }
}