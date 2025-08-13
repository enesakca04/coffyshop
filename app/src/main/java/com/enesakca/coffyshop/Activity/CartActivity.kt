package com.enesakca.coffyshop.Activity

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.enesakca.coffyshop.Adapter.CartAdapter
import com.enesakca.coffyshop.Helper.ChangeNumberItemsListener
import com.enesakca.coffyshop.Helper.ManagmentCart
import com.enesakca.coffyshop.R
import com.enesakca.coffyshop.databinding.ActivityCartBinding
import com.enesakca.coffyshop.databinding.ViewholderCartBinding

class CartActivity : AppCompatActivity() {
    lateinit var binding: ActivityCartBinding
    lateinit var managmentCart: ManagmentCart
    private var tax : Double = 0.0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityCartBinding.inflate(layoutInflater)
        setContentView(binding.root)

        managmentCart = ManagmentCart(this)
        calculaterCart()
        setVariable()
        initCartList()

    }

    private fun initCartList() {
        binding.apply {
            listView.layoutManager = LinearLayoutManager(this@CartActivity, LinearLayoutManager.VERTICAL,false)
            listView.adapter = CartAdapter(managmentCart.getListCart(),this@CartActivity,object :
                ChangeNumberItemsListener{
                override fun onChanged() {
                    calculaterCart()
                }
            })
        }
    }

    private fun setVariable() {
        binding.backBtn.setOnClickListener { finish() }

    }

    private fun calculaterCart() {
        val percentTax = 0.02
        val delivery = 15
        tax = ((managmentCart.getTotalFee()*percentTax)*100)/100.0
        val total = ((managmentCart.getTotalFee()+tax+delivery)*100)/100.0
        val itemTotal = (managmentCart.getTotalFee()*100)/100

        binding.apply {
            totalFeeTxt.text = "$$itemTotal"
            totalTaxTxt.text = "$$tax"
            deliveryTxt.text = "$$delivery"
            totalTxt.text = "$$total"

        }
    }
}