package fr.penard.timelapseremote;

import org.json.JSONException;
import org.json.JSONObject;

/**
 * The class will manage the encoding and decoding of packets exchanged with the Arduino board
 * This is based on the JSON_spec.txt v2.1
 */
public final class JsonProtocol {


    public static final String TIMELAPSE_SETUP = "timelapse_setup";
    public static final String NB_SHOTS = "nb_shots";
    public static final String INTERSHOT_DELAY = "intershot_delay";
    public static final String PANNING = "panning";
    public static final String STEPS_PER_SHOT = "steps_per_shot";
    public static final String MOVE_RIGHT = "move_right";
    public static final String STOP_FOR_SHOT = "stop_for_shot";


    static JSONObject generateTimelapsePacket(Option<Long> nb_shots,
                             Option<Long> intershot_delay,
                             Option<Long> steps_per_shot,
                             Option<Boolean> move_right,
                             Option<Boolean> stop_for_shot) throws JSONException {

        try {

            if (nb_shots.asValue() || intershot_delay.asValue() || steps_per_shot.asValue() || move_right.asValue() || stop_for_shot.asValue()) {

                JSONObject timelapse_packet = new JSONObject();

                addItemIfNeeded(timelapse_packet, NB_SHOTS, nb_shots);
                addItemIfNeeded(timelapse_packet, INTERSHOT_DELAY, intershot_delay);

                if (steps_per_shot.asValue() || move_right.asValue() || stop_for_shot.asValue()) {
                    JSONObject panning_packet = new JSONObject();

                    addItemIfNeeded(panning_packet, STEPS_PER_SHOT, steps_per_shot);
                    addItemIfNeeded(panning_packet, MOVE_RIGHT, move_right);
                    addItemIfNeeded(panning_packet, STOP_FOR_SHOT, stop_for_shot);

                    timelapse_packet.put(PANNING, panning_packet);
                }

                return new JSONObject().put(TIMELAPSE_SETUP, timelapse_packet);
            } else {
                return new JSONObject();
            }
        }
        catch (JSONException e) {
            throw e;
        }

    }

    private static void addItemIfNeeded(JSONObject jsonObject, String key, Option value) {
        try {
            jsonObject.put(key, value.getValue());
        }
        catch (NoValueException e) {} // Nothing to do, we don't want to add that field
        catch (JSONException e) {
            e.printStackTrace();
        }
    }
}

