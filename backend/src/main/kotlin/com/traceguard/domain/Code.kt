package com.traceguard.domain

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.Id
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.Table
import java.time.Instant
import java.util.UUID

/** A serial printed on one product unit, signed so forged serials can be detected. */
@Entity
@Table(name = "code")
class Code(
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "batch_id", nullable = false)
    val batch: Batch,

    @Column(nullable = false, unique = true, length = 64)
    val serial: String,

    @Column(nullable = false, length = 128)
    val signature: String,

    @Id
    val id: UUID = UUID.randomUUID(),

    @Column(name = "created_at", nullable = false, updatable = false)
    val createdAt: Instant = Instant.now(),
)
