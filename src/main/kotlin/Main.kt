fun main() {
    val evidencia1 = Evidencia(
        id = 1,
        titulo = "Diagrama de clases",
        competencia = "Diseño de Software",
        fechaEntrega = "15/12/2026"
    )

    val evidencia2 = Evidencia(
        id = 2,
        titulo = "Prototipo en Figma",
        estado = EstadoEvidencia.EN_REVISION,
        fechaEntrega = "18/12/2026"
    )

    val evidencia3 = Evidencia(
        id = 3,
        titulo = "Base de datos relacional",
        competencia = "Persistencia de Datos",
        fechaEntrega = "20/12/2026"
    )

    val evidencia1Aprobada = evidencia1.copy(estado = EstadoEvidencia.APROBADA)

    println(evidencia1)
    println(evidencia2)
    println(evidencia3)
    println(evidencia1Aprobada)
    println(evidencia1 == evidencia1Aprobada)

    val listaEvidencias = listOf(evidencia1, evidencia2, evidencia3, evidencia1Aprobada)

    val pendientes = evidenciasPorEstado(listaEvidencias, EstadoEvidencia.PENDIENTE)
    println("Evidencias pendientes:")
    pendientes.forEach { println("- ${it.titulo} (${it.fechaEntrega})") }

    val resumen = resumen(listaEvidencias)
    println("\nResumen por estado:")
    resumen.forEach { (estado, cantidad) -> println("$estado: $cantidad") }

}

fun evidenciasPorEstado(lista: List<Evidencia>, estado: EstadoEvidencia): List<Evidencia>{
    return lista.filter{it.estado == estado}
}

fun resumen(lista: List<Evidencia>): Map<EstadoEvidencia, Int>{
    return lista.groupBy { it.estado }.mapValues { it.value.size }
}