package ru.nto.team

import jakarta.persistence.Table
import jakarta.transaction.Status
import org.apache.coyote.ActionCode
import org.springframework.data.jpa.domain.AbstractPersistable_.id
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import org.springframework.stereotype.Service

// TODO: extend JpaRepository only after the corresponding JPA model is connected.
// These interfaces are intentionally not active Spring Data repositories yet.
interface StaffRepository: JpaRepository<Staff, Long>{
    fun findByCode(code: String): Staff?
}
@Service
class Search(private  val staffRepository: StaffRepository){
    fun getById(id: Long): Staff?{
        return staffRepository.findById(id).orElse(null)
    }
}
interface PassRequestRepository : JpaRepository<PassRequest, Long>{
    fun findByHost(host: Staff):List<PassRequest>
    fun findByHostAndStatus(
        host: Staff,
        status: RequestStatus
    ): List<PassRequest>
}


