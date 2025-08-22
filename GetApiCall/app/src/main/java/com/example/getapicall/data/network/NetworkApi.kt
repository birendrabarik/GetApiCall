package com.example.getapicall.data.network

import com.example.getapicall.domain.model.School
import com.example.getapicall.utilities.Constant.GET_SCHOOLS
import retrofit2.http.GET

interface NetworkApi {

    @GET(GET_SCHOOLS)
    suspend fun getSchools(): List<School>
}