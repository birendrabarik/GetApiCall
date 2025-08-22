package com.example.getapicall.domain.model

import com.google.gson.annotations.SerializedName

data class School(

    @SerializedName("dbn")val dbn: String? = "",
    @SerializedName("school_name")val school_name: String? = "",
    @SerializedName("phone_number")val phone_number: String? = ""
)
