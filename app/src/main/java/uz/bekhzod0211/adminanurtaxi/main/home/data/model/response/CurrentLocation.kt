package uz.bekhzod0211.adminanurtaxi.main.home.data.model.response


import com.google.gson.annotations.SerializedName

data class CurrentLocation(
    @SerializedName("additionalProp1")
    val additionalProp1: Int,
    @SerializedName("additionalProp2")
    val additionalProp2: Int,
    @SerializedName("additionalProp3")
    val additionalProp3: Int
)