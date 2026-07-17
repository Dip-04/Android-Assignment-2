package com.example.kidololand

import retrofit2.http.GET

interface EmployeeApiService {
    @GET("dummy/EmployeeDetails.json")
    suspend fun getEmployees(): EmployeeResponse
}
