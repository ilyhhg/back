package ru.nto.team

import org.springframework.data.jpa.repository.JpaRepository

// TODO: extend JpaRepository only after the corresponding JPA model is connected.
// These interfaces are intentionally not active Spring Data repositories yet.
interface StaffRepository
interface PassRequestRepository : JpaRepository<PassRequest, Long>
