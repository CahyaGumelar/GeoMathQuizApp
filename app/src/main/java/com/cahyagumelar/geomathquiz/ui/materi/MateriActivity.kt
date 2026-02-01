package com.cahyagumelar.geomathquiz.ui.materi

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.cahyagumelar.geomathquiz.data.entity.MateriItem
import com.cahyagumelar.geomathquiz.databinding.ActivityMateriBinding
import com.google.android.material.tabs.TabLayout

class MateriActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMateriBinding
    private lateinit var adapter: MateriAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMateriBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupListeners()
        loadBangunDatar()
    }

    private fun setupListeners() {
        binding.btnBack.setOnClickListener {
            finish()
        }

        binding.tabLayout.addOnTabSelectedListener(object : TabLayout.OnTabSelectedListener {
            override fun onTabSelected(tab: TabLayout.Tab?) {
                when (tab?.position) {
                    0 -> loadBangunDatar()
                    1 -> loadBangunRuang()
                }
            }

            override fun onTabUnselected(tab: TabLayout.Tab?) {}
            override fun onTabReselected(tab: TabLayout.Tab?) {}
        })
    }

    private fun loadBangunDatar() {
        val items = listOf(
            MateriItem(
                name = "Persegi",
                nameEnglish = "Square",
                icon = "📐",
                keliling = "K = 4 × sisi",
                luas = "L = sisi × sisi",
                volume = null,
                luasPermukaan = null,
                note = null
            ),
            MateriItem(
                name = "Persegi Panjang",
                nameEnglish = "Rectangle",
                icon = "📏",
                keliling = "K = 2 × (panjang + lebar)",
                luas = "L = panjang × lebar",
                volume = null,
                luasPermukaan = null,
                note = null
            ),
            MateriItem(
                name = "Segitiga",
                nameEnglish = "Triangle",
                icon = "🔺",
                keliling = "K = sisi a + sisi b + sisi c",
                luas = "L = ½ × alas × tinggi",
                volume = null,
                luasPermukaan = null,
                note = null
            ),
            MateriItem(
                name = "Lingkaran",
                nameEnglish = "Circle",
                icon = "⭕",
                keliling = "K = 2 × π × r",
                luas = "L = π × r²",
                volume = null,
                luasPermukaan = null,
                note = "💡 π (pi) = 3.14 atau 22/7"
            ),
            MateriItem(
                name = "Trapesium",
                nameEnglish = "Trapezoid",
                icon = "🔷",
                keliling = "K = jumlah semua sisi",
                luas = "L = ½ × (a + b) × tinggi",
                volume = null,
                luasPermukaan = null,
                note = "a dan b adalah sisi sejajar"
            ),
            MateriItem(
                name = "Jajar Genjang",
                nameEnglish = "Parallelogram",
                icon = "▱",
                keliling = "K = 2 × (alas + sisi)",
                luas = "L = alas × tinggi",
                volume = null,
                luasPermukaan = null,
                note = null
            )
        )

        adapter = MateriAdapter(items)
        binding.rvMateri.adapter = adapter
    }

    private fun loadBangunRuang() {
        val items = listOf(
            MateriItem(
                name = "Kubus",
                nameEnglish = "Cube",
                icon = "🧊",
                keliling = null,
                luas = null,
                volume = "V = sisi³",
                luasPermukaan = "LP = 6 × sisi²",
                note = null
            ),
            MateriItem(
                name = "Balok",
                nameEnglish = "Cuboid",
                icon = "📦",
                keliling = null,
                luas = null,
                volume = "V = panjang × lebar × tinggi",
                luasPermukaan = "LP = 2 × (pl + pt + lt)",
                note = null
            ),
            MateriItem(
                name = "Tabung",
                nameEnglish = "Cylinder",
                icon = "🥫",
                keliling = null,
                luas = null,
                volume = "V = π × r² × tinggi",
                luasPermukaan = "LP = 2 × π × r × (r + tinggi)",
                note = "💡 π (pi) = 3.14 atau 22/7"
            ),
            MateriItem(
                name = "Kerucut",
                nameEnglish = "Cone",
                icon = "🍦",
                keliling = null,
                luas = null,
                volume = "V = ⅓ × π × r² × tinggi",
                luasPermukaan = "LP = π × r × (r + s)",
                note = "s adalah garis pelukis"
            ),
            MateriItem(
                name = "Bola",
                nameEnglish = "Sphere",
                icon = "⚽",
                keliling = null,
                luas = null,
                volume = "V = ⅘ × π × r³",
                luasPermukaan = "LP = 4 × π × r²",
                note = "💡 π (pi) = 3.14 atau 22/7"
            ),
            MateriItem(
                name = "Limas",
                nameEnglish = "Pyramid",
                icon = "🔺",
                keliling = null,
                luas = null,
                volume = "V = ⅓ × Luas alas × tinggi",
                luasPermukaan = "LP = Luas alas + jumlah luas sisi tegak",
                note = null
            )
        )

        adapter = MateriAdapter(items)
        binding.rvMateri.adapter = adapter
    }
}