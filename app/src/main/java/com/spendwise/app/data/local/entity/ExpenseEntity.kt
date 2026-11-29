package com.spendwise.app.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.UUID

@Entity(tableName = "expenses")
data class ExpenseEntity(
    @PrimaryKey val id: String = UUID.randomUUID().toString(),
    val amount: String,            // BigDecimal stored as String to preserve precision
    val description: String,
    val categoryId: String,
    val date: String,              // OffsetDateTime ISO-8601
    val paymentMethod: String?,
    val notes: String?,
    val origin: String,
    val createdAt: String,
    val updatedAt: String
)