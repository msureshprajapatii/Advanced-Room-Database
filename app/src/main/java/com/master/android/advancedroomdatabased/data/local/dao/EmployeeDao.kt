package com.master.android.advancedroomdatabased.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import com.master.android.advancedroomdatabased.data.local.entity.EmployeeEntity
import com.master.android.advancedroomdatabased.data.local.entity.EmploymentHistoryEntity
import com.master.android.advancedroomdatabased.data.local.entity.TechnologyEntity
import com.master.android.advancedroomdatabased.data.local.relation.EmployeeWithDetails
import kotlinx.coroutines.flow.Flow

@Dao
interface EmployeeDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertEmployee(
        employee: EmployeeEntity
    ): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTechnologies(
        technologies: List<TechnologyEntity>
    )

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertEmploymentHistory(
        history: List<EmploymentHistoryEntity>
    )

    @Transaction
    @Query("""
        SELECT * FROM employees
        ORDER BY createdAt DESC
    """)
    fun getEmployeesWithDetails():
            Flow<List<EmployeeWithDetails>>

    @Transaction
    @Query("""
        SELECT * FROM employees
        WHERE employeeId = :employeeId
    """)
    fun getEmployeeDetailsById(
        employeeId: Int
    ): Flow<EmployeeWithDetails>

    @Transaction
    suspend fun insertEmployeeWithDetails(
        employee: EmployeeEntity,
        technologies: List<TechnologyEntity>,
        employmentHistory: List<EmploymentHistoryEntity>
    ) {

        val employeeId = insertEmployee(employee).toInt()

        insertTechnologies(
            technologies.map {
                it.copy(
                    employeeOwnerId = employeeId
                )
            }
        )

        insertEmploymentHistory(
            employmentHistory.map {
                it.copy(
                    employeeOwnerId = employeeId
                )
            }
        )
    }
}