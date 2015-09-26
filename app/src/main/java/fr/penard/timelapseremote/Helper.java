package fr.penard.timelapseremote;

import android.view.View;
import android.widget.CheckBox;

import com.rengwuxian.materialedittext.MaterialEditText;

/**
 * Created by jordan on 26/09/15.
 */
public final class Helper {

    public static Long getEditText (View rootView, int resourceID) {
        String content = ((MaterialEditText)rootView.findViewById(resourceID)).getText().toString();
        if (content.equals(""))
            return 0L;
        else
            return Long.decode(content);
    }

}
