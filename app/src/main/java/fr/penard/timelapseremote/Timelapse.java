package fr.penard.timelapseremote;


import android.content.Context;
import android.os.Bundle;
import android.app.Fragment;
import android.os.Handler;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.CompoundButton.OnCheckedChangeListener;


/**
 * A simple {@link Fragment} subclass.
 */
public class Timelapse extends Fragment implements OnCheckedChangeListener {


    public Timelapse() {
        // Required empty public constructor
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view =  inflater.inflate(R.layout.fragment_timelapse, container, false);

        // Listener for the checkbox (moving timelapse)
        ((CheckBox)view.findViewById(R.id.moving_timelapse)).setOnCheckedChangeListener(this);

        return view;
    }

    @Override
    public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {

        final View view = buttonView.getRootView().findViewById(R.id.moving_timelapse_view);

        if (getActivity().getCurrentFocus() != null) {

            Log.d("timelapse", "clear focus");
            getActivity().getCurrentFocus().clearFocus();
            InputMethodManager imm = (InputMethodManager) getActivity().getSystemService(
                    Context.INPUT_METHOD_SERVICE);
            imm.hideSoftInputFromWindow(getActivity().getCurrentFocus().getWindowToken(), 0);
        }

        view.setVisibility(isChecked ? View.VISIBLE : View.GONE);

    }
}
