package com.ohaola.sdk.push.demo;

import android.content.Context;
import android.util.Log;

//import com.mob.guard.OnAppActiveListener;

public class AppActiveListener
//		implements OnAppActiveListener
{
	private static final String TAG = "Mobpush";
	public void onAppActive(Context context) {
		Log.e(TAG,"TestListener onAppActive !!!!!!!!!!!");
	}

	public void onAppActive(Context context, int i) {
		Log.e(TAG,"TestListener onAppActive !!!!!!!!!!! i="+i);
	}
}
