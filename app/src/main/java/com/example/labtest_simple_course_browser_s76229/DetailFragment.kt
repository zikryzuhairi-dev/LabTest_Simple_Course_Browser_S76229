package com.example.labtest_simple_course_browser_s76229

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import com.example.labtest_simple_course_browser_s76229.databinding.FragmentDetailBinding

class DetailFragment : Fragment() {
    // TODO 1: declare _binding (FragmentDetailBinding?) and the binding getter
    private var _binding: FragmentDetailBinding? = null
    private val binding get() = _binding!!

    // TODO 2: get CourseViewModel with by activityViewModels()
    private val viewModel: CourseViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        // TODO 3: log "onCreateView" (tag LC_Detail), inflate the binding, and return its root
        Log.d("LC_Detail", "onCreateView")
        _binding = FragmentDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        // TODO 4: log "onViewCreated" (tag LC_Detail)
        Log.d("LC_Detail", "onViewCreated")

        // TODO 5: observe viewModel.selected using viewLifecycleOwner.
        // If the course is null, show R.string.select_course in textDetail.
        // Otherwise show the code, the name and "N credit hours" on three lines.
        viewModel.selected.observe(viewLifecycleOwner) { course ->
            if (course == null) {
                binding.textDetail.setText(R.string.select_course)
            } else {
                binding.textDetail.text =
                    "${course.code}\n${course.name}\n${getString(R.string.credit_hours, course.credits)}"
            }
        }

        // TODO 6 (Part D): when btnClear is clicked, call viewModel.clear()
        binding.btnClear.setOnClickListener {
            viewModel.clear()
        }
    }

    override fun onDestroyView() {
        // TODO 7: log "onDestroyView" (tag LC_Detail), call super, then set _binding null
        Log.d("LC_Detail", "onDestroyView")
        super.onDestroyView()
        _binding = null
    }
}
