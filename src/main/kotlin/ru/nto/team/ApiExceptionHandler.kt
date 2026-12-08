package ru.nto.team

import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

// TODO: implement domain errors and validation errors. This only makes unfinished routes usable.
class ApiException(val status: Int, message: String?= null, val errors: Map<String, String>?=null) : RuntimeException(message)

@RestControllerAdvice
class ApiExceptionHandler {
    @ExceptionHandler(ApiException::class)
    fun unfinished(error: ApiException): ResponseEntity<Map<String, Any?>> {
        val body= if(error.errors !=null)
            mapOf("errors" to error.errors)
        else{
            mapOf("error" to (error.message ?: "Error"))
        }
        return ResponseEntity.status(error.status).body(body)
    }
}
