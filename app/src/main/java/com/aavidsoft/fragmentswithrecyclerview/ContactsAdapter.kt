package com.aavidsoft.fragmentswithrecyclerview

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.FragmentManager
import androidx.recyclerview.widget.RecyclerView
import com.aavidsoft.fragmentswithrecyclerview.databinding.ContactViewBinding

class ContactsAdapter(
    private val contacts : ArrayList<Contact>
) : RecyclerView.Adapter<ContactsAdapter.ContactViewHolder>() {

    interface OnContactClickListener {
        fun onContactClick(view : View, contact: Contact, position: Int, contactsAdapter: ContactsAdapter)
    }
    var onContactClickListener : OnContactClickListener? = null

    inner class ContactViewHolder(view : View) : RecyclerView.ViewHolder(view) {
        val contactViewBinding = ContactViewBinding.bind(view)

        init {
            contactViewBinding.root.setOnClickListener {
                onContactClickListener?.onContactClick(
                    it, contacts[adapterPosition], adapterPosition, this@ContactsAdapter
                )
            }
        }

        init {
            /*contactViewBinding.root.setOnClickListener {
                val contactDetailsFragment = ContactDetailsFragment()
                val inputBundle = Bundle()
                inputBundle.putSerializable("contact", contacts[adapterPosition])
                contactDetailsFragment.arguments = inputBundle

                val fragmentTransaction = fragmentManager.beginTransaction()
                fragmentTransaction.add(R.id.mainContainer, contactDetailsFragment, null)
                fragmentTransaction.addToBackStack(null)
                fragmentTransaction.commit()
            }*/
        }
    }

    override fun getItemCount(): Int = contacts.size

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ContactViewHolder {
        Log.e("tag", "onCreateViewHolder")
        return ContactViewHolder(
            LayoutInflater.from(parent.context).inflate(R.layout.contact_view, null, false)
        )
    }

    override fun onBindViewHolder(holder: ContactViewHolder, position: Int) {
        Log.e("tag", "Position bound: $position")
        holder.contactViewBinding.imgContact.setImageResource(contacts[position].imageId!!)
        holder.contactViewBinding.txtContactName.text = contacts[position].name
    }

}