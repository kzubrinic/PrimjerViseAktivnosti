package hr.unidu.kz.primjerviseaktivnosti

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import hr.unidu.kz.primjerviseaktivnosti.databinding.ActivityMainBinding
import hr.unidu.kz.primjerviseaktivnosti.databinding.ActivityNevracaBinding
import hr.unidu.kz.primjerviseaktivnosti.databinding.ActivityVracaBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private val start = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            binding.tekst.setText(result.data?.getStringExtra("PORUKA"))
        }
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.pozovi.setOnClickListener {
            val intent = Intent(this, NeVracaActivity::class.java).apply {
                putExtra("PORUKA", binding.tekst.text.toString())
            }
            startActivity(intent)

        }
        binding.pozoviPovrat.setOnClickListener {
            val intent = Intent(this, VracaActivity::class.java).apply {
                putExtra("PORUKA", binding.tekst.text.toString())
            }
            start.launch(intent)

        }

    }
}

class VracaActivity : AppCompatActivity() {
    private lateinit var binding: ActivityVracaBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityVracaBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.tekst.setText(intent.getStringExtra("PORUKA"))
        binding.vrati.setOnClickListener {
            val intent = Intent().apply {
                putExtra("PORUKA", binding.tekst.text.toString())
            }
            setResult(Activity.RESULT_OK, intent)
            finish()
        }
    }
}
class NeVracaActivity : AppCompatActivity() {
    private lateinit var binding: ActivityNevracaBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityNevracaBinding.inflate(layoutInflater)
        setContentView(binding.root)
        val x = intent.getStringExtra("PORUKA")
        Log.d("PORUKA", x.toString())
        Toast.makeText(this, x, Toast.LENGTH_SHORT).show()
        binding.tekst.setText(intent.getStringExtra("PORUKA"))

    }
}