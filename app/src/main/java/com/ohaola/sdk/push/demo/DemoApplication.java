package com.ohaola.sdk.push.demo;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.widget.Toast;

import com.mob.MobApplication;
import com.mob.MobSDK;
import com.ohaola.sdk.push.demo.bean.GlobalData;
import com.ohaola.sdk.push.demo.dialog.CommonMessageDialog;
import com.ohaola.sdk.push.demo.utils.Consts;
import com.mob.pushsdk.MobPush;
import com.mob.pushsdk.MobPushCallback;
import com.mob.pushsdk.MobPushCustomMessage;
import com.mob.pushsdk.MobPushGeofence;
import com.mob.pushsdk.MobPushInAppMessage;
import com.mob.pushsdk.MobPushInAppMessageReceiver;
import com.mob.pushsdk.MobPushNotifyMessage;
import com.mob.pushsdk.PushReceiver;
import com.mob.tools.utils.HashonHelper;
import com.tencent.bugly.crashreport.CrashReport;

import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;


public class DemoApplication extends MobApplication {
	private Handler handler;
	private List<MessageNode> messages = new ArrayList<>();

	@Override
	public void onCreate() {
		super.onCreate();
		registerActivityLifecycle();
		CrashReport.initCrashReport(getApplicationContext(), "00adad5cb6", true);
//		TestActivity.reRange();
//		TestActivity.invokeAllApi();
		//防止多进程注册多次  可以在MainActivity或者其他页面注册MobPushReceiver
		String processName = getProcessName(this);
		if (getPackageName().equals(processName)) {
			MobPush.setGeofenceReceiver(new MobPushCallback<List<MobPushGeofence>>() {
				@Override
				public void onCallback(List<MobPushGeofence> mobPushGeofences) {
					System.out.println("DemoApplication GeofenceReceiver:" + HashonHelper.fromObject(mobPushGeofences));
					String json = "触发地理围栏：" + HashonHelper.fromObject(mobPushGeofences);
					Message msg = new Message();
					msg.what = Consts.TYPE_GF;
					msg.obj = json;
					handler.sendMessage(msg);
				}
			});

			MobPush.addPushReceiver(
					new PushReceiver()
//					new MobPushReceiver()
					{
						@Override
						public void onCommandReceive(int type, Map<String, Object> map) {
							//接收通用消息
							String json = "onCustomMessageReceive:" + map.toString();
							System.out.println("onCustomMessageReceive,Type:" + type);
							System.out.println("onCustomMessageReceive,channel:" + map.get(PushReceiver.KEY_CHANNEL));
							if (type == 1 || type == 2) {
								System.out.println("onCustomMessageReceive,token:" + map.get(PushReceiver.KEY_TOKEN));
							} else if (type == 3) {
								System.out.println("onCustomMessageReceive,token:" + map.get(PushReceiver.KEY_MESSAGE));
							}
							System.out.println(json);
							Message msg = new Message();
							msg.what = Consts.TYPE_COMMON;
							msg.obj = json;
							handler.sendMessage(msg);
						}

						@Override
						public void onCustomMessageReceive(Context context, MobPushCustomMessage message) {
							//接收自定义消息(透传)
							System.out.println("onCustomMessageReceive:" + message.toString());
							Message msg = new Message();
							msg.what = Consts.TYPE_CUSTOM_ARRIVER;
							msg.obj = "Message Receive:" + message;
							handler.sendMessage(msg);

						}

						@Override
						public void onNotifyMessageReceive(Context context, MobPushNotifyMessage message) {
							//接收通知消
							System.out.println("MobPush onNotifyMessageReceive:" + message.toString());
							Message msg = new Message();
							msg.what = Consts.TYPE_NOTIFY_ARRIVER;
							msg.obj = "Message Receive:" + message.toString();
							handler.sendMessage(msg);
						}

						@Override
						public void onNotifyMessageOpenedReceive(Context context, MobPushNotifyMessage message) {
							//接收通知消息被点击事件
							System.out.println("MobPush onNotifyMessageOpenedReceive:" + message.toString());
							Message msg = new Message();
							msg.what = Consts.TYPE_NOTIFY_CLICK;
							if (message.isClickFromButton()) {
								msg.obj = "Click from Button" + HashonHelper.fromObject(message.getClickButton());
							} else {
								msg.obj = "Click Message:" + message.toString();
							}
							handler.sendMessage(msg);
						}

						@Override
						public void onTagsCallback(Context context, String[] tags, int operation, int errorCode) {
							//接收tags的增改删查操作
							System.out.println("onTagsCallback:" + operation + "  " + errorCode);
							Message msg = new Message();
							msg.what = Consts.TYPE_TGA;
							msg.obj = "DemoApplication onTagsCallback:" + Arrays.toString(tags) + " " + operation + "  " + errorCode;
							handler.sendMessage(msg);
						}

						@Override
						public void onAliasCallback(Context context, String alias, int operation, int errorCode) {
							//接收alias的增改删查操作
							System.out.println("onAliasCallback:" + alias + "  " + operation + "  " + errorCode);
							Message msg = new Message();
							msg.what = Consts.TYPE_ALIAS;
							msg.obj = "DemoApplication onAliasCallback:" + alias + "  " + operation + "  " + errorCode;
							handler.sendMessage(msg);
						}
					});

			MobPush.setInAppMessageReceiver(new MobPushInAppMessageReceiver() {
				@Override
				public void onInAppMessageReceive(Context context, MobPushInAppMessage mobPushInAppMessage) {
					System.out.println("DemoApplication onInAppMessageReceive:" + HashonHelper.fromObject(mobPushInAppMessage));
					String json = "应用内消息到达：" + HashonHelper.fromObject(mobPushInAppMessage);
//					Toast.makeText(MobSDK.getContext(), msg, Toast.LENGTH_SHORT).show();
					Message msg = new Message();
					msg.what = Consts.TYPE_IN_APP_ARRIVER;
					msg.obj = json;
					handler.sendMessage(msg);
				}

				@Override
				public void onInAppMessageShow(Context context, MobPushInAppMessage mobPushInAppMessage) {
					System.out.println("DemoApplication onInAppMessageShow:" + HashonHelper.fromObject(mobPushInAppMessage));
					String json = "应用内消息展示：" + HashonHelper.fromObject(mobPushInAppMessage);
//					Toast.makeText(MobSDK.getContext(), msg, Toast.LENGTH_SHORT).show();
					Message msg = new Message();
					msg.what = Consts.TYPE_IN_APP_SHOW;
					msg.obj = json;
					handler.sendMessage(msg);
				}

				@Override
				public void onInAppMessageClick(Context context, MobPushInAppMessage mobPushInAppMessage) {
					System.out.println("DemoApplication onInAppMessageClick:" + HashonHelper.fromObject(mobPushInAppMessage));
					String json = "应用内消息点击：" + HashonHelper.fromObject(mobPushInAppMessage);
//					Toast.makeText(MobSDK.getContext(), msg, Toast.LENGTH_SHORT).show();
					Message msg = new Message();
					msg.what = Consts.TYPE_IN_APP_CLICK;
					msg.obj = json;
					handler.sendMessage(msg);
				}
			});

			handler = new Handler(new Handler.Callback() {
				@Override
				public boolean handleMessage(Message msg) {
//					Toast.makeText(MobSDK.getContext(), "回调信息\n" + (String) msg.obj, Toast.LENGTH_LONG).show();
					System.out.println("Callback Data:" + msg.obj);
					try {
						if (GlobalData.activitySoftReference != null) {
							CommonMessageDialog commonMessageDialog = new CommonMessageDialog(GlobalData.activitySoftReference.get());
							commonMessageDialog.setDialogTitle(Consts.getTypeStr(msg.what));
							commonMessageDialog.setMessage((String) msg.obj);
							commonMessageDialog.show();
						} else {
							throw new Throwable("Activity is null");
						}
					} catch (Throwable e) {
						MessageNode node = new MessageNode();
						node.type = msg.what;
						node.message = (String) msg.obj;
						messages.add(node);
						e.printStackTrace();
					}
					return false;
				}
			});
		}
	}

