package fr.penard.timelapseremote;


import android.content.Context;
import android.os.Bundle;
import android.app.Fragment;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.CompoundButton.OnCheckedChangeListener;

import com.rengwuxian.materialedittext.MaterialEditText;

import org.json.JSONException;
import org.json.JSONObject;


/**
 * A simple {@link Fragment} subclass.
 */
public class Timelapse extends Fragment implements OnCheckedChangeListener, View.OnClickListener {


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
        view.findViewById(R.id.send_json).setOnClickListener(this);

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

    @Override
    public void onClick(View v) {

        if (v.getId() == R.id.send_json) {

            Option<Long> nb_shots;
            Option<Long> intershot_delay;
            Option<Long> steps_per_shot;
            Option<Boolean> move_right;
            Option<Boolean> stop_for_shot;

            View rootView = v.getRootView();

            Long numberOfFrame = getEditText(rootView, R.id.number_of_frame);
            Long delayH = getEditText(rootView, R.id.delay_h);
            Long delayM = getEditText(rootView, R.id.delay_m);
            Long delayS = getEditText(rootView, R.id.delay_s);
            Long delayInS = delayH * 3600 + delayM * 60 + delayS;

            // Values to send
            nb_shots = new Option<>(numberOfFrame);
            intershot_delay = new Option<>(delayInS);
            steps_per_shot = new Option<>();
            move_right = new Option<>();
            stop_for_shot = new Option<>();

            JSONObject jsonRequest;
            try {
                jsonRequest = JsonProtocol.generateTimelapsePacket(nb_shots, intershot_delay, steps_per_shot, move_right, stop_for_shot);
            } catch (JSONException e) {
                e.printStackTrace();
                return;
            }

            Log.d("sendJson", jsonRequest.toString());
            ((MainActivity)getActivity()).bluetoothAdapter.send(jsonRequest);
        }
    }

    private Long getEditText (View rootView, int resourceID) {
        String content = ((MaterialEditText)rootView.findViewById(resourceID)).getText().toString();
        if (content.equals(""))
            return 0L;
        else
            return Long.decode(content);
    }
}
