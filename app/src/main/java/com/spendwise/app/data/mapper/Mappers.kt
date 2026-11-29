package com.spendwise.app.data.mapper

import com.spendwise.app.data.local.entity.CategoryEntity
import com.spendwise.app.data.local.entity.ExpenseEntity
import com.spendwise.app.domain.model.Category
import com.spendwise.app.domain.model.Expense
import com.spendwise.app.domain.model.ExpenseOrigin
import com.spendwise.app.domain.model.PaymentMethod
import java.math.BigDecimal
import java.time.OffsetDateTime
import java.util.UUID

fun ExpenseEntity.toDomain(): Expense = Expense(
    id = UUID.fromString(id),
    amount = BigDecimal(amount),
    description = description,
    categoryId = UUID.fromString(categoryId),
    date = OffsetDateTime.parse(date),
    paymentMethod = paymentMethod?.let { runCatching { PaymentMethod.valueOf(it) }.getOrNull() },
    notes = notes,
    origin = runCatching { ExpenseOrigin.valueOf(origin) }.getOrDefault(ExpenseOrigin.MANUAL),
    createdAt = OffsetDateTime.parse(createdAt),
    updatedAt = OffsetDateTime.parse(updatedAt)
)

fun Expense.toEntity(): ExpenseEntity = ExpenseEntity(
    id = id.toString(),
    amount = amount.toPlainString(),
    description = description,
    categoryId = categoryId.toString(),
    date = date.toString(),
    paymentMethod = paymentMethod?.name,
    notes = notes,
    origin = origin.name,
    createdAt = createdAt.toString(),
    updatedAt = updatedAt.toString()
)

fun CategoryEntity.toDomain(): Category = Category(
    id = UUID.fromString(id),
    name = name,
    iconKey = iconKey
)