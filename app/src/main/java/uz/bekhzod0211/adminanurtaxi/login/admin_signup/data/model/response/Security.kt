package uz.bekhzod0211.adminanurtaxi.login.admin_signup.data.model.response


import com.google.gson.annotations.SerializedName

data class Security(
    @SerializedName("Bearer")
    val bearer: Bearer
)