package com.traceguard.domain

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.Id
import jakarta.persistence.Table
import java.time.Instant
import java.util.UUID

@Entity
@Table(name = "product")
class Product(
    @Column(nullable = false, unique = true, length = 64)
    var sku: String,

    @Column(nullable = false, length = 200)
    var name: String,

    @Column(columnDefinition = "text")
    var description: String? = null,

    @Id
    val id: UUID = UUID.randomUUID(),

    @Column(name = "created_at", nullable = false, updatable = false)
    val createdAt: Instant = Instant.now(),
)
