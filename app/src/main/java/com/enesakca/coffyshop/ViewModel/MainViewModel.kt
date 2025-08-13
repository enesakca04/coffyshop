package com.enesakca.coffyshop.ViewModel

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import com.enesakca.coffyshop.Domain.BannerModel
import com.enesakca.coffyshop.Domain.CategoryModel
import com.enesakca.coffyshop.Domain.ItemsModel
import com.enesakca.coffyshop.Repository.MainRepository

class MainViewModel : ViewModel() {
    private val repository = MainRepository()
    fun loadBanner(): LiveData<MutableList<BannerModel>>{
        return repository.loadBanner()
    }
    fun loadCategory() : LiveData<MutableList<CategoryModel>>{
        return repository.loadCategory()
    }

    fun loadPopular(): LiveData<MutableList<ItemsModel>>{
        return repository.loadPopular()
    }
    fun loadItems(categoryId: String): LiveData<MutableList<ItemsModel>>{
        return repository.loadItemCategory(categoryId)
    }
}