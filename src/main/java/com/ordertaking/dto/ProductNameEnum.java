package com.ordertaking.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Product names")
public enum ProductNameEnum {

    Internet,
    TV,
    Telephony,
    Mobile;

}
