package com.example.mycourse

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MateriFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_materi, container, false)

        val recyclerView = view.findViewById<RecyclerView>(R.id.recyclerViewMateri)
        recyclerView.layoutManager = LinearLayoutManager(requireContext())

        val dataMateri = listOf(
            Materi("OOP", "Belajar tentang class, object, dan inheritance"),
            Materi("Android Basics", "Mengenal activity, fragment, dan layout"),
            Materi("RecyclerView", "Membuat list dinamis"),
            Materi("Intent", "Navigasi antar activity"),
            Materi("Fragment", "Membagi UI menjadi bagian kecil"),
            Materi("SQLite", "Database lokal Android"),
            Materi("Room", "ORM untuk database Android"),
            Materi("Networking", "Mengambil data dari API"),
            Materi("Coroutines", "Menjalankan proses async"),
            Materi("Jetpack Compose", "Modern UI toolkit")
        )

        recyclerView.adapter = MateriAdapter(requireContext(), dataMateri)

        return view
    }
}
