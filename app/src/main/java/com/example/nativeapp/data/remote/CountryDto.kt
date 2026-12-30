package com.example.nativeapp.data.remote

import com.example.nativeapp.data.model.Country
import com.example.nativeapp.data.model.CountryDetail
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
    val codes: CodesDto = CodesDto(),
    val capitals: List<CapitalDto> = emptyList(),
    val languages: List<LanguageDto> = emptyList(),
    val flag: FlagDto = FlagDto(),
    val region: String = "",
    val subregion: String = "",
    val population: Long = 0,
    val area: AreaDto = AreaDto(),
    val currencies: List<CurrencyDto> = emptyList(),
    val continents: List<String> = emptyList(),
    val timezones: List<String> = emptyList(),
    val links: LinksDto = LinksDto()
)

@Serializable
data class NamesDto(
    val common: String = "",
    val official: String = ""
)

@Serializable
data class CodesDto(
    val alpha_2: String = "",
    val alpha_3: String = ""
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
    val url_png: String = "",
    val description: String = ""
)

@Serializable
data class AreaDto(
    val kilometers: Double = 0.0
)

@Serializable
data class CurrencyDto(
    val code: String = "",
    val name: String = "",
    val symbol: String = ""
)

@Serializable
data class LinksDto(
    val google_maps: String = "",
    val open_street_maps: String = ""
)

fun CountryDto.toDomain() = Country(
    code = codes.alpha_2,
    commonName = names.common,
    officialName = names.official,
    language = languages.joinToString(", ") { it.name }.ifEmpty { "—" },
    flagEmoji = flag.emoji,
    flagUrl = flag.url_png,
    capital = capitals.firstOrNull()?.name.orEmpty()
)

fun CountryDto.toDetail() = CountryDetail(
    code = codes.alpha_2,
    commonName = names.common,
    officialName = names.official,
    capital = capitals.joinToString(", ") { it.name },
    flagUrl = flag.url_png,
    flagEmoji = flag.emoji,
    region = region,
    subregion = subregion,
    population = population,
    areaKm = area.kilometers,
    languages = languages.map { it.name },
    currencies = currencies.map { listOf(it.name, it.symbol).filter(String::isNotBlank).joinToString(" ") },
    continents = continents,
    timezones = timezones,
    mapUrl = links.google_maps.ifEmpty { links.open_street_maps }
)
