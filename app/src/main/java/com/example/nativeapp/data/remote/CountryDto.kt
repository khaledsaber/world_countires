package com.example.nativeapp.data.remote

import com.example.nativeapp.data.model.Country
import kotlinx.serialization.Serializable

@Serializable
data class CountriesResponse(
    val data: DataPayload = DataPayload()
)

@Serializable
data class DataPayload(
    val objects: List<CountryDto> = emptyList(),
    val meta: MetaDto = MetaDto()
)

@Serializable
data class MetaDto(
    val total: Int = 0
)

@Serializable
data class CountryDto(
    val names: NamesDto = NamesDto(),
    val capitals: List<CapitalDto> = emptyList(),
    val languages: List<LanguageDto> = emptyList(),
    val flag: FlagDto = FlagDto()
)

@Serializable
data class NamesDto(
    val common: String = "",
    val official: String = ""
)

@Serializable
data class CapitalDto(
    val name: String = ""
)

@Serializable
data class LanguageDto(
    val name: String = ""
)

@Serializable
data class FlagDto(
    val emoji: String = "",
    val url_png: String = ""
)

fun CountryDto.toDomain() = Country(
    commonName = names.common,
    officialName = names.official,
    language = languages.joinToString(", ") { it.name }.ifEmpty { "—" },
    flagEmoji = flag.emoji,
    flagUrl = flag.url_png,
    capital = capitals.firstOrNull()?.name.orEmpty()
)
