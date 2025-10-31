package com.example.task;

import lombok.RequiredArgsConstructor;
import lombok.extern.java.Log;
import org.springframework.cloud.context.refresh.ContextRefresher;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

/**
 * Timer task which runs frequently to fetch the current version of the HashiCorp Vault secrets
 *
 * @author julianwalter
 */
@Log
@Component
@RequiredArgsConstructor
public class CredentialRefreshingTask {

    private final ContextRefresher contextRefresher;

    @Scheduled(cron = "${secrets.refresh-cron}")
    void refresher() {
        contextRefresher.refresh();
        log.info("Refreshed vault secrets");
    }
}
