package ru.nto.team

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.EnumType
import jakarta.persistence.Enumerated
import jakarta.persistence.FetchType
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.OneToMany
import jakarta.persistence.Table
import org.hibernate.annotations.CascadeType
import java.time.LocalDateTime

// TODO: JPA entity for pass_request, including a staff association and generated Long ID.
// No @Entity yet: the unfinished model must not prevent application startup.
@Entity
@Table(name = "pass_request")
class PassRequest(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long = 0,
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "host_id", nullable = false)
    var host: Staff ,
    @Column(name = "full_name", nullable = false, length = 150)
    var fullName: String,
    @Column(length = 12, nullable = false)
    var phone: String,
    @Column(length = 150)
    var organization: String?,
    @Column(length = 200, nullable = false)
    var purpose: String,
    @Column(nullable = false, name = "valid_from")
    var validFrom: LocalDateTime,
    @Column(nullable = false, name = "valid_to")
    var validTo: LocalDateTime,
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    var status: RequestStatus,
    @Column(length = 500)
    var comment: String?,
    @Column(nullable = false, name = "created_at")
    var createdAt: LocalDateTime,
    @Column(nullable = false, name = "updated_at")
    var updatedAt: LocalDateTime,
)
