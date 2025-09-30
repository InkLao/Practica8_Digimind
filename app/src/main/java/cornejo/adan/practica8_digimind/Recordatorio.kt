package cornejo.adan.practica8_digimind

import java.io.Serializable

data class Recordatorio (var dias: String,
                         var tiempo: String,
                         var nombre: String) : Serializable