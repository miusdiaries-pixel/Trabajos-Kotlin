enum class EstadoEvidencia {
    PENDIENTE,
    EN_REVISION,
    APROBADA
}

data class Evidencia(
    val id: Int,
    val titulo: String,
    val competencia: String? = null,
    val estado: EstadoEvidencia = EstadoEvidencia.PENDIENTE,
    val fechaEntrega: String
)
