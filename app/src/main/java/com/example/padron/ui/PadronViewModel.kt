package com.example.padron.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.padron.data.AppDatabase
import com.example.padron.data.CsvImporter
import com.example.padron.data.Elector
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class PadronViewModel(application: Application) : AndroidViewModel(application) {
    private val database = AppDatabase.getDatabase(application)
    private val electorDao = database.electorDao()

    private val _searchResult = MutableStateFlow<Elector?>(null)
    val searchResult: StateFlow<Elector?> = _searchResult

    private val _lastSearchedCedula = MutableStateFlow("")
    val lastSearchedCedula: StateFlow<String> = _lastSearchedCedula

    private val _isSearching = MutableStateFlow(false)
    val isSearching: StateFlow<Boolean> = _isSearching

    init {
        viewModelScope.launch {
            CsvImporter.importFromAssets(application, database, "electores.csv")
        }
    }

    fun search(cedula: String) {
        viewModelScope.launch {
            _isSearching.value = true
            val cleanCedula = cedula.replace(".", "").trim()
            _lastSearchedCedula.value = cleanCedula
            _searchResult.value = electorDao.getByCedula(cleanCedula)
            _isSearching.value = false
        }
    }

    fun clearSearch() {
        _searchResult.value = null
        _lastSearchedCedula.value = ""
    }
}
