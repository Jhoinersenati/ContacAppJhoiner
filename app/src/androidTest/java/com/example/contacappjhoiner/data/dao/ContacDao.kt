package com.example.contacappjhoiner.data.dao

import androidx.room.*
import com.example.contacappjhoiner.data.model.Contact
import kotlinx.coroutines.flow.Flow // 1. Corregido import 'kotlinx'

@Dao
interface ContactDao { // 2. Corregido 'ContactDao'

    // Obtener todos los contactos ordenados por nombre
    @Query("SELECT * FROM contacts ORDER BY name ASC") // 3. Corregido '@Query' y 'FROM'
    fun getAllContacts(): Flow<List<Contact>>

    // Obtener solo los favoritos
    @Query("SELECT * FROM contacts WHERE isFavorite = 1 ORDER BY name ASC")
    fun getFavorites(): Flow<List<Contact>>

    // Obtener un contacto por ID
    @Query("SELECT * FROM contacts WHERE id = :id") // 4. 'id' debe coincidir con el modelo
    suspend fun getContactById(id: Int): Contact?

    // Insertar un nuevo contacto
    @Insert(onConflict = OnConflictStrategy.REPLACE) // 5. 'onConflict' en minúscula
    suspend fun insertContact(contact: Contact)

    // Actualizar contacto existente
    @Update // 6. Corregido '@Update'
    suspend fun updateContact(contact: Contact)

    // Eliminar
    @Delete
    suspend fun deleteContact(contact: Contact)

    // Cambiar estado de favorito (Toggle)
    @Query("UPDATE contacts SET isFavorite = NOT isFavorite WHERE id = :id") // 7. Corregida lógica SQL
    suspend fun toggleFavorite(id: Int)
}