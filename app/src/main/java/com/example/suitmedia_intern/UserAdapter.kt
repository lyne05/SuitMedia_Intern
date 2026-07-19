package com.example.suitmedia_intern

import android.content.Context
import android.graphics.BitmapFactory
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.ImageView
import android.widget.TextView
import java.net.URL
import kotlin.concurrent.thread

class UserAdapter(private val context: Context, private val users: List<User>, private val onClick: (User) -> Unit) : BaseAdapter() {
    override fun getCount() = users.size
    override fun getItem(position: Int) = users[position]
    override fun getItemId(position: Int) = getItem(position).id.toLong()
    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val view = convertView ?: LayoutInflater.from(context).inflate(R.layout.item_user, parent, false)
        val user = getItem(position)
        view.findViewById<TextView>(R.id.userName).text = user.fullName
        view.findViewById<TextView>(R.id.userEmail).text = user.email
        val avatar = view.findViewById<ImageView>(R.id.avatar); avatar.setImageResource(R.drawable.avatar_placeholder); avatar.tag = user.avatar
        thread { try { val bitmap = URL(user.avatar).openStream().use { BitmapFactory.decodeStream(it) }; avatar.post { if (avatar.tag == user.avatar) avatar.setImageBitmap(bitmap) } } catch (_: Exception) { } }
        view.setOnClickListener { onClick(user) }
        return view
    }
}
