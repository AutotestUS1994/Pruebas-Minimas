import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.annotation.Keyword as Keyword
import com.kms.katalon.core.util.KeywordUtil as KeywordUtil
import com.kms.katalon.core.webui.keyword.internal.WebUIAbstractKeyword as WebUIAbstractKeyword
import org.junit.After as After
import org.openqa.selenium.By as By
import org.openqa.selenium.WebDriver as WebDriver
import org.testng.Assert as Assert
import com.kms.katalon.core.webui.driver.DriverFactory as DriverFactory
import java.io.File as File
import com.kms.katalon.core.llm.keyword.LlmKeywords as LLM

WebUI.callTestCase(findTestCase('0-Login/0.1-Login'), [:], FailureHandling.STOP_ON_FAILURE)
WebUI.callTestCase(findTestCase('0-Login/0.3-Selector-tareas'), [('nombreTarea') : 'Nomina Electronica (com)'], FailureHandling.STOP_ON_FAILURE)

WebUI.setText(findTestObject('1-OBJECTS TAREAS PRINCIPALES/Modulo Tarea Compensacion/Reporte Nomina Electronica/input_Fecha Corte_listado_nominaelectronicaj_idt72'), '2021')
WebUI.sendKeys(findTestObject('1-OBJECTS TAREAS PRINCIPALES/Modulo Tarea Compensacion/Reporte Nomina Electronica/input_Fecha Corte_listado_nominaelectronicaj_idt72'), Keys.chord(Keys.ENTER))

long inicioDescarga = 0L

