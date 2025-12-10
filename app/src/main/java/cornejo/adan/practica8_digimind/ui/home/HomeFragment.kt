package cornejo.adan.practica8_digimind.ui.home

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.GridView
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import cornejo.adan.practica8_digimind.R
import cornejo.adan.practica8_digimind.ui.Task

class HomeFragment : Fragment() {

    private var adaptador: AdaptadorTareas? = null
    private lateinit var homeViewModel: HomeViewModel

    companion object {
        var tasks = ArrayList<Task>()
        var first = true
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // ⚠️ Antes crasheaba por usar la instancia no inicializada
        homeViewModel = ViewModelProvider(this).get(HomeViewModel::class.java)

        val root = inflater.inflate(R.layout.fragment_home, container, false)

        if (first) {
            fillTasks()
            first = false
        }

        adaptador = AdaptadorTareas(root.context, tasks)

        val gridView: GridView = root.findViewById(R.id.gridView)
        gridView.adapter = adaptador

        return root
    }

    private fun fillTasks() {
        if (tasks.isNotEmpty()) return
        tasks.add(Task("Practice1", arrayListOf("Monday", "Sunday"), "17:30"))
        tasks.add(Task("Soy 2!", arrayListOf("Tuesday"), "14:30"))
        tasks.add(Task("Me presento 3", arrayListOf("Wednesday"), "18:00"))
        tasks.add(Task("Que tal 4", arrayListOf("Thursday"), "17:00"))
        tasks.add(Task("Amigos 5", arrayListOf("Friday"), "20:30"))
        tasks.add(Task("Genial 6", arrayListOf("Tuesday", "Thursday"), "21:30"))
    }

    private class AdaptadorTareas(
        private val contexto: Context?,
        private val tasks: ArrayList<Task>
    ) : BaseAdapter() {

        override fun getCount(): Int = tasks.size

        override fun getItem(position: Int): Any = tasks[position]

        override fun getItemId(position: Int): Long = position.toLong()

        override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
            val view = convertView ?: LayoutInflater.from(contexto)
                .inflate(R.layout.task_view, parent, false)

            val task = tasks[position]

            val tvTitle: TextView = view.findViewById(R.id.tv_title)
            val tvTime: TextView = view.findViewById(R.id.tv_time)
            val tvDays: TextView = view.findViewById(R.id.tv_days)

            tvTitle.text = task.title
            tvTime.text = task.time
            tvDays.text = task.days.joinToString(", ")

            return view
        }
    }

}