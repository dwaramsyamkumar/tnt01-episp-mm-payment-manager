package com.lbg.episp.payment.manager.utils;

import com.lbg.episp.payment.manager.model.PaymentStatusResponse;
import com.lbg.episp.payment.manager.model.PaymentStatusResponsePersistent;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface PojoMapper {

    PojoMapper INSTANCE = Mappers.getMapper(PojoMapper.class);

    PaymentStatusResponsePersistent mapToPaymentStatusResponsePersistent(PaymentStatusResponse paymentStatusResponse);
}
