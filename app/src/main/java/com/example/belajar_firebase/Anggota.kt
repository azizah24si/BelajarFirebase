package com.example.belajar_firebase

data class Anggota (
    val id: String,
    val nama: String,
    val noHp: String,
    val usia: String,
    val kota: String
){
    constructor() : this("", "", "", "", "")
}