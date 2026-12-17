import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
<<<<<<< HEAD
import org.openqa.selenium.Keys
=======
>>>>>>> 68a7e6d53a3915952745ddf99fa4ec601f173f3f

// 1. Despliega y enfoca el input del autocompletado en el header
WebUI.executeJavaScript('''
    var el = document.querySelector('#buscar_header input.ui-autocomplete-input');
    if (el) {
        el.style.display = 'inline-block';
        el.style.visibility = 'visible';
        el.style.width = '200px';
        el.focus();
    }
''', null)

<<<<<<< HEAD
// 2. Verifica si hay texto escrito, lo borra y escribe el nombre de la nueva tarea
TestObject inputBuscador = findTestObject('1-OBJECTS TAREAS PRINCIPALES/Modulo Tarea Listado Hojas de Vida/Crear Nueva Hoja de Vida/input_Listado Hojas De Vida_form_templatej_idt24_input')
WebUI.waitForElementClickable(inputBuscador, 15)

String valorActual = WebUI.getAttribute(inputBuscador, 'value')
if (valorActual != null && !valorActual.trim().isEmpty()) {
    WebUI.click(inputBuscador)
    WebUI.clearText(inputBuscador)
    // Refuerzo por si el componente o JS bloquea/ignora clearText
    WebUI.sendKeys(inputBuscador, Keys.chord(Keys.CONTROL, 'a'))
    WebUI.sendKeys(inputBuscador, Keys.chord(Keys.BACK_SPACE))
    WebUI.executeJavaScript('''
        var el = document.querySelector('#buscar_header input.ui-autocomplete-input');
        if (el && el.value !== '') {
            el.value = '';
            el.dispatchEvent(new Event('input', { bubbles: true }));
            el.dispatchEvent(new Event('change', { bubbles: true }));
        }
    ''', null)
}

=======
// 2. Escribe el nombre de la tarea recibido desde el Test Case padre
TestObject inputBuscador = findTestObject('1-OBJECTS TAREAS PRINCIPALES/Modulo Tarea Listado Hojas de Vida/Crear Nueva Hoja de Vida/input_Listado Hojas De Vida_form_templatej_idt24_input')
WebUI.waitForElementClickable(inputBuscador, 15)
>>>>>>> 68a7e6d53a3915952745ddf99fa4ec601f173f3f
WebUI.sendKeys(inputBuscador, nombreTarea)

// 3. Selecciona exactamente la opción que coincide con nombreTarea
TestObject opcionEspecifica = new TestObject('opcion_tarea_especifica')
opcionEspecifica.addProperty(
    'xpath',
    ConditionType.EQUALS,
    "//*[@id='form_template:j_idt27_panel']//li[normalize-space()='${nombreTarea}'] | //ul[contains(@class,'ui-autocomplete-items')]//*[self::span or self::li][normalize-space(text())='${nombreTarea}']"
)

WebUI.waitForElementClickable(opcionEspecifica, 15)
WebUI.click(opcionEspecifica)