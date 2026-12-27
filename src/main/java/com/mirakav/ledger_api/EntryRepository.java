package com.mirakav.ledger_api;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface EntryRepository extends JpaRepository<Entry, Long> {    List<Entry> findByAccountIdOrderByIdAsc(Long accountId);

    @Query("SELECT COALESCE(SUM(e.amountCents), 0) FROM Entry e " +
           "WHERE e.accountId = :accountId AND e.direction = :direction")
    Long sumByAccountAndDirection(@Param("accountId") Long accountId,
                                  @Param("direction") String direction);
}
