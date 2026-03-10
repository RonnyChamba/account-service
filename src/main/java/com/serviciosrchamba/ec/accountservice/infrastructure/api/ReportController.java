package com.serviciosrchamba.ec.accountservice.infrastructure.api;

import com.serviciosrchamba.ec.accountservice.application.usecase.report.GetAccountReportUseCase;
import com.serviciosrchamba.ec.accountservice.infrastructure.model.ReportResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.LocalDate;

@RestController
@RequiredArgsConstructor
public class ReportController implements ReportApi {

    private final GetAccountReportUseCase getAccountReportUseCase;

    @Override
    public Mono<ResponseEntity<Flux<ReportResponse>>> getAccountStatement(LocalDate startDate, LocalDate endDate, Long clientId, ServerWebExchange exchange) {
        return Mono.just(ResponseEntity.ok(getAccountReportUseCase.execute(startDate, endDate, clientId)));
    }
}
