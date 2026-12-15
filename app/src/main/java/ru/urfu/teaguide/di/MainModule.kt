package ru.urfu.teaguide.di

import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module
import ru.urfu.teaguide.data.repository.NetworkDrinkRepositoryImpl
import ru.urfu.teaguide.domain.repository.DrinkRepository
import ru.urfu.teaguide.domain.usecase.GetDrinkByIdUseCase
import ru.urfu.teaguide.domain.usecase.GetDrinksUseCase
import ru.urfu.teaguide.domain.usecase.ObserveFavoriteDrinksUseCase
import ru.urfu.teaguide.domain.usecase.ObserveFilterCategoryUseCase
import ru.urfu.teaguide.domain.usecase.SaveFilterCategoryUseCase
import ru.urfu.teaguide.domain.usecase.ToggleFavoriteDrinkUseCase
import ru.urfu.teaguide.presentation.catalog.CatalogViewModel
import ru.urfu.teaguide.presentation.details.DrinkDetailsViewModel

val mainModule = module {
    single<DrinkRepository> {
        NetworkDrinkRepositoryImpl(
            api = get(),
            filterDataStore = get(),
            favoriteDao = get()
        )
    }

    factory { GetDrinksUseCase(repository = get()) }
    factory { GetDrinkByIdUseCase(repository = get()) }
    factory { ObserveFilterCategoryUseCase(repository = get()) }
    factory { SaveFilterCategoryUseCase(repository = get()) }
    factory { ObserveFavoriteDrinksUseCase(repository = get()) }
    factory { ToggleFavoriteDrinkUseCase(repository = get()) }

    viewModel {
        CatalogViewModel(
            getDrinksUseCase = get(),
            observeFilterCategoryUseCase = get(),
            saveFilterCategoryUseCase = get(),
            observeFavoriteDrinksUseCase = get(),
            toggleFavoriteDrinkUseCase = get(),
            filterBadgeCache = get()
        )
    }

    viewModel { (drinkId: Int) ->
        DrinkDetailsViewModel(
            drinkId = drinkId,
            getDrinkByIdUseCase = get(),
            observeFavoriteDrinksUseCase = get(),
            toggleFavoriteDrinkUseCase = get()
        )
    }
}