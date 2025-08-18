package com.ohaola.sdk.push.demo;

import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import android.Manifest;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import com.ohaola.sdk.push.OHLPush;
import com.ohaola.sdk.push.OHLPushCallback;
import com.ohaola.sdk.push.OHLPushNotifyMessage;
import com.ohaola.sdk.push.OHLPushUtils;
import com.ohaola.sdk.push.demo.bean.GlobalData;
import com.ohaola.sdk.push.demo.utils.PlayloadDelegate;

import com.xiaomi.mipush.sdk.MiPushMessage;

import org.json.JSONArray;
import org.json.JSONObject;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {
	private static final String TAG = "Mobpush";
	private static int count = 0;

	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.activity_main);

		findViewById(R.id.llAppNotify).setOnClickListener(this);
		findViewById(R.id.llNotify).setOnClickListener(this);
		findViewById(R.id.llTiming).setOnClickListener(this);
		findViewById(R.id.llLocal).setOnClickListener(this);
		findViewById(R.id.llMedia).setOnClickListener(this);
		findViewById(R.id.llOpenAct).setOnClickListener(this);
		findViewById(R.id.llSetting).setOnClickListener(this);
		findViewById(R.id.btn_test).setOnClickListener(this);
		TextView textView = findViewById(R.id.tvTitle);
		textView.setText(this.getApplicationInfo().loadLabel(getPackageManager()));

//		if (Build.VERSION.SDK_INT >= 21) {
//			MobPush.setNotifyIcon(R.mipmap.default_ic_launcher);
//		} else {
//			MobPush.setNotifyIcon(R.mipmap.ic_launcher);
//		}

		OHLPush.getDeviceToken(new OHLPushCallback<String>() {
			@Override
			public void onCallback(String data) {
				Log.d("Mobpush", "getDeviceToken:" + data);
			}
		});
		dealPushResponse(getIntent());
		requestPermission();
	}

	@Override
	protected void onNewIntent(Intent intent) {
		super.onNewIntent(intent);
		//需要调用setIntent方法，不然后面获取到的getIntent都试上一次传的数据
		setIntent(intent);
		dealPushResponse(intent);
	}

	private void dealPushResponse(Intent intent) {
		Bundle bundle = null;
		if (intent != null) {
			JSONObject jsonObject = OHLPushUtils.parsePushIntent(intent, GlobalData.needMsg);
			OHLPush.parseManufacturerMessage(intent);
			Log.e(TAG, "parsePushIntent result:" + jsonObject);
			try {
				String channel = jsonObject.getString("channel");
				if ("xiaomi".equalsIgnoreCase(channel)) {
					MiPushMessage message = (MiPushMessage) jsonObject.get("msg");
					Log.e(TAG, "msg=" + message.toString());
				} else if ("mobpush".equalsIgnoreCase(channel)) {
					OHLPushNotifyMessage message = (OHLPushNotifyMessage) jsonObject.get("msg");
					Log.e(TAG, "msg=" + message.toString());
				}
			} catch (Exception e) {
				Log.e(TAG, "e=" + e.getMessage());
				e.printStackTrace();
			}
			OHLPush.notificationClickAck(intent);
			JSONArray jsonArray = OHLPushUtils.parseMainPluginPushIntent(intent);
			if (jsonArray != null ){
				Log.d(TAG,"parsePushIntent：" + jsonArray.toString());
			}
			bundle = intent.getExtras();
			new PlayloadDelegate().playload(this, bundle);
		}
	}

	public void onClick(View v) {
		int vId = v.getId();
		switch (vId) {
			case R.id.llAppNotify: {
				new PageAppNotify().show(this, null);
			}
			break;

			case R.id.llNotify: {
				new PageNotify().show(this, null);
			}
			break;

			case R.id.llTiming: {
				new PageTiming().show(this, null);
			}
			break;

			case R.id.llLocal: {
				new PageLocal().show(this, null);
			}
			break;

			case R.id.llMedia: {
				new PageOpenUrl().show(this, null);
			}
			break;

			case R.id.llOpenAct: {
				new PageOpenAct().show(this, null);
			}
			break;

			case R.id.llSetting: {
//				new PageSetting().show(this, null);
				startActivity(new Intent(this, SettingFragmentPageActivity.class));
			}
			break;
			case R.id.btn_test:
				count++;
				if (count >= 10) {
					startActivity(new Intent(this, TestMdcActivity.class));
				}
				break;
		}
	}

	private void requestPermission() {
		if (Build.VERSION.SDK_INT < 23) {
			return;
		}

		if (PackageManager.PERMISSION_GRANTED != ContextCompat.checkSelfPermission(this, Manifest.permission.WRITE_EXTERNAL_STORAGE)
				|| PackageManager.PERMISSION_GRANTED != ContextCompat.checkSelfPermission(this, Manifest.permission.READ_EXTERNAL_STORAGE)
				|| PackageManager.PERMISSION_GRANTED != ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_COARSE_LOCATION)
				|| PackageManager.PERMISSION_GRANTED != ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION)
				|| PackageManager.PERMISSION_GRANTED != ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_BACKGROUND_LOCATION)) {
			ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.WRITE_EXTERNAL_STORAGE,
					Manifest.permission.READ_EXTERNAL_STORAGE,
					Manifest.permission.ACCESS_COARSE_LOCATION,
					Manifest.permission.ACCESS_FINE_LOCATION,
					Manifest.permission.ACCESS_BACKGROUND_LOCATION}, 1);
		}
	}
}
