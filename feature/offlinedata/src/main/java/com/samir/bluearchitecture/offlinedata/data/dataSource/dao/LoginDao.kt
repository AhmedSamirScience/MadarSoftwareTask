package com.samir.bluearchitecture.offlinedata.data.dataSource.dao

import androidx.room.Dao
import androidx.room.Query
import com.samir.bluearchitecture.data.main.dataSource.BaseDao
import com.samir.bluearchitecture.offlinedata.data.dataSource.model.LoginEntity

@Dao
interface LoginDao : BaseDao<LoginEntity> {
  @Query("SELECT * FROM login LIMIT 1")
  suspend fun getLastLogin(): LoginEntity?

  @Query("SELECT * FROM login")
  suspend fun getAllLogins(): List<LoginEntity>
}
