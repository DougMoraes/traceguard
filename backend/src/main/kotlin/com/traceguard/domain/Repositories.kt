package com.traceguard.domain

import org.springframework.data.jpa.repository.JpaRepository
import java.util.UUID

interface ProductRepository : JpaRepository<Product, UUID> {
    fun findBySku(sku: String): Product?
}

interface BatchRepository : JpaRepository<Batch, UUID> {
    fun findByBatchNumberContainingIgnoreCase(query: String): List<Batch>
}

interface CodeRepository : JpaRepository<Code, UUID> {
    fun findBySerial(serial: String): Code?
    fun findAllByBatchId(batchId: UUID): List<Code>
}

interface TraceEventRepository : JpaRepository<TraceEvent, UUID> {
    fun findAllByCodeIdOrderByOccurredAtAsc(codeId: UUID): List<TraceEvent>
}
