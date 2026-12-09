package ru.nto.team

import org.springframework.stereotype.Service

@Service
class StaffService(private val staffRepository: StaffRepository) {
    fun profile(code: String): ProfileDto{
        if(code.length!=4 || !code.all{
                it in 'A'..'Z' || it in 'a'..'z' || it in '0'..'9'
            } ){
            throw ApiException(400, "Invalid code format")
        }
        val staff= staffRepository.findByCode(code)
            ?: throw ApiException(401,"Unauthorized")
        return ProfileDto(name=staff.fullName)
    }
}