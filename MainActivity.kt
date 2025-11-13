import android.R
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.EditText
import android.widget.Spinner
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    private var spinnerFrom: Spinner? = null
    private var spinnerTo: Spinner? = null
    private var editTextFrom: EditText? = null
    private var editTextTo: EditText? = null
    private val currencies =
        arrayOf<String?>("USD", "VND", "EUR", "GBP", "JPY", "CAD", "AUD", "CHF", "SEK", "NOK")
    private val rates =
        doubleArrayOf(1.0, 26201.0, 0.876, 1.299, 156.39, 1.418, 0.643, 0.810, 9.653, 10.264)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        spinnerFrom = findViewById<Spinner?>(R.id.spinnerFrom)
        spinnerTo = findViewById<Spinner?>(R.id.spinnerTo)
        editTextFrom = findViewById<EditText?>(R.id.editTextFrom)
        editTextTo = findViewById<EditText?>(R.id.editTextTo)

        val adapter = ArrayAdapter<String?>(this, R.layout.simple_spinner_item, currencies)
        adapter.setDropDownViewResource(R.layout.simple_spinner_dropdown_item)
        spinnerFrom!!.setAdapter(adapter)
        spinnerTo!!.setAdapter(adapter)

        // Mặc định chọn USD
        spinnerFrom!!.setSelection(0)
        spinnerTo!!.setSelection(0)

        // Listener cho Spinner
        spinnerFrom!!.setOnItemSelectedListener(object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(
                parent: AdapterView<*>?,
                view: View?,
                position: Int,
                id: Long
            ) {
                convertCurrency()
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {}
        })

        spinnerTo!!.setOnItemSelectedListener(object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(
                parent: AdapterView<*>?,
                view: View?,
                position: Int,
                id: Long
            ) {
                convertCurrency()
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {}
        })

        // TextWatcher cho EditText nguồn
        editTextFrom!!.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}

            override fun afterTextChanged(s: Editable?) {
                convertCurrency()
            }
        })
    }

    private fun convertCurrency() {
        val fromText = editTextFrom!!.getText().toString().trim { it <= ' ' }
        if (fromText.isEmpty()) {
            editTextTo!!.setText("")
            return
        }
        val amount = fromText.toDouble()
        val fromIndex = spinnerFrom!!.getSelectedItemPosition()
        val toIndex = spinnerTo!!.getSelectedItemPosition()
        val rateFrom = rates[fromIndex]
        val rateTo = rates[toIndex]
        val result = amount * (rateFrom / rateTo)
        editTextTo!!.setText(String.format("%.2f", result))
    }
}