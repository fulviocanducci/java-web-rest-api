package com.fulvio.web.api.dto.credit;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class CreditRequest {

    @NotBlank(message = "Nome é obrigatório")
    @Size(max = 50, message = "Nome deve ter no máximo 50 caracteres")
    private String name;

    public CreditRequest() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}