	private String getProcessName(Context context) {
		ActivityManager am = (ActivityManager) context.getSystemService(Context.ACTIVITY_SERVICE);
		List<ActivityManager.RunningAppProcessInfo> runningApps = am.getRunningAppProcesses();
		if (runningApps == null) {
			return null;
		}
		for (ActivityManager.RunningAppProcessInfo proInfo : runningApps) {
			if (proInfo.pid == android.os.Process.myPid()) {
				if (proInfo.processName != null) {
					return proInfo.processName;
				}
			}
		}
		return null;
	}

	private void registerActivityLifecycle() {
		registerActivityLifecycleCallbacks(new ActivityLifecycleCallbacks() {
			@Override
			public void onActivityCreated(Activity activity, Bundle savedInstanceState) {

			}

			@Override
			public void onActivityStarted(Activity activity) {

			}

			@Override
			public void onActivityResumed(Activity activity) {
				GlobalData.activitySoftReference = new SoftReference<>(activity);
				if (messages != null && !messages.isEmpty()) {
					for (MessageNode node : messages) {
						CommonMessageDialog commonMessageDialog = new CommonMessageDialog(activity);
						commonMessageDialog.setDialogTitle(Consts.getTypeStr(node.type));
						commonMessageDialog.setMessage(node.message);
						commonMessageDialog.show();
					}
					messages.clear();
				}
			}

			@Override
			public void onActivityPaused(Activity activity) {

			}

			@Override
			public void onActivityStopped(Activity activity) {

			}

			@Override
			public void onActivitySaveInstanceState(Activity activity, Bundle outState) {

			}

			@Override
			public void onActivityDestroyed(Activity activity) {

			}
		});
	}

	private class MessageNode {
		private int type;
		private String message;
	}
}
