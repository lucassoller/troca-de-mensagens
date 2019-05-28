package br.com.cwi.crescer.tcc.repository;

import br.com.cwi.crescer.tcc.dominio.Mensagem;

import org.springframework.data.jpa.repository.JpaRepository;

public interface IMensagemRepository extends JpaRepository<Mensagem, Integer> {
    
}
