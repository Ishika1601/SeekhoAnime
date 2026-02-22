package com.application.animechannel.data.model

import com.google.gson.annotations.SerializedName

data class AnimeMainCharacters(
    val data : List<Data>?
) {
    data class Data(
        val character : Character?,
        val role : String?,
        @SerializedName("voice_actors")
        val voiceActors : List<VoiceActors>?
    )

    data class Character(
        val name : String?
    )

    data class VoiceActors(
        val person : Person?,
        val language : String?
    )

    data class Person(
        val name : String?
    )
}