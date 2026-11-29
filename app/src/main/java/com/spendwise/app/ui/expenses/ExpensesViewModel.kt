package com.spendwise.app.ui.expenses

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.spendwise.app.data.repository.ExpenseRepository
import com.spendwise.app.domain.model.Category
import com.spendwise.app.domain.model.Expense
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.util.UUID
import javax.inject.Inject

data class ExpenseWithCategory(
    val expense: Expense,
    val categoryName: String
)

data class ExpensesUiState(
    val items: List<ExpenseWithCategory> = emptyList(),
    val total: String = "0.00"
)

@HiltViewModel
class ExpensesViewModel @Inject constructor(
    private val repository: ExpenseRepository
) : ViewModel() {

    private val _categories = MutableStateFlow<List<Category>>(emptyList())

    val uiState: StateFlow<ExpensesUiState> =
        combine(repository.observeExpenses(), _categories) { expenses, categories ->
            val catName = categories.associate { it.id to it.name }
            val items = expenses.map { e ->
                ExpenseWithCategory(e, catName[e.categoryId] ?: "—")
            }
            val total = expenses.fold(java.math.BigDecimal.ZERO) { acc, e -> acc.add(e.amount) }
            ExpensesUiState(items = items, total = total.toPlainString())
        }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), ExpensesUiState())

    init {
        viewModelScope.launch {
            repository.observeCategories().collect { _categories.value = it }
        }
    }

    fun delete(id: UUID) = viewModelScope.launch { repository.deleteExpense(id) }
}