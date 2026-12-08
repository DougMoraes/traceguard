package com.traceguard.domain

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.EnumType
import jakarta.persistence.Enumerated
import jakarta.persistence.FetchType
import jakarta.persistence.Id
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.Table
import java.time.Instant
import java.util.UUID

@Entity
@Table(name = "trace_event")
class TraceEvent(
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "code_id", nullable = false)
    val code: Code,

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 16)
    val type: TraceEventType,

    @Column(length = 200)
    val location: String? = null,

    @Column(length = 100)
    val actor: String? = null,

    @Column(name = "occurred_at", nullable = false)
    val occurredAt: Instant = Instant.now(),

    @Id
    val id: UUID = UUID.randomUUID(),
)
