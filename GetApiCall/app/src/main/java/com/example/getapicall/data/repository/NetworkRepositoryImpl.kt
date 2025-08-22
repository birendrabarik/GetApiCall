package com.example.getapicall.data.repository

import com.example.getapicall.data.network.NetworkApi
import com.example.getapicall.data.network.NetworkResponse
import com.example.getapicall.domain.model.School
import com.example.getapicall.domain.repository.NetworkRepository
import javax.inject.Inject

class NetworkRepositoryImpl @Inject constructor(
    private val networkApi: NetworkApi
) :NetworkRepository{
    override suspend fun getSchools(): NetworkResponse<List<School>> {
        return try {
            NetworkResponse.Success(networkApi.getSchools())
        }catch (e:Exception){
            NetworkResponse.Error("Error Message")
        }
    }

}