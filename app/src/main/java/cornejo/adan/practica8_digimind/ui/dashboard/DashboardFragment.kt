package cornejo.adan.practica8_digimind.ui.dashboard

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import cornejo.adan.practica8_digimind.R
import cornejo.adan.practica8_digimind.databinding.FragmentDashboardBinding
import cornejo.adan.practica8_digimind.ui.home.HomeViewModel

class DashboardFragment : Fragment() {

    private lateinit var dashboardViewModel: DashboardViewModel

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        dashboardViewModel =
            ViewModelProvider(this).get(dashboardViewModel::class.java)
        val root = inflater.inflate(R.layout.fragment_home, container, false)
        dashboardViewModel.text.observe(viewLifecycleOwner, {
        })
        return root
    }
}