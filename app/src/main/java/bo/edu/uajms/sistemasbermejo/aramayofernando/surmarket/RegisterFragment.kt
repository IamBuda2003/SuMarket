package bo.edu.uajms.sistemasbermejo.aramayofernando.surmarket

import android.os.Bundle
// La clase 'LayoutInflater' se importa de aquí.
// Se utiliza para "inflar" (crear) la vista del fragmento a partir de su archivo de diseño XML (R.layout.fragment_register).
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.fragment.app.Fragment


class RegisterFragment : Fragment() {

    // Declaración de las vistas
    private lateinit var et_username: EditText
    private lateinit var et_correo: EditText
    private lateinit var et_name: EditText
    private lateinit var et_number: EditText
    private lateinit var et_password: EditText
    private lateinit var BTNRegister: Button




    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?): View? {
        return inflater.inflate(R.layout.fragment_register, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        initializeViews(view)

        BTNRegister.setOnClickListener {
            if (validateFields()) {
                //Todos los campos son válidos.
                Toast.makeText(context, "Registro exitoso. ¡Validaciones completadas!", Toast.LENGTH_LONG).show()
            } else {
                //Los errores se muestran.
                Toast.makeText(context, "Revisa los campos marcados con error.", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun initializeViews(view: View) {
        et_username = view.findViewById(R.id.et_username)
        et_correo = view.findViewById(R.id.et_correo)
        et_password = view.findViewById(R.id.et_password)
        et_name = view.findViewById(R.id.et_name)
        et_number = view.findViewById(R.id.et_number)
        BTNRegister = view.findViewById(R.id.btn_register)
    }

    private fun validateFields(): Boolean {
        var isValid = true

        val username = et_username.text.toString().trim()
        val email = et_correo.text.toString().trim()
        val password = et_password.text.toString()
        val fullname = et_name.text.toString().trim()
        val phone = et_number.text.toString().trim()

        et_username.error = null; et_correo.error = null; et_password.error = null
        et_name.error = null; et_number.error = null

        if (username.isEmpty()) { et_username.error = "Campo obligatorio"; isValid = false }
        if (email.isEmpty()) { et_correo.error = "Campo obligatorio"; isValid = false }
        if (password.isEmpty()) { et_password.error = "Campo obligatorio"; isValid = false }
        if (fullname.isEmpty()) { et_name.error = "Campo obligatorio"; isValid = false }
        if (phone.isEmpty()) { et_number.error = "Campo obligatorio"; isValid = false }
        if (!isValid) return false


        // 1. Nombre de usuario: solo números, letras y guion bajo. No acepta espacios.
        val usernameRegex = "^[a-zA-Z0-9_]+\$".toRegex()
        if (!username.matches(usernameRegex)) {
            et_username.error = "Solo letras, números y guiones bajos (sin espacios)."; isValid = false
        }

        // 2. Correo: debe tener arroba.
        if (!email.contains("@")) {
            et_correo.error = "Debe contener el símbolo '@'."; isValid = false
        }

        // 3. Nombre completo: solo letras (y espacios).
        val fullnameRegex = "^[a-zA-ZáéíóúÁÉÍÓÚñÑ\\s]+\$".toRegex()
        if (!fullname.matches(fullnameRegex)) {
            et_name.error = "Solo se permiten letras y espacios."; isValid = false
        }

        // 4. Número de celular: solo números.
        val phoneRegex = "^[0-9]+\$".toRegex()
        if (!phone.matches(phoneRegex)) {
            et_number.error = "Solo se permiten números."; isValid = false
        }

        return isValid
    }
}