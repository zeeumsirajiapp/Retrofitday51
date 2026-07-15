package com.example.retrofitday51

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.retrofitday51.databinding.FragmentHomeBinding
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response


class HomeFragment : Fragment() {


    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    private lateinit var adapter: ProductAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {

        _binding = FragmentHomeBinding.inflate(inflater, container, false)

        binding.recyclerView.layoutManager = LinearLayoutManager(requireContext())

        loadProducts()

        return binding.root
    }

    private fun loadProducts() {

        RetrofitInstance.api.getProducts().enqueue(object : Callback<List<Product>> {

            override fun onResponse(
                call: Call<List<Product>>, response: Response<List<Product>>
            ) {

                if (response.isSuccessful) {

                    val products = response.body() ?: emptyList()

                    adapter = ProductAdapter(products)

                    binding.recyclerView.adapter = adapter

                } else {

                    Toast.makeText(
                        requireContext(), "Failed", Toast.LENGTH_SHORT
                    ).show()
                }

            }

            override fun onFailure(
                call: Call<List<Product>>, t: Throwable
            ) {

                Toast.makeText(
                    requireContext(), t.message, Toast.LENGTH_SHORT
                ).show()

            }

        })

    }
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }


}