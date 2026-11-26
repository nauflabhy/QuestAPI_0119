package com.example.questapi.apiservice

import com.example.questapi.modeldata.DataSiswa // Sesuaikan dengan nama package model milikmu
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface ServiceApiSiswa {
    @GET("bacaTeman.php")
    suspend fun getSiswa(): List<DataSiswa>

    @POST("insertTM.php")
    suspend fun postSiswa(@Body dataSiswa: DataSiswa):retrofit2
    .Response<Void>
}
