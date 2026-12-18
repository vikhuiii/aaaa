package com.example.pr2
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.runtime.annotation.R
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.android.pr_room_moskvina.databinding.FragmentStatisticListBinding
import com.example.pract_room1_melekhovamarina.MainActivity
import com.example.pract_room1_melekhovamarina.R
import com.example.pract_room1_melekhovamarina.SudokuMasterApp
import com.example.pract_room1_melekhovamarina.databinding.FragmentStatisticListBinding
import kotlinx.coroutines.launch

class StatisticListFragment : Fragment() {

    private var _binding: FragmentStatisticListBinding? = null
    private val binding get() = _binding!!

    private lateinit var adapter: StatisticAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentStatisticListBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        adapter = StatisticAdapter(emptyList())
        binding.recyclerStatistics.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerStatistics.adapter = adapter

        binding.fabAdd.setOnClickListener {
            parentFragmentManager
                .beginTransaction()
                .replace(R.id.fragment_container, StatisticInputFragment.newInstance())
                .addToBackStack(null)
                .commit()
        }
    }

    override fun onResume() {
        super.onResume()
        loadStatistics()
    }

    private fun loadStatistics() {
        val app = requireActivity().application as SudokuMasterApp
        val login = (requireActivity() as MainActivity).playerLogin

        viewLifecycleOwner.lifecycleScope.launch {
            val stats = app.statisticRepository.getStatisticForPlayer(login)
            adapter.updateData(stats)
            binding.emptyView.visibility = if (stats.isEmpty()) View.VISIBLE else View.GONE
            binding.recyclerStatistics.visibility = if (stats.isEmpty()) View.GONE else View.VISIBLE
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    companion object {
        fun newInstance() = StatisticListFragment()
    }

}