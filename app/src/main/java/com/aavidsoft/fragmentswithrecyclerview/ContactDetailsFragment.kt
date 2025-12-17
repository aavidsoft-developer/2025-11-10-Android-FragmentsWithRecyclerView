package com.aavidsoft.fragmentswithrecyclerview

import android.os.Bundle
import android.util.Log
import android.view.KeyEvent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.aavidsoft.fragmentswithrecyclerview.databinding.ContactDetailsFragmentBinding

class ContactDetailsFragment : Fragment() {

    private lateinit var binding: ContactDetailsFragmentBinding
    private lateinit var contact: Contact

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = ContactDetailsFragmentBinding.inflate(inflater)
        binding.root.setOnClickListener {  }
        initViews()
        initListeners()

        return binding.root
    }

    private fun initListeners() {
        /*binding.root.isFocusableInTouchMode = true
        binding.root.requestFocus()

        binding.root.setOnKeyListener { _, keyCode, event ->
            Log.e("tag", "key event")

            if (keyCode == KeyEvent.KEYCODE_BACK && event.action == KeyEvent.ACTION_UP) {
                parentFragmentManager.beginTransaction()
                    .remove(this)
                    .commit()
                true   // consume BACK press
            } else {
                false  // let system handle other keys
            }
        }*/

    }

    private fun initViews() {
        contact = requireArguments().getSerializable("contact") as Contact
        binding.txtContactName.text = contact.name
    }
}