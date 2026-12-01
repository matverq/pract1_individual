package com.bignerdranch.android.politovmv_01_02

import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.Spinner
import android.widget.Toast
import androidx.fragment.app.Fragment


class InputFragment : Fragment(R.layout.input_fragment) {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val spinner =view.findViewById<Spinner>(R.id.change)
        val img=view.findViewById<ImageView>(R.id.image)
        val info = view.findViewById<EditText>(R.id.input)
        val btn=view.findViewById<Button>(R.id.btnDecimal)
        val changes= arrayOf("Выберите фигуру", "Круг", "Треугольник")
        val adapter=ArrayAdapter(requireContext(), android.R.layout.simple_spinner_item, changes)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinner.adapter=adapter

        spinner.onItemSelectedListener=object  : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(
                parent: AdapterView<*>?,
                view: View?,
                position: Int,
                id: Long
            ) {
                if(position==1) {
                    img.setImageResource(R.drawable.circle_2_removebg_preview)

                } else if(position==2) {
                    img.setImageResource(R.drawable.perim_treug2)
                }
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {
                btn.setOnClickListener {
                    val txt= info.text.toString().trim()
                    val chang=spinner.selectedItem.toString()
                    if(txt.isEmpty() || chang=="Выберите фигуру") {
                        Toast.makeText(requireContext(), "Необходимо выбрать фигуру и ввести данные", Toast.LENGTH_SHORT).show()
                        return@setOnClickListener
                    }
                    var res="";
                    if(chang=="Круг") {
                        val p=txt.toDoubleOrNull()
                        if(p!=null) {
                            val r=p/(2*Math.PI)
                            res="Радиус R= ${String.format("%.2f", r)}"
                        }
                    }
                    if(chang=="Треугольник") {
                        val parts=txt.split(" ")
                        if(parts.size==2) {
                            val a=parts[0].toDoubleOrNull()
                            val b=parts[1].toDoubleOrNull()
                            if(a!=null && b!= null) {
                                val p=2*a+b
                                res="Периметр P= ${String.format("%.2f", p)}"
                            }
                        }
                    }
                    if (res.isNotEmpty()) {
                        val resultFragment=ResultFragment()
                        val bundle=Bundle()
                        bundle.putString("results", res)
                        resultFragment.arguments=bundle
                        (activity as MainActivity).switchFragment(resultFragment)
                    }
                }

            }
        }
    }
}