package uz.bekhzod0211.adminanurtaxi.login.admin_signup.data.model.request

import com.google.gson.annotations.SerializedName

data class AdminSignupRequest(
    @SerializedName("admin_secret")
    val adminSecret: String,
    @SerializedName("full_name")
    val fullName: String,
    @SerializedName("password")
    val password: String,
    @SerializedName("phone")
    val phone: String
)