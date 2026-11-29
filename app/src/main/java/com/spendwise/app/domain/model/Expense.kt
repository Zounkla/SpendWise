package com.spendwise.app.domain.model

import java.math.BigDecimal
import java.time.OffsetDateTime
import java.util.UUID

/** A personal expense (cf. SPECIFICATIONS §4.2). */
data class Expense(
    val id: UUID = UUID.randomUUID(),
    val amount: BigDecimal,
    val description: String,
    val categoryId: UUID,
    val date: OffsetDateTime,
    val paymentMethod: PaymentMethod? = null,
    val notes: String? = null,
    val origin: ExpenseOrigin = ExpenseOrigin.MANUAL,
    val createdAt: OffsetDateTime = OffsetDateTime.now(),
    val updatedAt: OffsetDateTime = OffsetDateTime.now()
)