package com.example.belajar_firebase

import android.app.AlertDialog
import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.*
import com.example.belajar_firebase.Anggota
import com.google.firebase.database.FirebaseDatabase

class AnggotaAdapter(
    val anggotaContext: Context,
    val layoutResId: Int,
    val anggotalist: List<Anggota>
) : ArrayAdapter<Anggota>(anggotaContext, layoutResId, anggotalist) {

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val layoutInflater: LayoutInflater = LayoutInflater.from(anggotaContext)
        val view: View = layoutInflater.inflate(layoutResId, null)

        val o_nama: TextView = view.findViewById(R.id.ou_nama)
        val o_kota: TextView = view.findViewById(R.id.ou_kota)
        val o_usia: TextView = view.findViewById(R.id.ou_usia)
        val o_noHp: TextView = view.findViewById(R.id.ou_noHp)
        val imgEdit: ImageView = view.findViewById(R.id.icn_edit)

        val anggota = anggotalist[position]

        imgEdit.setOnClickListener {
            updateDialog(anggota)
        }

        o_nama.text = "Nama : " + anggota.nama
        o_kota.text = "Kota Lahir : " + anggota.kota
        o_usia.text = "Usia : " + anggota.usia + " tahun"
        o_noHp.text = "No Hp : " + anggota.noHp

        return view
    }

    private fun updateDialog(anggota: Anggota) {
        val builder = AlertDialog.Builder(anggotaContext)
        val inflater = LayoutInflater.from(anggotaContext)
        builder.setTitle("Update Data")
        val view = inflater.inflate(R.layout.activity_update, null)

        val edtNama = view.findViewById<EditText>(R.id.upNama)
        val edtKota = view.findViewById<EditText>(R.id.upKota)
        val edtUsia = view.findViewById<EditText>(R.id.upUsia)
        val edtNoHp = view.findViewById<EditText>(R.id.upNoHp)

        edtNama.setText(anggota.nama)
        edtKota.setText(anggota.kota)
        edtUsia.setText(anggota.usia)
        edtNoHp.setText(anggota.noHp)

        builder.setView(view)

        builder.setPositiveButton("Ubah") { p0, p1 ->
            val dbAnggota = FirebaseDatabase.getInstance().getReference("anggota")
            val nama = edtNama.text.toString().trim()
            val kota = edtKota.text.toString().trim()
            val usia = edtUsia.text.toString()
            val noHp = edtNoHp.text.toString()

            if (nama.isEmpty() || kota.isEmpty() || usia.isEmpty() || noHp.isEmpty()) {
                Toast.makeText(anggotaContext, "Isi data secara lengkap", Toast.LENGTH_SHORT).show()
                return@setPositiveButton
            }

            // PERBAIKAN: Sesuaikan dengan urutan model (id, nama, noHp, usia, kota)
            val updatedAnggota = Anggota(anggota.id, nama, noHp, usia, kota)

            dbAnggota.child(anggota.id).setValue(updatedAnggota)
            Toast.makeText(anggotaContext, "Data berhasil di update", Toast.LENGTH_SHORT).show()
        }

        builder.setNeutralButton("Batal") { p0, p1 -> }

        builder.setNegativeButton("Hapus") { p0, p1 ->
            val dbAnggota = FirebaseDatabase.getInstance().getReference("anggota")
            dbAnggota.child(anggota.id).removeValue().addOnCompleteListener {
                Toast.makeText(anggotaContext, "Data berhasil di hapus", Toast.LENGTH_SHORT).show()
            }

            val dbDetil = FirebaseDatabase.getInstance().getReference("detil anggota")
            dbDetil.child(anggota.id).removeValue()
        }

        val alert = builder.create()
        alert.show()
    }
}