package com.spendwise.app.domain.model

import java.util.UUID

/** A spending category (cf. SPECIFICATIONS §4.2). */
data class Category(
    val id: UUID = UUID.randomUUID(),
    val name: String,
    val iconKey: String? = null
)