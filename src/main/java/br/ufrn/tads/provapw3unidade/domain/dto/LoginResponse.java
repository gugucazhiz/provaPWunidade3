package br.ufrn.tads.provapw3unidade.domain.dto;

public record LoginResponse(
        String token,
        String username,
        String role
) {}
