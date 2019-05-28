package br.edu.ifsul.sapucaia.lp.repository;

import br.edu.ifsul.sapucaia.lp.dominio.Mensagem;

import org.springframework.data.jpa.repository.JpaRepository;

public interface IMensagemRepository extends JpaRepository<Mensagem, Integer> {
    
}
