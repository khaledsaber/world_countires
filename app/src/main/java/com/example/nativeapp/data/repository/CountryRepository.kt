package com.example.nativeapp.data.repository

import com.example.nativeapp.data.model.Country

class CountryRepository {

    fun getCountries(): List<Country> = countries

    private val countries = listOf(
        Country("Argentina", "Spanish", "🇦🇷", "Buenos Aires"),
        Country("Australia", "English", "🇦🇺", "Canberra"),
        Country("Austria", "German", "🇦🇹", "Vienna"),
        Country("Belgium", "Dutch, French, German", "🇧🇪", "Brussels"),
        Country("Brazil", "Portuguese", "🇧🇷", "Brasília"),
        Country("Canada", "English, French", "🇨🇦", "Ottawa"),
        Country("China", "Mandarin", "🇨🇳", "Beijing"),
        Country("Colombia", "Spanish", "🇨🇴", "Bogotá"),
        Country("Czech Republic", "Czech", "🇨🇿", "Prague"),
        Country("Denmark", "Danish", "🇩🇰", "Copenhagen"),
        Country("Egypt", "Arabic", "🇪🇬", "Cairo"),
        Country("Finland", "Finnish, Swedish", "🇫🇮", "Helsinki"),
        Country("France", "French", "🇫🇷", "Paris"),
        Country("Germany", "German", "🇩🇪", "Berlin"),
        Country("Greece", "Greek", "🇬🇷", "Athens"),
        Country("India", "Hindi, English", "🇮🇳", "New Delhi"),
        Country("Indonesia", "Indonesian", "🇮🇩", "Jakarta"),
        Country("Ireland", "Irish, English", "🇮🇪", "Dublin"),
        Country("Italy", "Italian", "🇮🇹", "Rome"),
        Country("Japan", "Japanese", "🇯🇵", "Tokyo"),
        Country("Kenya", "Swahili, English", "🇰🇪", "Nairobi"),
        Country("Mexico", "Spanish", "🇲🇽", "Mexico City"),
        Country("Morocco", "Arabic, Berber", "🇲🇦", "Rabat"),
        Country("Netherlands", "Dutch", "🇳🇱", "Amsterdam"),
        Country("New Zealand", "English, Māori", "🇳🇿", "Wellington"),
        Country("Nigeria", "English", "🇳🇬", "Abuja"),
        Country("Norway", "Norwegian", "🇳🇴", "Oslo"),
        Country("Poland", "Polish", "🇵🇱", "Warsaw"),
        Country("Portugal", "Portuguese", "🇵🇹", "Lisbon"),
        Country("Russia", "Russian", "🇷🇺", "Moscow"),
        Country("Saudi Arabia", "Arabic", "🇸🇦", "Riyadh"),
        Country("South Africa", "11 official languages", "🇿🇦", "Pretoria"),
        Country("South Korea", "Korean", "🇰🇷", "Seoul"),
        Country("Spain", "Spanish", "🇪🇸", "Madrid"),
        Country("Sweden", "Swedish", "🇸🇪", "Stockholm"),
        Country("Switzerland", "German, French, Italian, Romansh", "🇨🇭", "Bern"),
        Country("Thailand", "Thai", "🇹🇭", "Bangkok"),
        Country("Turkey", "Turkish", "🇹🇷", "Ankara"),
        Country("Ukraine", "Ukrainian", "🇺🇦", "Kyiv"),
        Country("United Kingdom", "English", "🇬🇧", "London"),
        Country("United States", "English", "🇺🇸", "Washington, D.C."),
        Country("Vietnam", "Vietnamese", "🇻🇳", "Hanoi")
    )
}
