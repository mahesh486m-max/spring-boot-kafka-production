package com.springbootkafka.controller;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;

public record CreateOrderRequest(@NotNull String  customerId,
		@NotNull @DecimalMin("0.01") BigDecimal amount) {

}
