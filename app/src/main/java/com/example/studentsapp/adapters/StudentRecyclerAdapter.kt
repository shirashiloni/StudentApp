import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.studentsapp.R
import com.example.studentsapp.StudentDetailsActivity
import com.example.studentsapp.models.Model
import com.example.studentsapp.models.Student

class StudentRecyclerAdapter(private val students: MutableList<Student> = Model.data) : RecyclerView.Adapter<StudentRecyclerAdapter.StudentViewHolder>() {
    class StudentViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val nameTv: TextView = itemView.findViewById(R.id.student_row_name)
        val idTv: TextView = itemView.findViewById(R.id.student_row_id)
        val checkBox: CheckBox = itemView.findViewById(R.id.student_row_check)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): StudentViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.student_list_row, parent, false)
        return StudentViewHolder(view)
    }

    override fun onBindViewHolder(holder: StudentViewHolder, position: Int) {
        val student = students[position]

        holder.nameTv.text = student.name
        holder.idTv.text = student.id

        holder.checkBox.setOnCheckedChangeListener(null)
        holder.checkBox.isChecked = student.isChecked

        holder.checkBox.setOnCheckedChangeListener { _, isChecked ->
            student.isChecked = isChecked
        }

        holder.itemView.setOnClickListener {
            val context = holder.itemView.context
            val intent = Intent(context, StudentDetailsActivity::class.java)

            intent.putExtra("STUDENT_ID", student.id)
            context.startActivity(intent)
        }
    }

    override fun getItemCount(): Int = students.size

    fun addStudent(student: Student) {
        students.add(student)
        notifyItemInserted(students.size - 1)
    }

    fun getStudents(): List<Student> {
        return students
    }
}