package com.example.furnihouse

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import com.google.android.material.button.MaterialButton

class CheckoutSummarySheet : BottomSheetDialogFragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View = inflater.inflate(R.layout.activity_checkout_summary_sheet, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {

        view.findViewById<TextView>(R.id.tvTotal).text =
            arguments?.getString(ARG_TOTAL) ?: "Rs.147,500.00"


        view.findViewById<MaterialButton>(R.id.btnCheckoutNow).setOnClickListener {

            val totalText = view.findViewById<TextView>(R.id.tvTotal).text.toString()


            PaymentInfoSheet
                .newInstance(virtualAccount = "88624352039587162", total = totalText)
                .show(parentFragmentManager, "payment_info")

            dismiss()
        }
    }

    companion object {
        private const val ARG_TOTAL = "total"

        fun newInstance(total: String = "Rs.147,500.00") =
            CheckoutSummarySheet().apply {
                arguments = Bundle().apply { putString(ARG_TOTAL, total) }
            }
    }
}
