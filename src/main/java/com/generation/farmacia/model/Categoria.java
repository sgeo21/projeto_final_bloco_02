package com.generation.farmacia.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;


@Entity
@Table(name = "tb_categorias")
public class Categoria {
	
	// Autoincremento para id
			@Id 
			@GeneratedValue(strategy = GenerationType.IDENTITY)
			private Long id;
			
			//definição do atributo categoria sem restrição de tamanho
			@NotBlank(message = "O atributo categoria é obrigatório!")
			private String categoria;
			
			// Definições do atributo categoria com restrição de tamanho
			@Column(length = 250)
			@NotBlank(message = "Incluir uma descrição é obrigatória!")
			@Size(min = 5, max =250, message = "A descrição deve conter no mínimo 5 e no máximo 250 caracteres") 
			private String descricao;
			
			//definição da comunicação das duas classes models
			@OneToMany(fetch = FetchType.LAZY, mappedBy = "categoria", cascade = CascadeType.REMOVE)  
			@JsonIgnoreProperties(value = "categoria", allowSetters = true) 
		     private List<Produto> produto; 
			

			//definição métodos getters and setters
			public Long getId() {
				return id;
			}

			public void setId(Long id) {
				this.id = id;
			}

			public String getCategoria() {
				return categoria;
			}

			public void setCategoria(String categoria) {
				this.categoria = categoria;
			}

			public String getDescricao() {
				return descricao;
			}

			public void setDescricao(String descricao) {
				this.descricao = descricao;
			}

			public List<Produto> getProduto() {
				return produto;
			}

			public void setProduto(List<Produto> produto) {
				this.produto = produto;
			}
				

}
