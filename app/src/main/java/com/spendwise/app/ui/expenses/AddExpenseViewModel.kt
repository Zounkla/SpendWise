package com.spendwise.app.ui.expenses

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.spendwise.app.data.repository.ExpenseRepository
import com.spendwise.app.domain.model.Category
import com.spendwise.app.domain.model.Expense
import com.spendwise.app.domain.model.ExpenseOrigin
import com.spendwise.app.domain.model.PaymentMethod
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.math.BigDecimal
import java.time.OffsetDateTime
import javax.inject.Inject

data class AddExpenseUiState(
    val categories: List<Category> = emptyList(),
    val amount: String = "",
    val description: String = "",
    val categoryId: String = "",
    val paymentMethod: PaymentMethod = PaymentMethod.CARD,
    val notes: String = "",
    val error: String? = null,
    val saved: Boolean = false
)

@HiltViewModel
class AddExpenseViewModel @Inject constructor(
    private val repository: ExpenseRepository
) : ViewModel() {

    private val _ui = MutableStateFlow(AddExpenseUiState())
    val ui: StateFlow<AddExpenseUiState> = _ui.asStateFlow()

    init {
        viewModelScope.launch {
            repository.observeCategories().collect { categories ->
                _ui.value = _ui.value.copy(
                    categories = categories,
                    categoryId = _ui.value.categoryId.ifEmpty { categories.firstOrNull()?.id?.toString().orEmpty() }
                )
            }
        }
    }

    fun onAmount(v: String) { _ui.value = _ui.value.copy(amount = v, error = null) }
    fun onDescription(v: String) { _ui.value = _ui.value.copy(description = v, error = null) }
    fun onCategory(v: String) { _ui.value = _ui.value.copy(categoryId = v, error = null) }
    fun onPayment(v: PaymentMethod) { _ui.value = _ui.value.copy(paymentMethod = v) }
    fun onNotes(v: String) { _ui.value = _ui.value.copy(notes = v) }

    fun save() {
        val s = _ui.value
        val amount = s.amount.replace(',', '.').toBigDecimalOrNull()
        when {
            amount == null || amount <= BigDecimal.ZERO ->
                _ui.value = s.copy(error = "Montant invalide (doit être > 0)")
            s.description.isBlank() ->
                _ui.value = s.copy(error = "Description obligatoire")
            s.categoryId.isBlank() ->
                _ui.value = s.copy(error = "Catégorie obligatoire")
            else -> viewModelScope.launch {
                repository.addExpense(
                    Expense(
                        amount = amount,
                        description = s.description.trim(),
                        categoryId = java.util.UUID.fromString(s.categoryId),
                        date = OffsetDateTime.now(),
                        paymentMethod = s.paymentMethod,
                        notes = s.notes.ifBlank { null },
                        origin = ExpenseOrigin.MANUAL
                    )
                )
                _ui.value = _ui.value.copy(saved = true)
            }
        }
    }
}