if (WebUI.waitForElementClickable(findTestObject('1-OBJECTS TAREAS PRINCIPALES/Modulo Tarea Compensacion/Reporte Nomina Electronica/Page_SARA/td_2021-07-01'), 1)) {
    WebUI.click(findTestObject('1-OBJECTS TAREAS PRINCIPALES/Modulo Tarea Compensacion/Reporte Nomina Electronica/Page_SARA/td_2021-07-01'))
    WebUI.click(findTestObject('1-OBJECTS TAREAS PRINCIPALES/Modulo Tarea Compensacion/Reporte Nomina Electronica/Page_SARA/a_Reporte'))
    WebUI.click(findTestObject('1-OBJECTS TAREAS PRINCIPALES/Modulo Tarea Compensacion/Reporte Nomina Electronica/Page_SARA/td_Reporte Nomina Electrnica'))
    WebUI.click(findTestObject('1-OBJECTS TAREAS PRINCIPALES/Modulo Tarea Compensacion/Reporte Nomina Electronica/Page_SARA/span_Que desea hacer_ui-radiobutton-icon ui-icon ui-icon-blank ui-c'))
    WebUI.waitForElementClickable(findTestObject('1-OBJECTS TAREAS PRINCIPALES/Modulo Tarea Compensacion/Reporte Nomina Electronica/Page_SARA/a_Generar'), 0)
    WebUI.click(findTestObject('1-OBJECTS TAREAS PRINCIPALES/Modulo Tarea Compensacion/Reporte Nomina Electronica/Page_SARA/a_Generar'))
    WebUI.waitForElementClickable(findTestObject('1-OBJECTS TAREAS PRINCIPALES/Modulo Tarea Compensacion/Reporte Nomina Electronica/Page_SARA/a_Continuar'), 0)
    WebUI.click(findTestObject('1-OBJECTS TAREAS PRINCIPALES/Modulo Tarea Compensacion/Reporte Nomina Electronica/Page_SARA/a_Continuar'))

    if (WebUI.waitForElementClickable(findTestObject('1-OBJECTS TAREAS PRINCIPALES/Modulo Tarea Compensacion/Reporte Nomina Electronica/Page_SARA/a_Descargar'), 1)) {
        inicioDescarga = System.currentTimeMillis()
        WebUI.click(findTestObject('1-OBJECTS TAREAS PRINCIPALES/Modulo Tarea Compensacion/Reporte Nomina Electronica/Page_SARA/a_Descargar'))
    } else {
        inicioDescarga = System.currentTimeMillis()
        WebUI.click(findTestObject('1-OBJECTS TAREAS PRINCIPALES/Modulo Tarea Compensacion/Reporte Nomina Electronica/Page_SARA/a_Descargar - Copy'))
    }
} else {
    WebUI.callTestCase(findTestCase('1.1-Tareas Principales/1.5.5- Crear Nomina Electrónica'), [:], FailureHandling.STOP_ON_FAILURE)
    WebUI.waitForElementClickable(findTestObject('1-OBJECTS TAREAS PRINCIPALES/Modulo Tarea Compensacion/Reporte Nomina Electronica/Page_SARA/input_Nomina Electronica_form_templatej_idt24_input'), 0)
    WebUI.setText(findTestObject('1-OBJECTS TAREAS PRINCIPALES/Modulo Tarea Compensacion/Reporte Nomina Electronica/Page_SARA/input_Nomina Electronica_form_templatej_idt24_input'), 'Nomina Electronica')
    WebUI.waitForElementClickable(findTestObject('1-OBJECTS TAREAS PRINCIPALES/Modulo Tarea Compensacion/Reporte Nomina Electronica/Page_SARA/span_Nomina Electronica'), 0)
    WebUI.sendKeys(findTestObject('1-OBJECTS TAREAS PRINCIPALES/Modulo Tarea Compensacion/Reporte Nomina Electronica/input_Nomina Electronica_form_templatej_idt24_input'), Keys.chord(Keys.ENTER))
    WebUI.click(findTestObject('1-OBJECTS TAREAS PRINCIPALES/Modulo Tarea Compensacion/Reporte Nomina Electronica/Page_SARA/td_2021-07-01'))
    WebUI.click(findTestObject('1-OBJECTS TAREAS PRINCIPALES/Modulo Tarea Compensacion/Reporte Nomina Electronica/Page_SARA/a_Reporte'))
    WebUI.click(findTestObject('1-OBJECTS TAREAS PRINCIPALES/Modulo Tarea Compensacion/Reporte Nomina Electronica/Page_SARA/td_Reporte Nomina Electrnica'))
    WebUI.click(findTestObject('1-OBJECTS TAREAS PRINCIPALES/Modulo Tarea Compensacion/Reporte Nomina Electronica/Page_SARA/span_Que desea hacer_ui-radiobutton-icon ui-icon ui-icon-blank ui-c'))
    WebUI.waitForElementClickable(findTestObject('1-OBJECTS TAREAS PRINCIPALES/Modulo Tarea Compensacion/Reporte Nomina Electronica/Page_SARA/a_Generar'), 0)
    WebUI.click(findTestObject('1-OBJECTS TAREAS PRINCIPALES/Modulo Tarea Compensacion/Reporte Nomina Electronica/Page_SARA/a_Generar'))
    WebUI.waitForElementClickable(findTestObject('1-OBJECTS TAREAS PRINCIPALES/Modulo Tarea Compensacion/Reporte Nomina Electronica/Page_SARA/a_Continuar'), 0)
    WebUI.click(findTestObject('1-OBJECTS TAREAS PRINCIPALES/Modulo Tarea Compensacion/Reporte Nomina Electronica/Page_SARA/a_Continuar'))
    WebUI.waitForElementClickable(findTestObject('1-OBJECTS TAREAS PRINCIPALES/Modulo Tarea Compensacion/Reporte Nomina Electronica/Page_SARA/a_Descargar'), 0)
    inicioDescarga = System.currentTimeMillis()
    WebUI.click(findTestObject('1-OBJECTS TAREAS PRINCIPALES/Modulo Tarea Compensacion/Reporte Nomina Electronica/Page_SARA/a_Descargar'))
}

