package bo.edu.uajms.sistemasbermejo.aramayofernando.surmarket

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast

//import androidx.compose.ui.util.fastCbrt


class FragmentLogin : Fragment() {

    //VARIABLES DE LOS CONTROLES
    private lateinit var et_username: EditText
    private lateinit var et_password: EditText
    private lateinit var TXVPasswordRecover: TextView
    private lateinit var BTNLogin: Button
    private lateinit var BTNRegister: Button




    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?,
                              savedInstanceState: Bundle?): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_login, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        initializeViews(view)
        configureEvents(view)
    }



    private fun initializeViews(view: View) {
        et_username=view.findViewById(R.id.et_username)
        et_password=view.findViewById(R.id.et_password)
        TXVPasswordRecover=view.findViewById(R.id.tv_forgot_password)
        BTNLogin= view.findViewById(R.id.btn_login)
        BTNRegister= view.findViewById(R.id.btn_register)

    }

    private fun configureEvents(view: View?) {
        TXVPasswordRecover.setOnClickListener {

        }
        BTNLogin.setOnClickListener {
            initSession()
        }

        BTNRegister.setOnClickListener {

        }

    }

    private fun initSession() {
        var us=et_username.text.toString()
        var pw=et_password.text.toString()

        if (!ValidateCredentials(us,pw)){
            Toast.makeText(context,R.string.validationError, Toast.LENGTH_LONG).show()
        }

        else if (verifyCredentials(us,pw)){
            Toast.makeText(context,R.string.welcome, Toast.LENGTH_LONG).show()

        }

        else{

            Toast.makeText(context,R.string.errorUserPass, Toast.LENGTH_LONG).show()

        }
    }

    private fun verifyCredentials(us: String, pw: String): Boolean {



        return us=="admin" && pw=="123456"
    }

    private fun ValidateCredentials(us: String, pw: String): Boolean {
        var isCorrect=true

        if (us.isEmpty()){
            et_username.error=R.string.userError.toString()
            isCorrect=false
        }

        if (pw.isEmpty()){
            et_password.error=R.string.passError.toString()
            isCorrect=false
        }


        return isCorrect
    }


}