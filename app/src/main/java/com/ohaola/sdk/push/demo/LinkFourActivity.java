package com.ohaola.sdk.push.demo;

import android.app.Activity;
import android.os.Bundle;
import android.widget.TextView;

public class LinkFourActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        TextView textView = new TextView(this);
        textView.setText("hello The World!");
        setContentView(textView);
    }

}