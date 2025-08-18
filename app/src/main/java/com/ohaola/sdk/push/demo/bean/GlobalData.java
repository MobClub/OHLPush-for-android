package com.ohaola.sdk.push.demo.bean;

import android.app.Activity;

import java.lang.ref.SoftReference;

public class GlobalData {
	public static boolean needMsg = true;

	public static SoftReference<Activity> activitySoftReference;
}
