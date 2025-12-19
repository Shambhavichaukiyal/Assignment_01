package com.expensesplit.expensesplit.Service;

import org.springframework.stereotype.Component;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Component("equal")
public class EqualSplitStrategy implements SplitStrategy {
    @Override
    public Map<Long, BigDecimal> computeShares(List<Long> userIds, BigDecimal amount) {
        BigDecimal share = amount.divide(
                BigDecimal.valueOf(userIds.size()),
                2,
                RoundingMode.HALF_UP);
        return userIds.stream()
                .collect(Collectors.toMap(id -> id, id -> share));
    }
}
