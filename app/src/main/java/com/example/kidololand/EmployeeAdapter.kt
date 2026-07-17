package com.example.kidololand

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.kidololand.databinding.ItemEmployeeBinding
import java.text.NumberFormat
import java.util.Locale

class EmployeeAdapter(
    private val onEmployeeClick: (Employee) -> Unit
) : ListAdapter<Employee, EmployeeAdapter.EmployeeViewHolder>(EmployeeDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): EmployeeViewHolder {
        val binding = ItemEmployeeBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return EmployeeViewHolder(binding, onEmployeeClick)
    }

    override fun onBindViewHolder(holder: EmployeeViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class EmployeeViewHolder(
        private val binding: ItemEmployeeBinding,
        private val onEmployeeClick: (Employee) -> Unit
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(employee: Employee) {
            binding.tvName.text = employee.name
            binding.tvAge.text = "Age: ${employee.age}"
            binding.tvSalary.text = "Salary: ${formatSalary(employee.salary)}"

            binding.root.setOnClickListener {
                onEmployeeClick(employee)
            }
        }

        private fun formatSalary(salary: Int): String {
            val locale = Locale("en", "IN")
            return NumberFormat.getCurrencyInstance(locale).format(salary)
        }
    }

    class EmployeeDiffCallback : DiffUtil.ItemCallback<Employee>() {
        override fun areItemsTheSame(oldItem: Employee, newItem: Employee): Boolean {
            return oldItem.name == newItem.name &&
                oldItem.age == newItem.age &&
                oldItem.salary == newItem.salary
        }

        override fun areContentsTheSame(oldItem: Employee, newItem: Employee): Boolean {
            return oldItem == newItem
        }
    }
}
