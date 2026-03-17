package com.projeto.domains.enums;

public enum TipoCliente {

    FISICO (0,"FISICO"), JURIDICO (1, "JURIDICO");

    private Integer id;
    private String descricao;

    TipoCliente(Integer id, String descricao) {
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
    public static TipoCliente toEnum(Integer id){
        if(id == null) return null;
        for(TipoCliente tipoCliente :TipoCliente.values()){
            if(id.equals(tipoCliente.getId())){
                return tipoCliente;
            }
        }
        throw new IllegalArgumentException("Status invalido!");
    }

}
