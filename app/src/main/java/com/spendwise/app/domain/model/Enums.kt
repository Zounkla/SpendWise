package com.spendwise.app.domain.model

/** Origin of an expense entry (cf. SPECIFICATIONS §4.2). */
enum class ExpenseOrigin { MANUAL, AGENT, EXTERNAL }

/** Payment method used for an expense. */
enum class PaymentMethod { CASH, CARD, BANK_TRANSFER, OTHER }