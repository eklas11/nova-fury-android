package com.nova.assistant

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.first

private val Context.novaDataStore by preferencesDataStore(name = "nova_permanent_memory")

data class UserProfile(
    val name: String = "",
    val age: String = "",
    val profession: String = "",
    val goals: String = "",
    val preferences: String = "",
    val about: String = ""
)

data class NovaIdentity(
    val name: String = "Nova Fury",
    val role: String = "Personal AI Assistant",
    val purpose: String = "Help, guide and assist my user",
    val personality: String = "Friendly, intelligent, respectful and loyal",
    val relationship: String = "Dedicated personal assistant"
)

object NovaMemory {

    private val userName = stringPreferencesKey("user_name")
    private val userAge = stringPreferencesKey("user_age")
    private val userProfession = stringPreferencesKey("user_profession")
    private val userGoals = stringPreferencesKey("user_goals")
    private val userPreferences = stringPreferencesKey("user_preferences")
    private val userAbout = stringPreferencesKey("user_about")

    private val novaName = stringPreferencesKey("nova_name")
    private val novaRole = stringPreferencesKey("nova_role")
    private val novaPurpose = stringPreferencesKey("nova_purpose")
    private val novaPersonality = stringPreferencesKey("nova_personality")
    private val novaRelationship = stringPreferencesKey("nova_relationship")

    suspend fun saveUserProfile(context: Context, profile: UserProfile) {
        context.novaDataStore.edit {
            it[userName] = profile.name
            it[userAge] = profile.age
            it[userProfession] = profile.profession
            it[userGoals] = profile.goals
            it[userPreferences] = profile.preferences
            it[userAbout] = profile.about
        }
    }

    suspend fun getUserProfile(context: Context): UserProfile {
        val data = context.novaDataStore.data.first()
        return UserProfile(
            name = data[userName] ?: "",
            age = data[userAge] ?: "",
            profession = data[userProfession] ?: "",
            goals = data[userGoals] ?: "",
            preferences = data[userPreferences] ?: "",
            about = data[userAbout] ?: ""
        )
    }

    suspend fun saveNovaIdentity(context: Context, identity: NovaIdentity) {
        context.novaDataStore.edit {
            it[novaName] = identity.name
            it[novaRole] = identity.role
            it[novaPurpose] = identity.purpose
            it[novaPersonality] = identity.personality
            it[novaRelationship] = identity.relationship
        }
    }

    suspend fun getNovaIdentity(context: Context): NovaIdentity {
        val data = context.novaDataStore.data.first()
        return NovaIdentity(
            name = data[novaName] ?: "Nova Fury",
            role = data[novaRole] ?: "Personal AI Assistant",
            purpose = data[novaPurpose] ?: "Help, guide and assist my user",
            personality = data[novaPersonality] ?: "Friendly, intelligent, respectful and loyal",
            relationship = data[novaRelationship] ?: "Dedicated personal assistant"
        )
    }
}
