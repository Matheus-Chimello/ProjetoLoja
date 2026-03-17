package com.projeto.domains.enums;

public enum StatusPedido {


    FINALIZADO (0,"FINALIZADO"), ORCAMENTO (1, "ORCAMENTO"), CANCELADO (2, "CANCELADO");

    private Integer id;
    private String descricao;

    StatusPedido(Integer id, String descricao) {
        this.id = id;
        this.descricao = descricao;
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
    public static StatusPedido toEnum(Integer id){
        if(id == null) return null;
        for(StatusPedido statusPedido : StatusPedido.values()){
            if(id.equals(statusPedido.getId())){
                return statusPedido;
            }
        }
        throw new IllegalArgumentException("Status invalido!");
    }

}
