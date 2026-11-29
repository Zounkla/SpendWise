package com.spendwise.app.di

import android.content.Context
import com.spendwise.app.data.local.CategoryDao
import com.spendwise.app.data.local.ExpenseDao
import com.spendwise.app.data.local.SpendWiseDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): SpendWiseDatabase =
        SpendWiseDatabase.get(context)

    @Provides
    fun provideExpenseDao(db: SpendWiseDatabase): ExpenseDao = db.expenseDao()

    @Provides
    fun provideCategoryDao(db: SpendWiseDatabase): CategoryDao = db.categoryDao()
}