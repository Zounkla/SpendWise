package com.spendwise.app.data.repository

import com.spendwise.app.data.local.CategoryDao
import com.spendwise.app.data.local.ExpenseDao
import com.spendwise.app.data.mapper.toDomain
import com.spendwise.app.data.mapper.toEntity
import com.spendwise.app.domain.model.Category
import com.spendwise.app.domain.model.Expense
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.util.UUID
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ExpenseRepository @Inject constructor(
    private val expenseDao: ExpenseDao,
    private val categoryDao: CategoryDao
) {
    fun observeExpenses(): Flow<List<Expense>> =
        expenseDao.observeAll().map { list -> list.map { it.toDomain() } }

    fun observeCategories(): Flow<List<Category>> =
        categoryDao.observeAll().map { list -> list.map { it.toDomain() } }

    suspend fun getExpense(id: UUID): Expense? =
        expenseDao.getById(id.toString())?.toDomain()

    suspend fun addExpense(expense: Expense) = expenseDao.insert(expense.toEntity())

    suspend fun updateExpense(expense: Expense) =
        expenseDao.update(expense.copy(updatedAt = java.time.OffsetDateTime.now()).toEntity())

    suspend fun deleteExpense(id: UUID) = expenseDao.deleteById(id.toString())
}