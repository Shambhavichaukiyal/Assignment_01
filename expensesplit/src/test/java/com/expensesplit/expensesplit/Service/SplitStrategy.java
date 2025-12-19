package com.expensesplit.expensesplit.Service;



import com.expensesplit.Model.User;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

public interface SplitStrategy {
    Map<Long, BigDecimal> computeShares(List<Long> userIds, BigDecimal amount);
}
}
