package com.projeto.infra;


import com.projeto.domains.enums.StatusProduto;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter(autoApply = false)
public class StatusProdutoConverter implements AttributeConverter<StatusProduto, Integer> {

    @Override
    public Integer convertToDatabaseColumn(StatusProduto statusProduto) {
        return statusProduto == null ? null : statusProduto.getId();
    }

    @Override
    public StatusProduto convertToEntityAttribute(Integer dbValue) {
        return StatusProduto.toEnum(dbValue);
    }
}