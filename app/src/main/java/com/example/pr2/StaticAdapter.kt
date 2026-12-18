package com.example.pr2
import android.graphics.Color
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.pract_room1_melekhovamarina.R
import com.example.pract_room1_melekhovamarina.data.StatisticInfoTuple
import com.example.pract_room1_melekhovamarina.databinding.ItemStatisticBinding

class StatisticAdapter(
    private var items: List<StatisticInfoTuple>
) : RecyclerView.Adapter<StatisticAdapter.StatisticViewHolder>() {

    inner class StatisticViewHolder(val binding: ItemStatisticBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): StatisticViewHolder {
        val binding = ItemStatisticBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return StatisticViewHolder(binding)
    }

    override fun onBindViewHolder(holder: StatisticViewHolder, position: Int) {
        val item = items[position]
        val context = holder.binding.root.context

        holder.binding.textDifficulty.text = item.difficulty
        holder.binding.textResult.text = item.result
        holder.binding.textStats.text =
            context.getString(R.string.stat_row_format, item.mistakes, item.points)
        holder.binding.textTimeLimit.text =
            context.getString(R.string.difficulty_time_limit_format, item.timeLimitMinutes)

        val color = try {
            Color.parseColor(item.difficultyColor)
        } catch (e: IllegalArgumentException) {
            Color.GRAY
        }
        holder.binding.difficultyBadge.setCardBackgroundColor(color)
    }

    override fun getItemCount(): Int = items.size

    fun updateData(newItems: List<StatisticInfoTuple>) {
        items = newItems
        notifyDataSetChanged()
    }
}