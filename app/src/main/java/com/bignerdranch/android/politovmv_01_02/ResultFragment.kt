package com.bignerdranch.android.politovmv_01_02

import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.fragment.app.Fragment

class ResultFragment : Fragment(R.layout.result_fragment) {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val tvResult=view.findViewById<TextView>(R.id.result)
        val resultTxt=arguments?.getString("Results") ?: "Ничего нет"
        tvResult.text=resultTxt
    }
}