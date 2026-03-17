package com.projeto.infra;

import com.projeto.domains.enums.TipoCliente;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter(autoApply = false)
public class TipoClienteConverter implements AttributeConverter<TipoCliente, Integer> {

    @Override
    public Integer convertToDatabaseColumn(TipoCliente tipoCliente) {
        return tipoCliente == null ? null : tipoCliente.getId();
    }

    @Override
    public TipoCliente convertToEntityAttribute(Integer dbValue) {
        return TipoCliente.toEnum(dbValue);
    }
}