package com.example.labtest_simple_course_browser_s76229

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.labtest_simple_course_browser_s76229.databinding.FragmentListBinding

class ListFragment : Fragment() {
    // TODO 1: declare _binding (FragmentListBinding?) and the binding getter
    private var _binding: FragmentListBinding? = null
    private val binding get() = _binding!!

    // TODO 2: get CourseViewModel with by activityViewModels()
    private val viewModel: CourseViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        // TODO 3: log "onCreateView" (tag LC_List), inflate the binding, and return its root
        Log.d("LC_List", "onCreateView")
        _binding = FragmentListBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        // TODO 4: log "onViewCreated" (tag LC_List)
        Log.d("LC_List", "onViewCreated")

        // TODO 5: set a LinearLayoutManager and a CourseAdapter on recyclerCourses; pass courses, and call viewModel.select(course) when a row is tapped
        binding.recyclerCourses.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerCourses.adapter = CourseAdapter(courses) { course ->
            viewModel.select(course)
        }
    }

    override fun onDestroyView() {
        // TODO 6: log "onDestroyView" (tag LC_List), call super, then set _binding null
        Log.d("LC_List", "onDestroyView")
        super.onDestroyView()
        _binding = null
    }
}
