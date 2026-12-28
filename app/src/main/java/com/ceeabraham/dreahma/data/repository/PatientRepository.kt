package com.ceeabraham.dreahma.data.repository

import androidx.room.withTransaction
import com.ceeabraham.dreahma.data.local.AppDatabase
import com.ceeabraham.dreahma.data.local.Patient
import com.ceeabraham.dreahma.data.local.PatientDeletionAuditEntity
import kotlinx.coroutines.flow.Flow

class PatientRepository(private val database: AppDatabase) {
    private val patientDao = database.patientDao()
    private val auditDao = database.patientDeletionAuditDao()

    val patients: Flow<List<Patient>> = patientDao.getPatients()

    suspend fun addPatient(patient: Patient): Long = patientDao.insertPatient(patient)

    suspend fun deletePatientWithAcknowledgement(
        patientId: Long,
        doctorAcknowledgement: String,
        relatedDataWarningAccepted: Boolean
    ) {
        require(doctorAcknowledgement.isNotBlank()) { "Doctor acknowledgement is required" }
        require(relatedDataWarningAccepted) { "Related-data warning must be accepted" }

        database.withTransaction {
            val patient = patientDao.getPatient(patientId)
                ?: throw IllegalArgumentException("Patient not found")

            auditDao.insertAudit(
                PatientDeletionAuditEntity(
                    patientId = patientId,
                    deletedAt = System.currentTimeMillis(),
                    doctorAcknowledgement = doctorAcknowledgement.trim(),
                    relatedDataWarningAccepted = relatedDataWarningAccepted,
                    auditNote = "Patient deleted with doctor acknowledgement"
                )
            )
            patientDao.deletePatient(patientId)
        }
    }
}
