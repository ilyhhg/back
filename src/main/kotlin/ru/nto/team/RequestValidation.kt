package ru.nto.team

import java.time.LocalDateTime

// TODO: normalization, strict date parsing and collecting all available field errors.
object RequestValidation{


}

data class ValidatedRequest(
    val fullname: String,
    val phone: String,
    val organization: String?,
    val purpose: String,
    val validFrom: LocalDateTime?,
    val validTo: LocalDateTime?,
    val errors: Map<String, String>
)

