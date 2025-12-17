package com.aavidsoft.fragmentswithrecyclerview

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.aavidsoft.fragmentswithrecyclerview.databinding.ContactsFragmentBinding


class ContactsFragment : Fragment() {

    private lateinit var binding: ContactsFragmentBinding
    private val contacts = ArrayList<Contact>()
    private lateinit var contactsAdapter: ContactsAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = ContactsFragmentBinding.inflate(inflater)
        initData()
        init()
        return binding.root
    }

    private fun initData() {
        contacts.add(Contact("Vishal", "1234", "vishal@bitcode.in", R.mipmap.ic_launcher))
        contacts.add(Contact("Vishal", "1234", "vishal@bitcode.in", R.mipmap.ic_launcher))
        contacts.add(Contact("Amit", "9876", "amit.sharma@gmail.com", R.mipmap.ic_launcher))
        contacts.add(Contact("Priya", "4567", "priya.patel@yahoo.com", R.mipmap.ic_launcher))
        contacts.add(Contact("Rohit", "1122", "rohit.verma@outlook.com", R.mipmap.ic_launcher))
        contacts.add(Contact("Sneha", "7788", "sneha.kulkarni@gmail.com", R.mipmap.ic_launcher))
        contacts.add(Contact("Rahul", "3344", "rahul.mehta@bitcode.in", R.mipmap.ic_launcher))
        contacts.add(Contact("Neha", "5566", "neha.iyer@gmail.com", R.mipmap.ic_launcher))
        contacts.add(Contact("Sanjay", "9900", "sanjay.patil@yahoo.com", R.mipmap.ic_launcher))
        contacts.add(Contact("Anita", "2211", "anita.desai@outlook.com", R.mipmap.ic_launcher))
        contacts.add(Contact("Karan", "6677", "karan.malhotra@gmail.com", R.mipmap.ic_launcher))
        contacts.add(Contact("Vishal", "1234", "vishal@bitcode.in", R.mipmap.ic_launcher))
        contacts.add(Contact("Vishal", "1234", "vishal@bitcode.in", R.mipmap.ic_launcher))
        contacts.add(Contact("Amit", "9876", "amit.sharma@gmail.com", R.mipmap.ic_launcher))
        contacts.add(Contact("Priya", "4567", "priya.patel@yahoo.com", R.mipmap.ic_launcher))
        contacts.add(Contact("Rohit", "1122", "rohit.verma@outlook.com", R.mipmap.ic_launcher))
        contacts.add(Contact("Sneha", "7788", "sneha.kulkarni@gmail.com", R.mipmap.ic_launcher))
        contacts.add(Contact("Rahul", "3344", "rahul.mehta@bitcode.in", R.mipmap.ic_launcher))
        contacts.add(Contact("Neha", "5566", "neha.iyer@gmail.com", R.mipmap.ic_launcher))
        contacts.add(Contact("Sanjay", "9900", "sanjay.patil@yahoo.com", R.mipmap.ic_launcher))
        contacts.add(Contact("Anita", "2211", "anita.desai@outlook.com", R.mipmap.ic_launcher))
        contacts.add(Contact("Karan", "6677", "karan.malhotra@gmail.com", R.mipmap.ic_launcher))
    }

    private fun init() {
        binding.recyclerContacts.layoutManager = LinearLayoutManager(context, LinearLayoutManager.VERTICAL, false)
        contactsAdapter = ContactsAdapter(contacts)
        binding.recyclerContacts.adapter = contactsAdapter

        contactsAdapter.onContactClickListener = MyOnContactClickListener()
    }

    private inner class MyOnContactClickListener : ContactsAdapter.OnContactClickListener {
        override fun onContactClick(
            view: View,
            contact: Contact,
            position: Int,
            contactsAdapter: ContactsAdapter
        ) {

            contacts.removeAt(position)
            contactsAdapter.notifyItemRemoved(position)


            /*val contactDetailsFragment = ContactDetailsFragment()
            val inputBundle = Bundle()
            inputBundle.putSerializable("contact", contacts[position])
            contactDetailsFragment.arguments = inputBundle

            val fragmentTransaction = parentFragmentManager.beginTransaction()
            fragmentTransaction.add(R.id.mainContainer, contactDetailsFragment, null)
            fragmentTransaction.addToBackStack(null)
            fragmentTransaction.commit()*/
        }
    }
}