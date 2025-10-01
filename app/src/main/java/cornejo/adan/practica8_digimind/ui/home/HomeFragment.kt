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
        homeViewModel =
            ViewModelProvider(this).get(homeViewModel::class.java)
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

    fun fillTasks(){
        tasks.add(Task("Practice1", arrayListOf("Monday", "Sunday"), "17:30"))
        tasks.add(Task("Soy 2!", arrayListOf("Tuesday"), "14:30"))
        tasks.add(Task("Me presento 3", arrayListOf("Wednesday"), "18:00"))
        tasks.add(Task("Que tal 4", arrayListOf("Thursday"), "17:00"))
        tasks.add(Task("Amigos 5", arrayListOf("Friday"), "20:30"))
        tasks.add(Task("Genial 6", arrayListOf("Tuesday", "Thursday"), "21:30"))
    }

    private class AdaptadorTareas: BaseAdapter {
        var tasks = ArrayList<Task>()
        var contexto: Context? = null

        constructor(contexto: Context?, tasks: ArrayList<Task>){
            this.contexto=contexto
            this.tasks=tasks
        }

        override fun getCount(): Int {
            return tasks.size
        }

        override fun getItem(p0: Int): Any? {
            return tasks[p0]
        }

        override fun getItemId(position: Int): Long {
            return position.toLong()
        }

        override fun getView( p0: Int, p1: View?, p2: ViewGroup?): View? {
            var task = tasks[p0]
            var inflador = LayoutInflater.from(contexto)
            var vista = inflador.inflate(R.layout.task_view, null)

            var tv_title: TextView = vista.findViewById(R.id.tv_title)
            var tv_time: TextView = vista.findViewById(R.id.tv_time)
            var tv_days: TextView = vista.findViewById(R.id.tv_days)

            tv_title.setText(task.title)
            tv_time.setText(task.time)
            tv_days.setText(task.days.toString())

            return vista
        }
    }

}