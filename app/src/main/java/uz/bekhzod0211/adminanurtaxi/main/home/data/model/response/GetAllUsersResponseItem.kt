package uz.bekhzod0211.adminanurtaxi.main.home.data.model.response


import com.google.gson.annotations.SerializedName

data class GetAllUsersResponseItem(
    @SerializedName("approved_at")
    val approvedAt: String,
    @SerializedName("approved_by")
    val approvedBy: Int,
    @SerializedName("city")
    val city: String,
    @SerializedName("created_at")
    val createdAt: String,
    @SerializedName("current_balance")
    val currentBalance: Int,
    @SerializedName("current_location")
    val currentLocation: CurrentLocation,
    @SerializedName("date_of_birth")
    val dateOfBirth: String,
    @SerializedName("emergency_contact")
    val emergencyContact: String,
    @SerializedName("full_name")
    val fullName: String,
    @SerializedName("gender")
    val gender: String,
    @SerializedName("id")
    val id: Int,
    @SerializedName("is_active")
    val isActive: Boolean,
    @SerializedName("is_admin")
    val isAdmin: Boolean,
    @SerializedName("is_approved")
    val isApproved: Boolean,
    @SerializedName("is_dispatcher")
    val isDispatcher: Boolean,
    @SerializedName("is_driver")
    val isDriver: Boolean,
    @SerializedName("language")
    val language: String,
    @SerializedName("license_number")
    val licenseNumber: String,
    @SerializedName("license_plate")
    val licensePlate: String,
    @SerializedName("phone")
    val phone: String,
    @SerializedName("position")
    val position: String,
    @SerializedName("profile_photo")
    val profilePhoto: String,
    @SerializedName("rating")
    val rating: Int,
    @SerializedName("required_deposit")
    val requiredDeposit: Int,
    @SerializedName("tech_passport")
    val techPassport: String,
    @SerializedName("total_rides")
    val totalRides: Int,
    @SerializedName("vehicle_color")
    val vehicleColor: String,
    @SerializedName("vehicle_make")
    val vehicleMake: String,
    @SerializedName("vehicle_model")
    val vehicleModel: String,
    @SerializedName("vehicle_type")
    val vehicleType: String
)