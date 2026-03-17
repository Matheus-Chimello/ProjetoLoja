package com.projeto.domains.enums;

public enum StatusProduto {

    INATIVO (0,"INATIVO"), ATIVO (1, "ATIVO");

    private Integer id;
    private String descricao;

    StatusProduto(Integer id, String descricao) {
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
    public static StatusProduto toEnum(Integer id){
        if(id == null) return null;
        for(StatusProduto statusProduto : StatusProduto.values()){
            if(id.equals(statusProduto.getId())){
                return statusProduto;
            }
        }
        throw new IllegalArgumentException("Status invalido!");
    }

}
