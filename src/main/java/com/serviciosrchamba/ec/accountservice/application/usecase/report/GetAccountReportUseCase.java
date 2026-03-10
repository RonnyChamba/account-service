package com.serviciosrchamba.ec.accountservice.application.usecase.report;

import com.serviciosrchamba.ec.accountservice.domain.model.Account;
import com.serviciosrchamba.ec.accountservice.domain.model.Movement;
import com.serviciosrchamba.ec.accountservice.domain.repository.AccountRepository;
import com.serviciosrchamba.ec.accountservice.domain.repository.CustomerServicePort;
import com.serviciosrchamba.ec.accountservice.domain.repository.MovementRepository;
import com.serviciosrchamba.ec.accountservice.infrastructure.client.dto.ExternalCustomerResponse;
import com.serviciosrchamba.ec.accountservice.infrastructure.model.ReportResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

import java.time.LocalDate;
import java.time.LocalTime;

@Service
@RequiredArgsConstructor
public class GetAccountReportUseCase {

    private final AccountRepository accountRepository;
    private final MovementRepository movementRepository;
    private final CustomerServicePort customerServicePort;

    public Flux<ReportResponse> execute(LocalDate startDate, LocalDate endDate, Long clientId) {
        // 1. get customer details from customer service
        return customerServicePort.getCustomerById(clientId)
                .flatMapMany(customer ->
                        // 2. Fetch all accounts related to this client
                        accountRepository.findAllByCustomerId(clientId)
                                .flatMap(account ->
                                        // 3. For each account, fetch its movements in the date range
                                        movementRepository.findByAccountIdAndDateBetween(
                                                        account.getId(),
                                                        startDate.atStartOfDay(),
                                                        endDate.atTime(LocalTime.MAX)
                                                )
                                                // 4. Map the full customer object, account, and movement to the ReportResponse
                                                .map(movement -> buildReportLine(customer, account, movement))
                                )
                );
    }

    private ReportResponse buildReportLine(
            ExternalCustomerResponse customer,
            Account account,
            Movement movement) {

        ReportResponse report = new ReportResponse();
        report.setDate(movement.getCreatedAt().toLocalDate());
        report.setCustomerName(customer.name());
        report.setAccountNumber(account.getNumber());
        report.setAccountType(account.getType());
        report.setInitialBalance(movement.getInitialBalance().doubleValue());
        report.setStatus(account.getStatus());
        report.setMovementAmount(movement.getAmount().doubleValue());
        report.setAvailableBalance(movement.getBalance().doubleValue());
        return report;
    }
}
