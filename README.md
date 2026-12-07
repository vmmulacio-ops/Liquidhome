# Liquid Home — prototipo para TCL T6C / Android 12

Este es un **prototipo inicial** de launcher Android TV. Muestra las aplicaciones instaladas en un dock y permite abrirlas con el control remoto. No modifica ni elimina Google TV.

## Compilar desde el teléfono (sin PC)

1. Crea una cuenta gratuita en GitHub si no tienes una.
2. En el navegador del teléfono entra en github.com y crea un repositorio nuevo llamado `LiquidHome`.
3. Sube el contenido de este ZIP al repositorio, manteniendo las carpetas y archivos.
4. Abre la pestaña **Actions** del repositorio. Acepta habilitar GitHub Actions si te lo pide.
5. Ejecuta el flujo **Build Liquid Home APK** con **Run workflow**.
6. Cuando termine, abre la ejecución y descarga el artefacto `LiquidHome-debug-apk`.
7. Descomprime el artefacto en el teléfono y copia `app-debug.apk` al televisor mediante USB o una aplicación de envío de archivos.

## Instalar en el TCL

1. En el televisor habilita la instalación desde fuentes desconocidas para la aplicación que uses para abrir el APK.
2. Instala `app-debug.apk`.
3. Abre Liquid Home desde Aplicaciones para probarlo.
4. **No elijas todavía “Siempre” como aplicación de inicio.** Primero comprueba que el control funciona y que puedes volver a Google TV.

## Volver atrás

Como el prototipo no desinstala ni desactiva Google TV, puedes salir de Liquid Home con Atrás o abrir Ajustes > Aplicaciones > Liquid Home > Abrir. Si Android ofrece selector de aplicación de inicio, elige el launcher original o “Solo una vez”.

## Estado del prototipo

- Interfaz inicial oscura con paneles translúcidos.
- Detecta y muestra hasta ocho aplicaciones instaladas.
- Abre aplicaciones con OK / Enter.
- No incluye todavía ajustes visuales, ordenación de favoritos ni desenfoque real Liquid Glass.
- La lista y la compatibilidad de teclas deben probarse en el firmware concreto del TCL.
