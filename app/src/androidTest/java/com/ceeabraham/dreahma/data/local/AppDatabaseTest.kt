package com.ceeabraham.dreahma.data.local

import android.content.Context
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.ceeabraham.dreahma.data.repository.PatientRepository
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class AppDatabaseTest {
    @Test
    fun patientDeletionWritesAuditAndDeletesPatient() = runBlocking {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val database = Room.inMemoryDatabaseBuilder(context, AppDatabase::class.java).build()
        val repository = PatientRepository(database)
        val patientId = repository.addPatient(Patient(name = "Test Patient"))

        repository.deletePatientWithAcknowledgement(
            patientId = patientId,
            doctorAcknowledgement = "Dr. Abraham",
            relatedDataWarningAccepted = true
        )

        assertNull(database.patientDao().getPatient(patientId))
        assertEquals(1, database.patientDeletionAuditDao().getAuditsForPatient(patientId).size)
        database.close()
    }
}
