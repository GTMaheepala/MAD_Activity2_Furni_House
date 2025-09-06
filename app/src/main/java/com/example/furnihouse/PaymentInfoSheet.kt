package com.example.furnihouse

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.TextView
import android.widget.Toast
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import com.google.android.material.button.MaterialButton

class PaymentInfoSheet : BottomSheetDialogFragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View = inflater.inflate(R.layout.activity_payment_info_sheet, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val va = requireArguments().getString(ARG_VA, "88624352039587162")
        val total = requireArguments().getString(ARG_TOTAL, "Rs.147,500.00")

        view.findViewById<TextView>(R.id.tvVaNumber).text = va
        view.findViewById<TextView>(R.id.tvTotalPayment).text = total

        view.findViewById<ImageButton>(R.id.btnCopyVa).setOnClickListener {
            copyToClipboard("Virtual Account", va)
            startActivity(Intent(requireContext(), DeliveryActivity::class.java))
            dismiss()
        }
        view.findViewById<ImageButton>(R.id.btnCopyTotal).setOnClickListener {
            copyToClipboard("Total Payment", total)
            startActivity(Intent(requireContext(), DeliveryActivity::class.java))
            dismiss()
        }
    }

    private fun copyToClipboard(label: String, value: String) {
        val cm = requireContext().getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
        cm.setPrimaryClip(ClipData.newPlainText(label, value))
        Toast.makeText(requireContext(), "Copied", Toast.LENGTH_SHORT).show()
    }

    companion object {
        private const val ARG_VA = "arg_va"
        private const val ARG_TOTAL = "arg_total"

        fun newInstance(virtualAccount: String, total: String) =
            PaymentInfoSheet().apply {
                arguments = Bundle().apply {
                    putString(ARG_VA, virtualAccount)
                    putString(ARG_TOTAL, total)
                }
            }
    }
}
