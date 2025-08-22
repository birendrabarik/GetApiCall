package com.example.getapicall.domain.repository

import com.example.getapicall.data.network.NetworkResponse
import com.example.getapicall.domain.model.School

interface NetworkRepository {

    suspend fun getSchools(): NetworkResponse<List<School>>
}