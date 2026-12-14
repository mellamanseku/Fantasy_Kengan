package com.example.fantasy_kengan.data

import com.example.fantasy_kengan.model.Luchador
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.DocumentSnapshot
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await

/**
 * Acceso a la coleccion "combates" de Firestore.
 * Un snapshot listener permite recibir altas, bajas y cambios en tiempo real.
 * Las reglas de seguridad se configuran tambien en Firebase Console.
 */
class FirebaseRepository {
    private val db = FirebaseFirestore.getInstance()
    private val auth = FirebaseAuth.getInstance()
    private val combates = db.collection("combates")

    fun observarCombates(): Flow<List<Luchador>> = callbackFlow {
        val registro = combates.addSnapshotListener { snapshot, error ->
            if (error != null) {
                close(error)
                return@addSnapshotListener
            }
            val lista = snapshot?.documents?.mapNotNull { doc -> convertir(doc) } ?: emptyList()
            trySend(lista.sortedByDescending { it.fecha })
        }
        awaitClose { registro.remove() }
    }

    private fun convertir(doc: DocumentSnapshot): Luchador? {
        val nombre = doc.getString("nombre") ?: return null
        return Luchador(
            id = doc.id.hashCode(),
            firestoreId = doc.id,
            nombre = nombre,
            empresa = doc.getString("empresa").orEmpty(),
            estilos = (doc.get("estilos") as? List<*>)?.filterIsInstance<String>() ?: emptyList(),
            puntos = (doc.getLong("puntos") ?: 0L).toInt(),
            empresaRival = doc.getString("empresaRival").orEmpty(),
            fecha = doc.getString("fecha").orEmpty(),
            imagen = LuchadoresData.imagenDe(nombre),
            imagenUrl = doc.getString("imagenUrl").orEmpty(),
            ownerUid = doc.getString("ownerUid").orEmpty()
        )
    }

    private fun uid(): String = auth.currentUser?.uid
        ?: error("Debes iniciar sesion.")

    // El servidor decide el id. Solo guardamos campos de datos, no ids Android.
    suspend fun crear(l: Luchador) {
        combates.add(
            mapOf(
                "nombre" to l.nombre,
                "empresa" to l.empresa,
                "estilos" to l.estilos,
                "puntos" to l.puntos,
                "empresaRival" to l.empresaRival,
                "fecha" to l.fecha,
                "imagenUrl" to l.imagenUrl,
                "ownerUid" to uid()
            )
        ).await()
    }

    suspend fun borrar(ids: List<String>) {
        val usuario = uid()
        // Comprobacion en el cliente + reglas del servidor.
        ids.forEach { id ->
            val documento = combates.document(id)
            val actual = documento.get().await()
            require(actual.getString("ownerUid") == usuario) {
                "Solo puedes borrar tus registros."
            }
            documento.delete().await()
        }
    }

    suspend fun actualizar(l: Luchador) {
        val usuario = uid()
        val documento = combates.document(l.firestoreId)
        val actual = documento.get().await()
        require(actual.exists() && actual.getString("ownerUid") == usuario) {
            "Solo puedes editar tus registros."
        }
        documento.update(
            mapOf(
                "nombre" to l.nombre,
                "empresa" to l.empresa,
                "estilos" to l.estilos,
                "puntos" to l.puntos,
                "empresaRival" to l.empresaRival,
                "fecha" to l.fecha,
                "imagenUrl" to l.imagenUrl
            )
        ).await()
    }
}
