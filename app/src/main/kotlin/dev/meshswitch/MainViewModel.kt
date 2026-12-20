package dev.meshswitch

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import kotlinx.coroutines.flow.StateFlow

class MainViewModel(
    private val repository: ProfileRepository
) : ViewModel() {

    val profiles: StateFlow<List<MeshProfile>> = repository.profiles

    fun addProfile(profile: MeshProfile) {
        repository.addProfile(profile)
    }
}

class MainViewModelFactory(
    private val repository: ProfileRepository
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(MainViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return MainViewModel(repository) as T
        }

        throw IllegalArgumentException("Unknown ViewModel class")
    }
}