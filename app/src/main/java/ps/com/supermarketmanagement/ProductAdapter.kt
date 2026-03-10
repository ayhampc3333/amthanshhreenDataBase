package ps.com.supermarketmanagement

import android.content.Context
import android.content.DialogInterface
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import androidx.appcompat.app.AlertDialog
import kotlinx.android.synthetic.main.item_layout.view.*

class ProductAdapter(context: Context,private val objects:ArrayList<ProductModel>) :
    ArrayAdapter<ProductModel>(context,R.layout.item_layout , objects) {
    lateinit var mydb:DBHelper
    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        var l:LayoutInflater=LayoutInflater.from(context)
        var coustom:View=l.inflate(R.layout.item_layout,parent,false)
        val posi=getItem(position)
        coustom.textitem.text= posi!!.name
        mydb= DBHelper(context)
        coustom.imgdelete.setOnClickListener {
            var bulid=AlertDialog.Builder(context)
            bulid.setTitle("عملية الحدف")
            bulid.setMessage("هل تريد ان تحدف هاد المنتج ${posi!!.name}")
            bulid.setPositiveButton("موافق"){_:DialogInterface,_:Int->
                objects.removeAt(position)
                mydb.deleteproduct(ProductModel(posi.id))
                notifyDataSetChanged()
            }
            bulid.setNegativeButton("الغاء"){_:DialogInterface,_:Int->

            }
var dialog=bulid.create()
            dialog.show()
        }










        coustom.imginfo.setOnClickListener {
            var intent=Intent(context,informationsActivity::class.java)
            intent.putExtra("id",(posi.id).toString())
            intent.putExtra("name",(posi.name).toString())
            intent.putExtra("price",(posi.price).toString())
            intent.putExtra("q",(posi.quantity).toString())
            context.startActivity(intent)
        }






        return coustom
    }
}