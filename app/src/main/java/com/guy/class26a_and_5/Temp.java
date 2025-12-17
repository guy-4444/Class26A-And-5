package com.guy.class26a_and_5;

import android.content.Context;
import android.view.View;
import android.widget.Button;

public class Temp {

    public void start() {

        Context context = null;
        Button button = new Button(context);

        View.OnClickListener listener = new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                lightOn();
            }
        };




        button.setOnClickListener(listener);


    }

    public void lightOn() {
        //
    }
}
