package com.gunder.state

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.gunder.state.ui.home.HomeScreen
import com.gunder.state.ui.login.LoginScreen
import com.gunder.state.ui.theme.StateTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // // setContent: Titik awal di mana Jetpack Compose mulai menggambar UI.
        setContent {
            StateTheme { // // Membungkus aplikasi dengan tema (Warna, Font, Bentuk).

                // --- 1. NAV CONTROLLER (SUPIR) ---
                // // 'navController' adalah objek paling penting dalam navigasi.
                // // Dia bertugas mencatat riwayat (Back Stack) dan melakukan perpindahan layar.
                // // 'rememberNavController()': Membuat dan mengingat controller ini agar tidak hilang saat refresh.
                val navController = rememberNavController()

                // --- 2. NAV HOST (WADAH LAYAR) ---
                // // 'NavHost' adalah area di layar yang isinya akan BERUBAH-UBAH.
                // // Dia butuh 'navController' untuk tahu harus menampilkan apa.
                // // 'startDestination = "login"': Menentukan layar apa yang PERTAMA KALI muncul saat aplikasi dibuka.
                NavHost(navController = navController, startDestination = "login") {

                    // --- 3. NAV GRAPH (PETA JALAN) ---
                    // // Di dalam kurung kurawal ini, kita mendaftarkan semua halaman yang ada di aplikasi.

                    // // RUTE 1: LOGIN
                    // // "login" adalah kuncinya (seperti alamat URL).
                    // // Jika navController disuruh ke "login", dia akan menampilkan blok kode di bawah ini.
                    composable("login") {
                        // // Kita memanggil UI LoginScreen.
                        // // Kita MENGOPER 'navController' ke dalamnya, supaya tombol di halaman Login
                        // // bisa memanggil fungsi 'navController.navigate("home")'.
                        LoginScreen(navController)
                    }

                    // // RUTE 2: HOME
                    // // "home" adalah alamat tujuannya.
                    composable("home"){
                        HomeScreen(navController)
                    }
                }
            }
        }
    }
}