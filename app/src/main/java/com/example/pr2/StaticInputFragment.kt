package com.example.pr2
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.AdapterView
import android.widget.ArrayAdapter
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.example.pract_room1_melekhovamarina.MainActivity
import com.example.pract_room1_melekhovamarina.R
import com.example.pract_room1_melekhovamarina.SudokuMasterApp
import com.example.pract_room1_melekhovamarina.data.DifficultyLevelsDbEntity
import com.example.pract_room1_melekhovamarina.data.ResultsDbEntity
import com.example.pract_room1_melekhovamarina.data.Statistic
import com.example.pract_room1_melekhovamarina.databinding.FragmentStatisticInputBinding
import kotlinx.coroutines.launch

class StatisticInputFragment : Fragment() {

    private var _binding: FragmentStatisticInputBinding? = null
    private val binding get() = _binding!!

    private var difficultyLevels: List<DifficultyLevelsDbEntity> = emptyList()
    private var results: List<ResultsDbEntity> = emptyList()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentStatisticInputBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val app = requireActivity().application as SudokuMasterApp

        viewLifecycleOwner.lifecycleScope.launch {
            difficultyLevels = app.statisticRepository.getDifficultyLevels()
            results = app.statisticRepository.getResults()

            binding.spinnerDifficulty.adapter = ArrayAdapter(
                requireContext(),
                android.R.layout.simple_spinner_dropdown_item,
                difficultyLevels.map { it.difficultyName }
            )
            binding.spinnerResult.adapter = ArrayAdapter(
                requireContext(),
                android.R.layout.simple_spinner_dropdown_item,
                results.map { it.resultName }
            )

            updateDifficultyDetails()
        }

        binding.spinnerDifficulty.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, v: View?, position: Int, id: Long) {
                updateDifficultyDetails()
            }
            override fun onNothingSelected(parent: AdapterView<*>?) = Unit
        }

        binding.btnSave.setOnClickListener { saveStatistic() }
    }

    private fun updateDifficultyDetails() {
        val position = binding.spinnerDifficulty.selectedItemPosition
        val level = difficultyLevels.getOrNull(position) ?: return
        binding.textDifficultyDescription.text = level.description
        binding.textDifficultyTimeLimit.text =
            getString(R.string.difficulty_time_limit_format, level.timeLimitMinutes)
    }

    private fun saveStatistic() {
        val difficulty = difficultyLevels.getOrNull(binding.spinnerDifficulty.selectedItemPosition)
        val result = results.getOrNull(binding.spinnerResult.selectedItemPosition)
        if (difficulty == null || result == null) return

        val mistakes = binding.editMistakes.text.toString().toLongOrNull() ?: 0L
        val points = binding.editPoints.text.toString().toLongOrNull() ?: 0L
        val login = (requireActivity() as MainActivity).playerLogin

        val app = requireActivity().application as SudokuMasterApp
        val statistic = Statistic(
            resultId = result.id,
            difficultId = difficulty.id,
            mistakes = mistakes,
            points = points,
            playerLogin = login
        )

        viewLifecycleOwner.lifecycleScope.launch {
            app.statisticRepository.insertNewStatisticData(statistic.toStatisticDbEntity())
            parentFragmentManager.popBackStack()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    companion object {
        fun newInstance() = StatisticInputFragment()
    }
}