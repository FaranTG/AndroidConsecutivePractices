package ru.urfu.teaguide.di

import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module
import ru.urfu.teaguide.data.repository.MockDrinkRepositoryImpl
import ru.urfu.teaguide.domain.repository.DrinkRepository
import ru.urfu.teaguide.presentation.catalog.CatalogViewModel
import ru.urfu.teaguide.presentation.details.DrinkDetailsViewModel

val mainModule = module {
    single<DrinkRepository> { MockDrinkRepositoryImpl() }

    viewModel { CatalogViewModel(repository = get()) }
    viewModel { (drinkId: Int) ->
        DrinkDetailsViewModel(
            drinkId = drinkId,
            repository = get()
        )
    }
}