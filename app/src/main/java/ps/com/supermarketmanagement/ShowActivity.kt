package ps.com.supermarketmanagement

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import kotlinx.android.synthetic.main.activity_show.*

class ShowActivity : AppCompatActivity() {
    lateinit var mydb:DBHelper
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_show)
        mydb= DBHelper(this)
        printdata()
    }
    fun printdata(){
        var adapter=ProductAdapter(this,mydb.show())
        grid.adapter=adapter
    }
}