public class ArbolDecision {

    public static String evaluar(double asistencia, double promedio, boolean trabajosEntregados) {

        // Primera decisión: verificar asistencia
        // Si la asistencia es menor al 75%, el estudiante reprueba automáticamente
        if (asistencia < 75) {
            return "El estudiante ha reprobado por faltas";
        }

        // Segunda decisión: verificar promedio
        // Si el promedio es menor a 7, reprueba por bajo rendimiento académico
        if (promedio < 7) {
            return "El estudiante ha reprobado por bajo promedio";
        }

        // Tercera decisión: verificar entrega de trabajos
        // Si no entregó los trabajos, reprueba por incumplimiento
        if (!trabajosEntregados) {
            return "El estudiante ha reprobado por no entregar los trabajos";
        }

        // Si cumple todas las condiciones anteriores, el estudiante aprueba
        return "El estudiante ha APROBADO la materia";
    }
}
