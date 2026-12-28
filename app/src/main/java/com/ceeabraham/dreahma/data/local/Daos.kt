package com.ceeabraham.dreahma.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Upsert
import kotlinx.coroutines.flow.Flow

@Dao
interface PatientDao {
    @Query("SELECT * FROM patients ORDER BY name COLLATE NOCASE")
    fun getPatients(): Flow<List<Patient>>

    @Query("SELECT * FROM patients WHERE id = :id")
    suspend fun getPatient(id: Long): Patient?

    @Insert
    suspend fun insertPatient(patient: Patient): Long

    @Query("DELETE FROM patients WHERE id = :id")
    suspend fun deletePatient(id: Long)
}

@Dao
interface ClinicDao {
    @Insert
    suspend fun insertCase(caseEntity: CaseEntity): Long

    @Query("SELECT * FROM cases WHERE patientId = :patientId ORDER BY createdAt DESC")
    fun getCasesForPatient(patientId: Long): Flow<List<CaseEntity>>

    @Insert
    suspend fun insertSymptom(symptom: SymptomEntity): Long

    @Query("SELECT * FROM symptoms WHERE caseId = :caseId")
    fun getSymptomsForCase(caseId: Long): Flow<List<SymptomEntity>>

    @Insert
    suspend fun insertVisit(visit: VisitEntity): Long

    @Query("SELECT * FROM visits WHERE patientId = :patientId ORDER BY visitNumber")
    fun getVisitsForPatient(patientId: Long): Flow<List<VisitEntity>>

    @Insert
    suspend fun insertVisitSymptom(visitSymptom: VisitSymptomEntity): Long

    @Query("SELECT * FROM visit_symptoms WHERE visitId = :visitId")
    fun getSymptomsForVisit(visitId: Long): Flow<List<VisitSymptomEntity>>

    @Insert
    suspend fun insertPrescription(prescription: PrescriptionEntity): Long

    @Insert
    suspend fun insertPrescriptionItem(item: PrescriptionItemEntity): Long

    @Query("SELECT * FROM prescriptions WHERE patientId = :patientId ORDER BY createdAt DESC")
    fun getPrescriptionsForPatient(patientId: Long): Flow<List<PrescriptionEntity>>

    @Insert
    suspend fun insertPayment(payment: PaymentEntity): Long

    @Query("SELECT * FROM payments WHERE patientId = :patientId ORDER BY paymentDate DESC")
    fun getPaymentsForPatient(patientId: Long): Flow<List<PaymentEntity>>
}

@Dao
interface PatientDeletionAuditDao {
    @Insert
    suspend fun insertAudit(audit: PatientDeletionAuditEntity)

    @Query("SELECT * FROM patient_deletion_audit WHERE patientId = :patientId ORDER BY deletedAt DESC")
    suspend fun getAuditsForPatient(patientId: Long): List<PatientDeletionAuditEntity>
}

@Dao
interface AppSettingsDao {
    @Upsert
    suspend fun upsertSetting(setting: AppSettingsEntity)

    @Query("SELECT * FROM app_settings WHERE key = :key")
    suspend fun getSetting(key: String): AppSettingsEntity?
}
