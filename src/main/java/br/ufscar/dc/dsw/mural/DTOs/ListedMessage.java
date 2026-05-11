package br.ufscar.dc.dsw.mural.DTOs;

public record ListedMessage(
        String from,
        String to,
        String message,
        String timestamp
) {}