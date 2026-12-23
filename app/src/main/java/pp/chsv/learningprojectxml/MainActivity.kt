package pp.chsv.learningprojectxml

import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch
import pp.chsv.learningprojectxml.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
//    override fun onCreate(savedInstanceState: Bundle?) {
//        super.onCreate(savedInstanceState)
//        enableEdgeToEdge()
//        setContentView(R.layout.activity_main)
//        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
//            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
//            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
//            insets
//        }
//    }

//    lateinit var binding: ActivityMainBinding
//    override fun onCreate(savedInstanceState: Bundle?) {
//
//        super.onCreate(savedInstanceState)
//
//        binding = ActivityMainBinding.inflate(layoutInflater)
//
//        setContentView(binding.root)
//    }

    lateinit var binding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { view, insets ->
            val topInset = insets.getInsets(
                WindowInsetsCompat.Type.statusBars()
            ).top

            view.setPadding(16, topInset, 16, 16)

            insets
        }

        binding.buttonSearch.setOnClickListener {
            val messageID = binding.editTextMessageId.text.toString()

            lifecycleScope.launch {
                try {

                    val message = placeholderService.getPostByID(messageID)

                    binding.textViewUserId.text = message.userId.toString()
                    binding.textViewMessageId.text = message.id.toString()
                    binding.textViewTitle.text = message.title
                    binding.textViewBody.text = message.body

                    binding.constraintLayoutResult.visibility = View.VISIBLE
                    binding.constraintLayoutStatus.visibility = View.INVISIBLE

                } catch (e: Exception) {

                    binding.textViewStatus.text = "Сообщение не найдено"
                    binding.imageViewStatus.setImageResource(R.drawable.error_24px)
                    binding.constraintLayoutResult.visibility = View.INVISIBLE
                    binding.constraintLayoutStatus.visibility = View.VISIBLE

                }

            }

        }
    }

}