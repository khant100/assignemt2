package com.event.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import lombok.Data;

import java.time.Instant;

@Entity
@Table(name = "events", uniqueConstraints = @UniqueConstraint(columnNames = "eventId"))
@Data
public class Event {
    @Id
    private String eventId;

    @NotBlank
    private String accountId;

    @Pattern(regexp = "CREDIT|DEBIT", message = "Type must be CREDIT or DEBIT")
    private String type;

    @Positive(message = "Amount must be greater than 0")
    private Double amount;

    @NotBlank
    private String currency;

    @NotNull
    private Instant eventTimestamp;

    @Lob
    private String metadata;
}
