package com.example.kidololand

import com.google.gson.annotations.SerializedName

data class EmployeeResponse(
    @SerializedName("employees")
    val employees: List<Employee> = emptyList()
)
