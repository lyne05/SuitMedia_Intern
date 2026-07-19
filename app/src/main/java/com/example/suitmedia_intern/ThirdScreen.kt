package com.example.suitmedia_intern

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.AbsListView
import android.widget.ListView
import android.widget.ProgressBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL
import kotlin.concurrent.thread

class ThirdScreen : AppCompatActivity() {
    private val users = mutableListOf<User>(); private lateinit var adapter: UserAdapter; private lateinit var refresher: SwipeRefreshLayout; private lateinit var emptyView: TextView; private lateinit var loader: ProgressBar; private var page = 1; private var totalPages = 1; private var loading = false
    override fun onCreate(savedInstanceState: Bundle?) { super.onCreate(savedInstanceState); setContentView(R.layout.third_screen); adapter = UserAdapter(this, users) { user -> setResult(Activity.RESULT_OK, Intent().putExtra(EXTRA_SELECTED_NAME, user.fullName)); finish() }; refresher = findViewById(R.id.swipeRefresh); emptyView = findViewById(R.id.emptyText); loader = findViewById(R.id.loading); findViewById<ListView>(R.id.userList).apply { adapter = this@ThirdScreen.adapter; setOnScrollListener(object : AbsListView.OnScrollListener { override fun onScrollStateChanged(view: AbsListView?, scrollState: Int) = Unit; override fun onScroll(view: AbsListView?, first: Int, visible: Int, total: Int) { if (total > 0 && first + visible >= total && page < totalPages && !loading) loadUsers(page + 1) } }) }; refresher.setOnRefreshListener { page = 1; totalPages = 1; loadUsers(1, true) }; loadUsers(1) }
    private fun loadUsers(requestPage: Int, replace: Boolean = false) { if (loading) return; loading = true; if (!refresher.isRefreshing) loader.visibility = View.VISIBLE; thread { try { val connection = (URL("https://reqres.in/api/users?page=$requestPage&per_page=10").openConnection() as HttpURLConnection).apply { requestMethod = "GET"; setRequestProperty("x-api-key", BuildConfig.REQRES_API_KEY); connectTimeout = 12_000; readTimeout = 12_000 }; if (connection.responseCode !in 200..299) error("Unable to load users (${connection.responseCode})"); val root = JSONObject(connection.inputStream.bufferedReader().use { it.readText() }); val results = root.getJSONArray("data"); val newUsers = (0 until results.length()).map { index -> results.getJSONObject(index).let { User(it.getInt("id"), it.getString("first_name"), it.getString("last_name"), it.getString("email"), it.getString("avatar")) } }; runOnUiThread { if (replace || requestPage == 1) users.clear(); users.addAll(newUsers); page = requestPage; totalPages = root.optInt("total_pages", requestPage); adapter.notifyDataSetChanged(); emptyView.visibility = if (users.isEmpty()) View.VISIBLE else View.GONE } } catch (e: Exception) { runOnUiThread { emptyView.text = getString(R.string.user_load_error); emptyView.visibility = if (users.isEmpty()) View.VISIBLE else View.GONE } } finally { runOnUiThread { loading = false; loader.visibility = View.GONE; refresher.isRefreshing = false } } } }
    companion object { const val EXTRA_SELECTED_NAME = "extra_selected_name" }
}
