package com.restaurant.session10bai2.service.impl;

import com.restaurant.session10bai2.dto.PaymentRequestDTO;
import com.restaurant.session10bai2.entity.UserAccount;
import com.restaurant.session10bai2.repository.OrderRepository;
import com.restaurant.session10bai2.repository.UserAccountRepository;
import com.restaurant.session10bai2.repository.UserRepository;
import com.restaurant.session10bai2.service.PaymentService;
import com.restaurant.session10bai2.entity.User;
import com.restaurant.session10bai2.entity.Order;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Slf4j
public class PaymentServiceImpl implements PaymentService {

    private final UserRepository userRepository;
    private final OrderRepository orderRepository;
    private final UserAccountRepository userAccountRepository;

    @Override
    @Transactional
    public String pay(PaymentRequestDTO request) {

        try {
            log.info("Bat dau thanh toan: orderId={}, userId={}, amount={}", request.getOrderId(), request.getUserId(), request.getAmount()
            );

            if (request.getAmount() == 9999) {
                throw new RuntimeException("Mat ket noi db");
            }

            User user = userRepository.findById(request.getUserId()).orElseThrow(() -> {log.warn("Ko tim thay user: userId={}", request.getUserId());
                        return new RuntimeException("User ko ton tai");
            });

            Order order = orderRepository.findById(request.getOrderId()).orElseThrow(() -> {
                        log.warn("ko tim thay order: orderId={}", request.getOrderId());
                        return new RuntimeException("Order ko ton tai");
                    });

            if (!order.getUser().getId().equals(user.getId())) {
                log.warn("User={} dang thanh toan order={} ko phai cua minh", user.getId(), order.getId());

                return "Order ko thuoc user";
            }

            if ("PAID".equals(order.getStatus())) {
                log.warn("Order={} da thanh toan tu truoc", order.getId());

                return "Order da thanh toan";
            }

            UserAccount account = userAccountRepository.findByUserId(user.getId()).orElseThrow(() -> {
                                log.warn("Ko tim thay tai khoan user={}", user.getId());

                                return new RuntimeException("ko tim thay tai khoan");
                            });

            if (account.getBalance() < request.getAmount()) {
                log.warn("Tai khoan user={} ko đủ tiền", user.getId());

                return "Ko đủ tiền";
            }

            account.setBalance(account.getBalance() - request.getAmount());

            order.setStatus("PAID");

            userAccountRepository.save(account);
            orderRepository.save(order);

            log.info("thanh toan thanh cong: orderId={}, userId={}", order.getId(), user.getId());

            return "thanh toan thanh cong";

        } catch (Exception e) {

            log.error("Loi he thong khi dang thanh toan", e);
            throw e;
        }
    }
}