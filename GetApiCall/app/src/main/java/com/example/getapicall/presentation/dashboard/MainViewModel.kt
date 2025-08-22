package com.example.getapicall.presentation.dashboard

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.getapicall.data.network.NetworkResponse
import com.example.getapicall.domain.model.School
import com.example.getapicall.domain.model.UiState
import com.example.getapicall.domain.usecases.GetSchoolsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(
    private val getSchoolsUseCase: GetSchoolsUseCase
):ViewModel(){

    private val _uiState = MutableStateFlow<UiState<List<School>>>(UiState.Loading)
     val uiState:StateFlow<UiState<List<School>>> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            getSchool()
        }
    }

    suspend fun getSchool(){
        val response = getSchoolsUseCase.invoke()
        when (response){
            is NetworkResponse.Success -> _uiState.value = UiState.Success(response.data as List<School>)
            is NetworkResponse.Error ->_uiState.value = UiState.Error(response.message)
        }
    }
}