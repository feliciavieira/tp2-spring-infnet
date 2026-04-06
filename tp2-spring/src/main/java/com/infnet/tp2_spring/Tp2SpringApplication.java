package com.infnet.tp2_spring;

import com.infnet.tp2_spring.model.Aventureiro;
import com.infnet.tp2_spring.model.Organizacao;
import com.infnet.tp2_spring.repository.AventureiroRepository;
import com.infnet.tp2_spring.repository.OrganizacaoRepository;
import com.infnet.tp2_spring.repository.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.time.OffsetDateTime;

@SpringBootApplication
public class Tp2SpringApplication {

	public static void main(String[] args) {
		SpringApplication.run(Tp2SpringApplication.class, args);
	}

	@Bean
	CommandLineRunner testarBanco(OrganizacaoRepository repo) {
		return args -> {
			if (repo.findAll().stream().noneMatch(o -> o.getNome().equals("Guilda de Elite"))) {
				Organizacao novaGuilda = new Organizacao();
				novaGuilda.setNome("Guilda de Elite");
				novaGuilda.setAtivo(true);
				novaGuilda.setCreatedAt(OffsetDateTime.now());

				repo.save(novaGuilda);
				System.out.println("--- NOVA GUILDA SALVA COM SUCESSO! ---");
			} else {
				System.out.println("--- GUILDA JÁ EXISTE NO BANCO, PULANDO CADASTRO ---");
			}

			System.out.println("--- LISTANDO ORGANIZAÇÕES DO BANCO ---");
			repo.findAll().forEach(org -> {
				System.out.println("ID: " + org.getId() + " | Nome: " + org.getNome());
			});
		};
	}

	@Bean
	CommandLineRunner testarUsuarios(UsuarioRepository userRepo) {
		return args -> {
			System.out.println("--- LISTANDO USUÁRIOS ---");
			userRepo.findAll().forEach(u -> {
				System.out.println("Usuário: " + u.getNome());
			});
		};
	}

	// AGORA DENTRO DA CLASSE:
	@Bean
	CommandLineRunner testarRelatoriosAventura(AventureiroRepository aveRepo) {
		return args -> {
			System.out.println("\n--- INICIANDO TESTES DE AVENTURA ---");

			if (aveRepo.count() == 0) {
				Aventureiro teste = new Aventureiro();
				teste.setNome("Herói de Teste");
				teste.setClasse("Guerreiro");
				aveRepo.save(teste);
			}

			System.out.println("\n--- LOG PARA O PDF: RELATÓRIO AGREGADO (COUNT) ---");
			aveRepo.relatorioPorOrganizacao().forEach(obj ->
					System.out.println("Organizacao: " + obj[0] + " | Total: " + obj[1]));

			System.out.println("\n--- LOG PARA O PDF: RANKING (JOINS) ---");
			aveRepo.rankingPorCompanheiros().forEach(obj ->
					System.out.println("Aventureiro: " + obj[0] + " | Qtd Companheiros: " + obj[1]));

			System.out.println("--- FIM DOS TESTES DE AVENTURA ---\n");
		};
	}
}