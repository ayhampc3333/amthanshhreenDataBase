package ps.com.supermarketmanagement

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import kotlinx.android.synthetic.main.activity_main.*

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        Bgoadd.setOnClickListener {
            var intent=Intent(this,AddActivity::class.java)
            startActivity(intent)
        }
        Bshow.setOnClickListener {
            var intent=Intent(this,ShowActivity::class.java)
            startActivity(intent)
        }
    }
}