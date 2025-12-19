package com.aavidsoft.fragmentswithrecyclerview

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.aavidsoft.fragmentswithrecyclerview.databinding.AddContactFragmentBinding

class AddContactFragment :  Fragment(){

    private lateinit var binding: AddContactFragmentBinding

    interface OnContactAddedListener {
        fun onContactAdded(contact : Contact, addContactFragment: AddContactFragment)
    }
    var onContactAddedListener : OnContactAddedListener? = null

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = AddContactFragmentBinding.inflate(inflater)

        initListeners()

        return binding.root
    }

    private fun initListeners() {
        binding.btnSaveContact.setOnClickListener {
            onContactAddedListener?.onContactAdded(
                Contact(
                    binding.edtContactName.text.toString(),
                    binding.edtContactNumber.text.toString(),
                    binding.edtContactEmail.text.toString(),
                    R.mipmap.ic_launcher
                ),
                this@AddContactFragment
            )
        }
    }
}