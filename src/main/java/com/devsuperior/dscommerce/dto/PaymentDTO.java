package com.devsuperior.dscommerce.dto;

import com.devsuperior.dscommerce.entities.Payment;

public class PaymentDTO {
    private Long id;
    private String moment;

    public PaymentDTO(Long id, String moment) {
        this.id = id;
        this.moment = moment;
    }

    public PaymentDTO(Payment entity) {
        id = entity.getId();
        moment = entity.getMoment().toString();
    }

    public Long getId() {
        return id;
    }

    public String getMoment() {
        return moment;
    }

}
