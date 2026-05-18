package org.serratec.aula03.domain;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="produto")
public class Produto {
    
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column (name="descicao", nullable = false , length = 40)
	private String descricao;
	
	@Column(name="valor",nullable = false,precision = 10, scale = 2)
	private BigDecimal valor;
	
	@Column(name="data_cadastro")
	private String dataCadastro;
}
