package com.gunder.state.ui.home

import androidx.compose.foundation.layout.Arrangement // // Mengatur jarak/posisi anak (Children) pada sumbu utama.
import androidx.compose.foundation.layout.Row // // Layout untuk menyusun elemen secara Horizontal (Samping).
import androidx.compose.foundation.layout.fillMaxSize // // Modifier agar komponen memenuhi layar.
import androidx.compose.material3.Text // // Komponen untuk menampilkan tulisan.
import androidx.compose.runtime.Composable // // Anotasi wajib untuk UI.
import androidx.compose.ui.Alignment // // Mengatur perataan (Alignment) pada sumbu silang.
import androidx.compose.ui.Modifier // // Alat untuk memodifikasi tampilan (ukuran, padding, dll).
import androidx.navigation.NavController // // Pengontrol navigasi.


@Composable // // Menandakan fungsi ini akan menggambar UI.
fun HomeScreen(navController: NavController) {
    // // Parameter 'navController' diterima di sini.
    // // Walaupun di kode ini belum dipakai, biasanya kita butuh ini
    // // kalau mau bikin tombol "Logout" atau "Back" nanti.

    // // Row: Wadah yang biasanya menyusun elemen ke samping.
    // // Di sini kita gunakan Row sebagai "Container" satu layar penuh.
    Row(
        modifier = Modifier.fillMaxSize(), // // Membuat Row ini memenuhi seluruh layar HP (lebar & tinggi mentok).

        // // verticalAlignment: Mengatur posisi isi di sumbu Vertikal (Atas-Bawah).
        // // 'Alignment.CenterVertically': Membuat isi (Teks) berada di tengah-tengah atas & bawah.
        verticalAlignment = Alignment.CenterVertically,

        // // horizontalArrangement: Mengatur posisi isi di sumbu Horizontal (Kiri-Kanan).
        // // 'Arrangement.Center': Membuat isi (Teks) berada di tengah-tengah kiri & kanan.
        horizontalArrangement = Arrangement.Center
    ) {
        // // Konten yang ditampilkan.
        // // Karena pengaturan Row di atas (CenterVertically & Center),
        // // teks ini akan muncul PAS DI TENGAH LAYAR.
        Text(text = "Hello Home")
    }
}