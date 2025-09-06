package com.example.furnihouse

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import com.google.android.material.bottomsheet.BottomSheetDialogFragment

class AddItemSheet : BottomSheetDialogFragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View = inflater.inflate(R.layout.activity_add_item_sheet, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {

        view.findViewById<View>(R.id.cardItem1).setOnClickListener {
            Toast.makeText(requireContext(), "Cabinet selected", Toast.LENGTH_SHORT).show()
            dismiss()
        }
        view.findViewById<View>(R.id.cardItem2).setOnClickListener {
            Toast.makeText(requireContext(), "Plant selected", Toast.LENGTH_SHORT).show()
            dismiss()
        }
        view.findViewById<View>(R.id.cardItem3).setOnClickListener {
            Toast.makeText(requireContext(), "Desk selected", Toast.LENGTH_SHORT).show()
            dismiss()
        }
    }
}
