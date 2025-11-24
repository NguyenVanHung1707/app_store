package com.example.app_store

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.tabs.TabLayout
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.example.app_store.adapter.SectionAdapter
import com.example.app_store.model.AppItem
import com.example.app_store.model.Section

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val sectionRecyclerView = findViewById<RecyclerView>(R.id.sectionRecyclerView)
        val tabLayout = findViewById<TabLayout>(R.id.tabLayout)
        val bottomNavigation = findViewById<BottomNavigationView>(R.id.bottomNavigation)
                // Setup tabs (static demo)
                listOf("For you", "Top charts", "Other devices", "Kids").forEach { title ->
                    tabLayout.addTab(tabLayout.newTab().setText(title))
                }

                tabLayout.addOnTabSelectedListener(object : TabLayout.OnTabSelectedListener {
                    override fun onTabSelected(tab: TabLayout.Tab) {
                        // In a real app you'd filter/update sections based on tab
                    }
                    override fun onTabUnselected(tab: TabLayout.Tab) {}
                    override fun onTabReselected(tab: TabLayout.Tab) {}
                })

                // Bottom navigation selection demo
                bottomNavigation.setOnItemSelectedListener { item ->
                    // Placeholder actions; could navigate different fragments
                    true // always consume
                }
                bottomNavigation.selectedItemId = R.id.nav_apps
        sectionRecyclerView.layoutManager = LinearLayoutManager(this)

        // Dummy data simulating Play Store style sections
        val sponsoredApps = listOf(
            AppItem(1, "Subway Surfers", "Action", 4.8, 150, imageUrl = "https://logos-world.net/wp-content/uploads/2022/05/Logo-Subway-Surfers.png"),
            AppItem(2, "Game 2", "Arcade", 4.7, 200, imageUrl = "https://tse3.mm.bing.net/th/id/OIP.eE32NCABI-OS3D-4IiP5vQHaEK?pid=ImgDet&w=474&h=266&rs=1&o=7&rm=3"),
            AppItem(3, "Game 3", "Adventure", 4.6, 180, imageUrl = "https://tse2.mm.bing.net/th/id/OIP.GCi698a2hncRvRo8PBTyigHaEK?pid=ImgDet&w=474&h=266&rs=1&o=7&rm=3"),
            AppItem(4, "Game 4", "Puzzle", 4.5, 210, imageUrl = "https://tse3.mm.bing.net/th/id/OIP.OVOP1ea-MKRkNVinYVGbzQHaEK?pid=ImgDet&w=474&h=266&rs=1&o=7&rm=3")
        )

        val recommendedApps = listOf(
            AppItem(5, "Another Recommended 1", "Tools", 4.4, 55, imageUrl = "https://tse3.mm.bing.net/th/id/OIP.eE32NCABI-OS3D-4IiP5vQHaEK?pid=ImgDet&w=474&h=266&rs=1&o=7&rm=3"),
            AppItem(6, "Another Recommended 2", "Entertainment", 4.5, 120, imageUrl = "https://tse2.mm.bing.net/th/id/OIP.GCi698a2hncRvRo8PBTyigHaEK?pid=ImgDet&w=474&h=266&rs=1&o=7&rm=3"),
            AppItem(7, "Another Recommended 3", "Music", 4.6, 95, imageUrl = "https://tse3.mm.bing.net/th/id/OIP.OVOP1ea-MKRkNVinYVGbzQHaEK?pid=ImgDet&w=474&h=266&rs=1&o=7&rm=3")
        )

        val sections = listOf(
            Section("Sponsored - Suggested for you", sponsoredApps),
            Section("Recommended for you", recommendedApps)
        )

        sectionRecyclerView.adapter = SectionAdapter(sections)
    }
}