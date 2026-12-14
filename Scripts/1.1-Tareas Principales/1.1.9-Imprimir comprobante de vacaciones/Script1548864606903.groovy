import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.testobject.SelectorMethod
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

WebUI.callTestCase(
    findTestCase('1.1-Tareas Principales/1.1.8-Mantenimiento de Vacaciones Reliquidar'),
    [:],
    FailureHandling.STOP_ON_FAILURE
)

TestObject celdaComprobante = new TestObject('Cédula del empleado para imprimir')
celdaComprobante.setSelectorMethod(SelectorMethod.XPATH)
celdaComprobante.setSelectorValue(
    SelectorMethod.XPATH,
    "//td[normalize-space(.)='80097770']"
)

WebUI.waitForElementClickable(celdaComprobante, 15, FailureHandling.STOP_ON_FAILURE)
WebUI.click(celdaComprobante)

WebUI.click(findTestObject('1-OBJECTS TAREAS PRINCIPALES/Modulo Tarea Compensacion/Imprimir comprobante de vacaciones/span_Imprimir'))

WebUI.click(findTestObject('1-OBJECTS TAREAS PRINCIPALES/Modulo Tarea Compensacion/Imprimir comprobante de vacaciones/input_Publicar_j_idt712tipo'))

WebUI.selectOptionByIndex(findTestObject('1-OBJECTS TAREAS PRINCIPALES/Modulo Tarea Compensacion/Imprimir comprobante de vacaciones/select_-- Seleccione --COMPROB'),
    '1')

WebUI.click(findTestObject('1-OBJECTS TAREAS PRINCIPALES/Modulo Tarea Compensacion/Imprimir comprobante de vacaciones/a_Publicar'))

String Alert = WebUI.getText(findTestObject('3-OBJECTS UTILIDADES/Alerta/Alerta'))

if (Alert == 'Los comprobantes han sido publicados') {
    WebUI.closeBrowser()
} else {
    WebUI.acceptAlert()
}