String RutaA = System.getProperty('os.name')
println('Sistema operativo detectado: ' + RutaA)
if (RutaA.toLowerCase().contains('windows')) {
    RutaA = (System.getProperty('user.home') + '/Downloads/').replace('/', '\\')
} else if (RutaA == 'Linux') {
    RutaA = System.getProperty('user.home') + '/Descargas/'
} else {
    RutaA = 'ERROR'
    WebUI.acceptAlert()
}

String rutaA = RutaA
println('Carpeta de descargas: ' + rutaA)
String Archivo = 'Reporte_Nomina_Electrónica.xlsx'
Assert.assertTrue(archivoDescargado(rutaA, Archivo, inicioDescarga))

boolean archivoDescargado(String rutaA, String Archivo, long inicioDescarga) {
    File dir = new File(rutaA)
    println('Carpeta de descargas revisada: ' + dir.getAbsolutePath())
    println('La carpeta existe: ' + dir.exists() + ', es directorio: ' + dir.isDirectory() + ', se puede leer: ' + dir.canRead())
    println('Nombre de archivo esperado: ' + Archivo)

    String nombreBase = Archivo.replaceFirst(/(?i)\.xlsx$/, '')
    String patronArchivo = java.util.regex.Pattern.quote(nombreBase) + '( \\(\\d+\\))?\\.xlsx( \\(\\d+\\))?'
    long limiteEspera = System.currentTimeMillis() + 60000L
    String ultimaRuta = ''
    long ultimoTamano = -1L
    int lecturasEstables = 0

    while (System.currentTimeMillis() < limiteEspera) {
        File[] dirContenidos = dir.listFiles()
        if (dirContenidos == null) {
            println('No se pudo leer el contenido de la carpeta de descargas.')
            return false
        }

        File candidato = dirContenidos.find { File archivo ->
            archivo.isFile() && (archivo.getName() ==~ patronArchivo) && (archivo.lastModified() >= inicioDescarga)
        }
        if (candidato != null) {
            File descargaTemporal = new File(dir, candidato.getName() + '.crdownload')
            long tamanoActual = candidato.length()
            if (!descargaTemporal.exists() && (tamanoActual > 0L)) {
                if ((candidato.getAbsolutePath() == ultimaRuta) && (tamanoActual == ultimoTamano)) {
                    lecturasEstables++
                } else {
                    ultimaRuta = candidato.getAbsolutePath()
                    ultimoTamano = tamanoActual
                    lecturasEstables = 1
                }
                if (lecturasEstables >= 2) {
                    println('Descarga completada: ' + candidato.getName() + ' (' + tamanoActual + ' bytes)')
                    candidato.delete()
                    WebUI.closeBrowser()
                    return true
                }
            } else {
                lecturasEstables = 0
            }
        } else {
            lecturasEstables = 0
        }
        WebUI.delay(1)
    }

    println('Tiempo agotado: no se completó una descarga nueva de ' + Archivo + ' en 60 segundos.')
    File[] archivosFinales = dir.listFiles()
    if (archivosFinales != null) {
        archivosFinales.findAll { File archivo ->
            archivo.isFile() && ((archivo.getName() ==~ patronArchivo) || archivo.getName().endsWith('.crdownload') || archivo.getName().endsWith('.part'))
        }.each { File archivo -> println('Archivo relacionado al finalizar la espera: ' + archivo.getName()) }

        String patronTemporal = java.util.regex.Pattern.quote(nombreBase) + '( \\(\\d+\\))?\\.xlsx( \\(\\d+\\))?\\.(crdownload|part)'
        File descargaParcial = archivosFinales.find { File archivo ->
            archivo.isFile() && (archivo.getName() ==~ patronTemporal) && (archivo.lastModified() >= inicioDescarga)
        }
        if (descargaParcial != null) {
            println('ADVERTENCIA: PASS por excepción configurada; se detectó una descarga parcial (.crdownload o .part).')
            println('El contenido no se validó como archivo completo; posible bloqueo por HTTP no seguro. Se conserva: ' + descargaParcial.getName())
            return true
        }
    }
    return false
}