package fr.penard.timelapseremote;


import android.os.Bundle;
import android.app.Fragment;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;

import org.json.JSONException;
import org.json.JSONObject;


/**
 * A simple {@link Fragment} subclass.
 */
public class Settings extends Fragment implements View.OnClickListener {


    public Settings() {
        // Required empty public constructor
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view =  inflater.inflate(R.layout.fragment_settings, container, false);

        // Listener for the checkbox
        view.findViewById(R.id.send_settings).setOnClickListener(this);

        return view;
    }


    @Override
    public void onClick(View v) {

        if (v.getId() == R.id.send_settings) {

            Option<Boolean> strict_mode;
            Option<Long> oneshot_shutter_hold_delay;
            Option<Long> nb_steps_for_full_panning;

            View rootView = v.getRootView();

            Boolean strictMode = ((CheckBox)rootView.findViewById(R.id.strict_mode)).isChecked();
            Long oneshotShutterHoldDelay = Helper.getEditText(rootView, R.id.oneshot_shutter_hold_delay);
            Long nbStepsForFullPanning = Helper.getEditText(rootView, R.id.nb_steps_for_full_panning);

            // Values to send
            strict_mode = new Option<>(strictMode);
            oneshot_shutter_hold_delay = new Option<>(oneshotShutterHoldDelay);
            nb_steps_for_full_panning = new Option<>(nbStepsForFullPanning);


            JSONObject jsonRequest;
            try {
                jsonRequest = JsonProtocol.generateSettingsPacket(strict_mode, oneshot_shutter_hold_delay, nb_steps_for_full_panning);
            } catch (JSONException e) {
                e.printStackTrace();
                return;
            }

            Log.d("sendJson", jsonRequest.toString());
            ((MainActivity)getActivity()).bluetoothAdapter.send(jsonRequest);
        }
    }
}
