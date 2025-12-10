package me.sergidalmau.customcomponent

import android.content.Context
import android.graphics.PorterDuff
import android.text.Editable
import android.text.InputFilter
import android.text.TextWatcher
import android.util.AttributeSet
import android.view.View
import android.widget.EditText
import android.widget.RelativeLayout
import android.widget.TextView
import androidx.core.content.ContextCompat
import java.util.regex.Pattern

class DNIValidatorView(context: Context, attrs: AttributeSet) : RelativeLayout(context, attrs),
    TextWatcher {

    var successColor: Int
    var errorColor: Int

    lateinit var etDNI: EditText
    lateinit var tvErrorDNI: TextView

    init {
        inflate(context, R.layout.dni_validator, this)

        tvErrorDNI = findViewById<TextView>(R.id.tvErrorDNI)
        etDNI = findViewById<EditText>(R.id.etDNI)

        val attributes = context.obtainStyledAttributes(attrs, R.styleable.MailValidator)
        tvErrorDNI.text = attributes.getString(R.styleable.MailValidator_textError)
        errorColor = attributes.getColor(R.styleable.MailValidator_underlineErrorColor, ContextCompat.getColor(context, R.color.colorAccent))
        successColor = attributes.getColor(R.styleable.MailValidator_underlineSuccessColor, ContextCompat.getColor(context, R.color.colorAccent))
        attributes.recycle()
        etDNI.addTextChangedListener(this)
        etDNI.filters += InputFilter.AllCaps()
    }

    override fun afterTextChanged(s: Editable?) {
    }

    override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {
    }

    override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {


        val pattern = Pattern.compile("^\\d{8}[A-Z]$")
        val matcher = pattern.matcher(s.toString())
        val valid = matcher.matches()

        if (valid) {
            tvErrorDNI.visibility = View.INVISIBLE
            etDNI.background.setTint(successColor)
        } else {
            tvErrorDNI.visibility = View.VISIBLE
            etDNI.background.setTint(errorColor)
        }
    }
}