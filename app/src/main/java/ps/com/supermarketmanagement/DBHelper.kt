package ps.com.supermarketmanagement

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DBHelper(context: Context):SQLiteOpenHelper(context, DBHelper.DataBase_Name,null,DBHelper.DataBase_Virsion) {
    override fun onCreate(p0: SQLiteDatabase?) {
        p0!!.execSQL(Create_DataBase)
    }

    override fun onUpgrade(p0: SQLiteDatabase?, p1: Int, p2: Int) {
        p0!!.execSQL("drop table if exists $DataBase_Table_Name ")
        onCreate(p0)
    }

    companion object{
        val id="id"
        val name="name"
        val price="price"
        val quantity="quantity"

        private val DataBase_Name="supermarket.db"
        private val DataBase_Table_Name="products"

        private val DataBase_Virsion=1
        private val Create_DataBase="CREATE TABLE $DataBase_Table_Name($id INTEGER PRIMARY KEY AUTOINCREMENT , $name TEXT NOT NULL , $price INTEGER , $quantity INTEGER);"
    }

    fun addproduct(product:ProductModel){
val p0=writableDatabase
val values=ContentValues()
values.put(name,product.name)
values.put(price,product.price)
values.put(quantity,product.quantity)
p0.insert(DataBase_Table_Name, null,values)
p0.close()
    }

    fun deleteproduct(product: ProductModel){
        val p0=writableDatabase
        p0.execSQL("delete from $DataBase_Table_Name where $id=\"${product.id}\";")
    }

    fun show():ArrayList<ProductModel>{
        var p0=writableDatabase
        var poSTR=ArrayList<ProductModel>()
        var query="select * from $DataBase_Table_Name where 1"
        val c=p0.rawQuery(query,null)
        poSTR= ArrayList(c.count)
        while (c.moveToNext()){
            var id=c.getInt(c.getColumnIndex(id))
            var name=c.getString(c.getColumnIndex(name))
            var price=c.getInt(c.getColumnIndex(price))
            var quantity=c.getInt(c.getColumnIndex(quantity))
            poSTR.add(ProductModel(id,name,price,quantity))
        }
        c.close()
        return poSTR
    }

}