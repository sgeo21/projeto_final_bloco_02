package com.generation.farmacia.model;

import java.math.BigDecimal;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "tb_produtos")
public class Produto {

	// criação dos atributos da classe produto
	// primeiro atributo id, com autoincremento
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	// segundo atributo nome, do tipo String, com anotação de validação NotBlank
	@NotBlank(message = "O atributo nome é obrigatório!")
	private String nome;

	// terceiro atributo composicao, do tipo String, com anotação de validação
	// NotBlank e Size
	@Column(length = 1000)
	@NotBlank(message = "O atributo composição é obrigatório!")
	@Size(min = 5, max = 1000, message = "A composição deve incluido quais os ingredientes do produto e deve conter no mínimo 5 e no máximo 1000 caracteres")
	private String composicao;

	// quarto atributo preco, do tipo BigDecimal
	@NotNull(message = "Preço é obrigatório")
	@Positive(message = "Preço deve ser positivo")
	private BigDecimal preco;

	// quinto atributo foto, do tipo string para inclusão de link
	@NotBlank(message = "O atributo foto é obrigatório!")
	private String foto;

	// sexto atributo categoriaId, do tipo Long 
	// definir a comunicação das tabelas
	@ManyToOne // define a comunicação, muitos produtos para uma categoria
	@JsonIgnoreProperties("produto")
	private Categoria categoria;
	
	
	//criação dos métodos getters e setters

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getComposicao() {
		return composicao;
	}

	public void setComposicao(String composicao) {
		this.composicao = composicao;
	}

	public BigDecimal getPreco() {
		return preco;
	}

	public void setPreco(BigDecimal preco) {
		this.preco = preco;
	}

	public String getFoto() {
		return foto;
	}

	public void setFoto(String foto) {
		this.foto = foto;
	}

	public Categoria getCategoria() {
		return categoria;
	}

	public void setCategoria(Categoria categoria) {
		this.categoria = categoria;
	}
	
	
}
