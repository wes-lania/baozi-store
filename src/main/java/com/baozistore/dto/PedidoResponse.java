package com.baozistore.dto;

import java.math.BigDecimal;

public record PedidoResponse(
    Long id,
    Long clienteId,
    String clienteNome,
    Long produtoId,
    String produtoNome,
    BigDecimal precoUnitario,
    Integer quantidade,
    BigDecimal valorTotal
) {}
