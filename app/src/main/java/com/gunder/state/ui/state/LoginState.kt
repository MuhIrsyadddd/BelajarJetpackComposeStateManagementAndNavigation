package com.gunder.state.ui.state

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue // // Diperlukan agar kita bisa pakai kata kunci 'by'
import androidx.compose.runtime.mutableStateOf // // Fungsi untuk membuat data yang bisa diobservasi (dipantau)
import androidx.compose.runtime.remember // // Fungsi agar data tidak hilang saat Recomposition (refresh UI)
import androidx.compose.runtime.setValue // // Diperlukan agar kita bisa mengubah nilai variabel 'by'

// // KELAS STATE HOLDER (Pemegang Status)
// // Kelas biasa (bukan Composable) yang tugasnya KHUSUS menyimpan data untuk Login.
// // Tujuannya agar kode di LoginScreen.kt tidak terlalu pusing mengurus variabel.
class LoginState(initInput: String, initAlert: Boolean) {

    // // Properti Email
    // // 'var': Bisa diubah.
    // // 'by mutableStateOf(...)': Ini adalah Delegated Property.
    // // Artinya: "Tolong pantau variabel ini. Jika isinya berubah, beritahu semua UI yang makai variabel ini untuk update gambar ulang."
    var email by mutableStateOf(initInput)

    // // Properti Password
    // // Sama seperti email, ini juga dipantau perubahannya.
    var password by
    mutableStateOf(initInput)

    // // Properti Show Dialog
    // // Menyimpan status apakah Dialog sedang muncul (true) atau sembunyi (false).
    var showDialog by
    mutableStateOf(initAlert)
}

// // FUNGSI HELPER (Bantuan)
// // Fungsi ini dibuat untuk memudahkan kita memanggil LoginState di dalam UI.
@Composable // // Wajib @Composable karena di dalamnya kita memanggil 'remember'.
fun loginStateRemember(inputState: String, alertState: Boolean): LoginState = remember {
    // // 'remember': KUNCI UTAMA.
    // // Fungsi ini bilang ke Compose: "Tolong simpan objek LoginState ini di memori."
    // // "Jangan dibuat ulang (reset) meskipun layarnya digambar ulang (recomposition)."
    // // Kalau tidak pakai remember, setiap ketik 1 huruf, data akan reset jadi kosong lagi.
    LoginState(inputState, alertState)
}