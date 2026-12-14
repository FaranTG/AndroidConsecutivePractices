package ru.urfu.teaguide.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class FirestoreListResponse(
    val documents: List<FirestoreDocumentDto> = emptyList()
)

@Serializable
data class FirestoreDocumentDto(
    val name: String = "",
    val fields: DrinkFieldsDto? = null
)

@Serializable
data class DrinkFieldsDto(
    val name: StringValueDto? = null,
    val category: StringValueDto? = null,
    val shortDescription: StringValueDto? = null,
    val fullDescription: StringValueDto? = null,
    val brewingTemp: StringValueDto? = null,
    val brewingTime: StringValueDto? = null,
    val imageUrl: StringValueDto? = null,
    val ingredients: ArrayFieldDto? = null
)

@Serializable
data class StringValueDto(
    val stringValue: String = ""
)

@Serializable
data class ArrayFieldDto(
    val arrayValue: ArrayValuesDto? = null
)

@Serializable
data class ArrayValuesDto(
    val values: List<StringValueDto> = emptyList()
)