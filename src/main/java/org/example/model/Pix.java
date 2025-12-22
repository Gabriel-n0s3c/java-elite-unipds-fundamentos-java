package org.example.model;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.Objects;

public class Pix implements Serializable {

    private static final long serialVersionUID = 2L;


    private Long id;
    private String chaveDestino;
    private BigDecimal valor;
    private Instant dataHora;
    private String mensagem;


    public Pix(Long id, String chaveDestino, BigDecimal valor, Instant dataHora, String mensagem) {
        this.id = id;
        this.chaveDestino = chaveDestino;
        this.valor = valor;
        this.dataHora = dataHora;
        this.mensagem = mensagem;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getChaveDestino() {
        return chaveDestino;
    }

    public void setChaveDestino(String chaveDestino) {
        this.chaveDestino = chaveDestino;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public void setValor(BigDecimal valor) {
        this.valor = valor;
    }

    @Override
    public String toString() {
        return "Pix{" +
                "id=" + id +
                ", chaveDestino='" + chaveDestino + '\'' +
                ", valor=" + valor +
                ", dataHora=" + dataHora +
                ", mensagem='" + mensagem + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Pix pix = (Pix) o;
        return Objects.equals(id, pix.id) && Objects.equals(chaveDestino, pix.chaveDestino) && Objects.equals(valor, pix.valor) && Objects.equals(dataHora, pix.dataHora) && Objects.equals(mensagem, pix.mensagem);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, chaveDestino, valor, dataHora, mensagem);
    }
}
