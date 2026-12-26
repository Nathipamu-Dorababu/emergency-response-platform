package com.emergency.platform.repository;

import com.emergency.platform.entity.ResourceInventoryTransaction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ResourceInventoryTransactionRepository
        extends JpaRepository<ResourceInventoryTransaction, Long> {

    List<ResourceInventoryTransaction> findByResourceId(Long resourceId);

}