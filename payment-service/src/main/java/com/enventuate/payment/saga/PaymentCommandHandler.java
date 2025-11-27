package com.enventuate.payment.saga;

import com.enventuate.common.saga.commands.ProcessPaymentCommand;
import com.enventuate.common.saga.commands.ProcessPaymentReply;
import com.enventuate.common.saga.commands.RefundPaymentCommand;
import com.enventuate.payment.domain.Payment;
import com.enventuate.payment.repository.PaymentRepository;
import io.eventuate.tram.commands.consumer.CommandHandlerReplyBuilder;
import io.eventuate.tram.commands.consumer.CommandHandlers;
import io.eventuate.tram.commands.consumer.CommandHandlersBuilder;
import io.eventuate.tram.commands.consumer.CommandMessage;
import io.eventuate.tram.messaging.common.Message;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class PaymentCommandHandler {
    private final PaymentRepository paymentRepository;

    public CommandHandlers commandHandlers() {
        return CommandHandlersBuilder
                .fromChannel("paymentService")
                .onMessage(ProcessPaymentCommand.class, this::handleProcessPayment)
                .onMessage(RefundPaymentCommand.class, this::handleRefundPayment)
                .build();
    }

    @Transactional
    public Message handleProcessPayment(CommandMessage<ProcessPaymentCommand> cm) {
        ProcessPaymentCommand cmd = cm.getCommand();
        Payment payment = new Payment();
        payment.setOrderId(cmd.getOrderId());
        payment.setAmount(cmd.getAmount());
        payment.setStatus("SUCCESS");
        paymentRepository.save(payment);
        return CommandHandlerReplyBuilder.withSuccess(new ProcessPaymentReply(true, "Payment processed"));
    }

    @Transactional
    public Message handleRefundPayment(CommandMessage<RefundPaymentCommand> cm) {
        RefundPaymentCommand cmd = cm.getCommand();
        Optional<Payment> paymentOpt = paymentRepository.findByOrderId(cmd.getOrderId());
        if (paymentOpt.isPresent()) {
            Payment payment = paymentOpt.get();
            payment.setStatus("REFUNDED");
            paymentRepository.save(payment);
        }
        return CommandHandlerReplyBuilder.withSuccess();
    }
} 