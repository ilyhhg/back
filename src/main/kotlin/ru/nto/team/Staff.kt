package ru.nto.team

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.OneToMany
import jakarta.persistence.Table
import org.hibernate.annotations.CascadeType
import org.hibernate.annotations.Fetch

// TODO: connect this class to staff using JPA; id is generated, code is unique.
@Entity
@Table(name = "staff")
class Staff(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long = 0 ,
    @Column(length = 4, nullable = false, unique = true)
    var code: String = "",
    @Column(name = "full_name", nullable = false, length = 150)
    var fullName: String = "")
