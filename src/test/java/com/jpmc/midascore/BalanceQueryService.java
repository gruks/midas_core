package com.jpmc.midascore;

import com.jpmc.midascore.component.DatabaseConduit;
import com.jpmc.midascore.entity.UserRecord;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class BalanceQueryService {
    private static final Logger logger = LoggerFactory.getLogger(BalanceQueryService.class);
    
    private final DatabaseConduit databaseConduit;

    public BalanceQueryService(DatabaseConduit databaseConduit) {
        this.databaseConduit = databaseConduit;
    }

    public float getWaldorfBalance() {
        UserRecord waldorf = databaseConduit.findByName("waldorf");
        if (waldorf != null) {
            float balance = waldorf.getBalance();
            logger.info("WALDORF BALANCE: {}", balance);
            logger.info("WALDORF BALANCE ROUNDED DOWN: {}", (int) Math.floor(balance));
            return balance;
        } else {
            logger.error("Waldorf user not found!");
            return 0;
        }
    }

    public float getWilburBalance() {
        UserRecord wilbur = databaseConduit.findByName("wilbur");
        if (wilbur != null) {
            float balance = wilbur.getBalance();
            logger.info("WILBUR BALANCE: {}", balance);
            logger.info("WILBUR BALANCE ROUNDED DOWN: {}", (int) Math.floor(balance));
            return balance;
        } else {
            logger.error("Wilbur user not found!");
            return 0;
        }
    }
}