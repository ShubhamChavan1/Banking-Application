package com.shubham.Banking.Application.DTO;

import lombok.Data;

@Data
public class CreateAccountRequestDTO {

    private String holderName;

    private String Phone;

    private String emailAddress;

}
