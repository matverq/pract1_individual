package layout

import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.Spinner
import androidx.fragment.app.Fragment
import com.bignerdranch.android.politovmv_01_02.InputFragment
import com.bignerdranch.android.politovmv_01_02.MainActivity
import com.bignerdranch.android.politovmv_01_02.R

class EnterFragment: Fragment(R.layout.enter_fragment) {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val btn=view.findViewById<Button>(R.id.btnOpen)
        btn.setOnClickListener{
            (activity as MainActivity).switchFragment(InputFragment())
        }
    }
}