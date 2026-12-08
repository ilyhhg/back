package ru.nto.team

import org.springframework.stereotype.Service

@Service
class StaffService(private val staffRepository: StaffRepository) {
    fun profile(code: String): ProfileDto{
        val search= staffRepository.findByCode(code)
        if(code.length!=4 || !code.all{
                it in 'A'..'Z' || it in 'a'..'z' || it in '0'..'9'
            } ){
            throw ApiException(400, "Invalid code format")
        }
        if(search==null){
            println("Nothing")
           return  throw ApiException(401, "Unauthorized")
        }
        else{
            println(search.fullName)
            return ProfileDto(name = search.fullName)
        }
    }
}