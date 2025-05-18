package com.curso.domains;

import com.curso.domains.dtos.GrupoProdutoDTO;
import com.curso.domains.enums.Status;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;




@Entity //define nossa classe como uma entidade de nosso sistema
@Table(name="grupoproduto")//define o nome da tabela a ser gerada no banco de dados
public class GrupoProduto {


    @Id //define o atributo identificador da classe.
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_grupoproduto")//define a estratégia de geração da chave da classe GrupoProduto será realizada por uma sequence no banco de dados.
    private Integer id;

    @NotNull //define que o nosso atributo descrição não pode ser nulo
    @NotBlank //define que o nosso atributo descrição não pode ter somente espaços em  branco.
    private String descricao;

    @Enumerated(EnumType.ORDINAL) //define que o atributo status será persistido no banco de dados com seu Ordinal, ou seja, se temos valores 0 – Inativo e 1 – Ativo, será gravado 0 ou 1.
    @JoinColumn(name="status") //define o nome do campo no banco de dados que ir receber o valor ordinal do Enum.
    private  Status status;

    @JsonIgnore
    @OneToMany(mappedBy = "grupoProduto")
    private List<Produto> produtos = new ArrayList<>();

    public List<Produto> getProdutos() {
        return produtos;
    }

    public void setProdutos(List<Produto> produtos) {
        this.produtos = produtos;
    }

    public GrupoProduto() {
            this.status = Status.ATIVO;
    }

    public GrupoProduto(Integer id, String descricao, Status status) {
        this.id = id;
        this.descricao = descricao;
        this.status = status;
    }

    public GrupoProduto(GrupoProdutoDTO dto){
        this.id = dto.getId();
        this.descricao = dto.getDescricao();
        this.status = Status.toEnum(dto.getStatus());
    }


    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }


    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        GrupoProduto that = (GrupoProduto) o;
        return id == that.id && Objects.equals(descricao, that.descricao);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, descricao);
    }
}
