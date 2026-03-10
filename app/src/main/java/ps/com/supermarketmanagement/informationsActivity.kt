package ps.com.supermarketmanagement

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import kotlinx.android.synthetic.main.activity_informations.*

class informationsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_informations)
        Binfoback.setOnClickListener {
            var intent= Intent(this,ShowActivity::class.java)
            startActivity(intent)
        }
        var name=intent.getStringExtra("name")
        var id=intent.getStringExtra("id")
        var price=intent.getStringExtra("price")
        var q=intent.getStringExtra("q")

        textinfoname.text="اسم الصنف : $name"
        textinfonum.text="رقم الصنف : $id"
        textinfoprice.text="سعر الصنف : $price"
        textinfoq.text="كمية الصنف : $q"


    }
}