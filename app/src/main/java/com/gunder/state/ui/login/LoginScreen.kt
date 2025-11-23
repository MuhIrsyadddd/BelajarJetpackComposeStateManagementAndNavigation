package com.gunder.state.ui.login

// ... (Import library standar Compose & Material 3) ...
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.gunder.state.R
import com.gunder.state.ui.state.LoginState
import com.gunder.state.ui.state.loginStateRemember
import com.gunder.state.ui.theme.StateTheme

@Composable // // Menandakan ini adalah fungsi UI (Tampilan).
// // Parameter 'navController': Alat untuk pindah layar (misal: dari Login ke Home).
// // Parameter 'state': Data holder custom yang menyimpan email, password, dan status dialog.
fun LoginScreen(navController: NavController, state: LoginState = loginStateRemember(inputState = "", alertState = false)) {

    // // Column: Wadah utama yang menyusun isinya secara Vertikal (Atas ke Bawah).
    Column(
        modifier = Modifier
            .fillMaxSize() // // Column mengisi seluruh layar HP.
            .padding(16.dp), // // Memberi jarak 16dp dari tepi layar.
        horizontalAlignment = Alignment.CenterHorizontally, // // Semua isi rata tengah secara horizontal.
        verticalArrangement = Arrangement.Center // // Semua isi rata tengah secara vertikal (di tengah layar).
    ) {
        // --- 1. LOGO APLIKASI ---
        Image(
            painter = painterResource(id = R.drawable.ic_launcher_foreground), // // Mengambil gambar dari res/drawable.
            contentDescription = null, // // Deskripsi untuk aksesibilitas (opsional jika null).
            modifier = Modifier
                .size(100.dp) // // Ukuran gambar 100dp x 100dp.
                .clip(CircleShape) // // Memotong gambar menjadi bentuk Lingkaran.
        )

        // // Spacer: Memberi jarak kosong vertikal sebesar 16dp antara Logo dan Email.
        Spacer(modifier = Modifier.height(16.dp))

        // --- 2. INPUT EMAIL ---
        OutlinedTextField(
            value = state.email, // // Menampilkan teks yang tersimpan di variabel 'state.email'.
            onValueChange = { state.email = it }, // // Saat user mengetik, update 'state.email' dengan teks baru ('it').
            label = { Text("Email") }, // // Judul kecil di atas kotak input.
            leadingIcon = { // // Ikon di dalam kotak sebelah kiri.
                Icon(Icons.Default.Email, contentDescription = "Email")
            },
            modifier = Modifier
                .fillMaxWidth() // // Lebar kotak memenuhi layar.
                .onFocusChanged { focusState ->
                    // // (Opsional) Kode ini jalan jika user mengklik/keluar dari kotak ini.
                    // Handle focus changes if needed
                }
        )

        Spacer(modifier = Modifier.height(16.dp)) // // Jarak antar kotak input.

        // --- 3. INPUT PASSWORD ---
        OutlinedTextField(
            value = state.password, // // Menampilkan data password.
            onValueChange = { state.password = it }, // // Update data password saat mengetik.
            label = { Text("Password") },
            leadingIcon = {
                Icon(Icons.Default.Lock, contentDescription = "Password")
            },
            // // KeyboardOptions: Mengatur tombol Enter di keyboard menjadi tombol "Done" (Selesai).
            keyboardOptions = KeyboardOptions.Default.copy(
                imeAction = ImeAction.Done
            ),
            // // KeyboardActions: Apa yang terjadi saat tombol "Done" di keyboard ditekan.
            keyboardActions = KeyboardActions(
                onDone = {
                    // // Bisa diisi logika login di sini juga.
                }
            ),
            // // VisualTransformation: Mengubah teks menjadi titik-titik/bintang (agar tidak terbaca).
            visualTransformation = PasswordVisualTransformation(),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        // --- 4. TOMBOL LOGIN ---
        Button(
            onClick = {
                // // NAVIGASI: Perintah untuk pindah ke layar bernama "home".
                navController.navigate("home")

                // // (Baris di bawah ini dikomen, jika diaktifkan akan memunculkan Dialog alih-alih pindah layar)
                // state.showDialog = true
            },
            modifier = Modifier.fillMaxWidth() // // Tombol melebar penuh.
        ) {
            Text("Login") // // Teks di dalam tombol.
        }

        // --- 5. DIALOG (POP-UP) ---
        // // Kondisional Rendering: Dialog ini HANYA digambar/muncul jika 'state.showDialog' bernilai true.
        if (state.showDialog) {
            AlertDialog(
                onDismissRequest = {
                    // // Aksi jika user klik di luar dialog (untuk menutup).
                    state.showDialog = false
                },
                title = {
                    Text("User Information") // // Judul Dialog.
                },
                text = {
                    // // Isi Dialog (bisa layout apa saja, di sini pakai Column).
                    Column {
                        Text("Email: ${state.email}")
                        Text("Password: ${state.password}")
                    }
                },
                confirmButton = {
                    // // Tombol OK di dalam Dialog.
                    Button(
                        onClick = {
                            // // Saat OK diklik, ubah showDialog jadi false (Dialog hilang).
                            state.showDialog = false
                        }
                    ) {
                        Text("OK")
                    }
                }
            )
        }
    }
}