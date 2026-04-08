package com.guildasystem.exception;

import java.util.List;

public record ErroResponse(String mensagem, List<String> detalhes) {}