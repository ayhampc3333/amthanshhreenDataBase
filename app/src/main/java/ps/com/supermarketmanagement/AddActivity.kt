package ps.com.supermarketmanagement

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import kotlinx.android.synthetic.main.activity_add.*

class AddActivity : AppCompatActivity() {
    lateinit var mydb:DBHelper
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add)
        mydb= DBHelper(this)
        Bback.setOnClickListener {
            var intent= Intent(this,MainActivity::class.java)
            startActivity(intent)
        }
    }
    fun add(view: View){
        var name=textname.text.toString()
        var price=textprice.text.toString().toInt()
        var q=textQ.text.toString().toInt()
        mydb.addproduct(ProductModel(null,name,price,q))
        textname.text.clear()
        textQ.text.clear()
        textprice.text.clear()
    }
}