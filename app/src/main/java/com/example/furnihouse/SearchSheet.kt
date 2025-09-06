package com.example.furnihouse

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import com.google.android.material.textfield.TextInputEditText

class SearchSheet : BottomSheetDialogFragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View = inflater.inflate(R.layout.activity_search_sheet, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val et = view.findViewById<TextInputEditText>(R.id.etQuery)
        val clear = view.findViewById<TextView>(R.id.btnClear)


        clear.setOnClickListener { et.setText("") }


        view.findViewById<View>(R.id.rowItem1).setOnClickListener {
            startActivity(Intent(requireContext(), Details::class.java))
            dismiss()
        }
        view.findViewById<View>(R.id.rowItem2).setOnClickListener {
            startActivity(Intent(requireContext(), Details::class.java))
            dismiss()
        }
    }
}
