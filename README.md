# Resumen
Este proyecto consiste en una aplicación de consola en Java diseñada para realizar análisis de texto plano. El objetivo principal del ejercicio es aprender a escanear un archivo de texto de forma secuencial utilizando un búfer de lectura (BufferedReader), identificando y contabilizando la presencia de una palabra clave específica a lo largo del documento.

## Características
Lectura Secuencial Eficiente: Implementa BufferedReader y su método .readLine() para cargar el archivo línea por línea, evitando saturar la memoria RAM si se procesan archivos de gran volumen.

Evaluación de Subcadenas: Utiliza el método .contains() de la clase String para verificar la existencia de la palabra clave dentro de cada bloque de texto recuperado.

Persistencia Segura (try-with-resources): Garantiza la liberación y el cierre del descriptor del archivo en el sistema operativo de forma automática, previniendo bloqueos del fichero (file locks).

Gestión de Errores I/O: Envuelve el proceso en un bloque try-catch para interceptar problemas comunes como la ausencia del archivo objetivo (FileNotFoundException).
