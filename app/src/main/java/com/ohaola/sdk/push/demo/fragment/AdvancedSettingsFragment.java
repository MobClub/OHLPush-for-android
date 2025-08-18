package com.ohaola.sdk.push.demo.fragment;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.widget.CheckBox;
import android.widget.EditText;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.mob.MobSDK;
import com.ohaola.sdk.push.OHLPush;
import com.ohaola.sdk.push.OHLPushCallback;
import com.ohaola.sdk.push.demo.R;
import com.ohaola.sdk.push.demo.SettingFragmentPageActivity;
import com.ohaola.sdk.push.demo.dialog.InputDialog;
import com.ohaola.sdk.push.demo.dialog.InputParamsDialog;
import com.mob.tools.utils.HashonHelper;

import java.util.HashMap;
import java.util.Map;

public class AdvancedSettingsFragment extends Fragment implements View.OnClickListener {
	private EditText notificationChannelIdEdt, notificationChannelNameEdt, notificationChannelImportanceEdt;
	private EditText maxNotificationCountEdt, careTopEventEdt, deleteGfidEdt;
	private CheckBox notification_group_cb, strengthenConnectAbilityCb;

	@Override
	public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
		return inflater.inflate(R.layout.fragment_advanced_settings, container, false);
	}

	@Override
	public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
		super.onViewCreated(view, savedInstanceState);
		view.findViewById(R.id.localGone).setOnClickListener(this);
		view.findViewById(R.id.create_notification_channel_btn).setOnClickListener(this);
		view.findViewById(R.id.start_monitor_btn).setOnClickListener(this);
		view.findViewById(R.id.stop_monitor_btn).setOnClickListener(this);
		view.findViewById(R.id.setMaxNotificationCount).setOnClickListener(this);
		view.findViewById(R.id.set_care_top_event_btn).setOnClickListener(this);
		view.findViewById(R.id.bind_custom_kv).setOnClickListener(this);
		view.findViewById(R.id.unbind_custom_kv).setOnClickListener(this);
		view.findViewById(R.id.delete_all_custom_key).setOnClickListener(this);
		view.findViewById(R.id.but_gf_open).setOnClickListener(this);
		view.findViewById(R.id.but_gf_close).setOnClickListener(this);
		view.findViewById(R.id.but_gf_get).setOnClickListener(this);
		view.findViewById(R.id.but_delete_gf_id).setOnClickListener(this);
		view.findViewById(R.id.strengthenConnectAbility_cb).setOnClickListener(this);
		deleteGfidEdt = view.findViewById(R.id.delete_gf_id);
		notificationChannelIdEdt = view.findViewById(R.id.notification_channelId_edt);
		notificationChannelNameEdt = view.findViewById(R.id.notification_channel_name_edt);
		notificationChannelImportanceEdt = view.findViewById(R.id.notification_channel_importance_edt);
		maxNotificationCountEdt = view.findViewById(R.id.maxNotificationCountEdt);
		careTopEventEdt = view.findViewById(R.id.careTopEventEdt);
		notification_group_cb = view.findViewById(R.id.notification_group_cb);
		OHLPush.getNotificationGroupEnable(new OHLPushCallback<Boolean>() {
			@Override
			public void onCallback(Boolean data) {
				notification_group_cb.setChecked(data);
			}
		});
		notification_group_cb.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View v) {
				boolean checked = notification_group_cb.isChecked();
				OHLPush.setNotificationGroupEnable(checked);
				showMessage(R.string.hint_notification_group, "是否设置notification group属性：" + checked);
			}
		});
		strengthenConnectAbilityCb = view.findViewById(R.id.strengthenConnectAbility_cb);
		OHLPush.isControlSCA(new OHLPushCallback<Boolean>() {
			@Override
			public void onCallback(Boolean data) {
				strengthenConnectAbilityCb.setChecked(data);
			}
		});

		strengthenConnectAbilityCb.setOnClickListener(this);
	}

	@Override
	public void onClick(View v) {
		switch (v.getId()) {
			case R.id.localGone:
				boolean gone = OHLPush.isLocalNotifyExpiredGone();
				OHLPush.setLocalNotifyExpiredGone(!gone);
				showMessage(R.string.localGone, "是否处理本地过期通知：" + !gone);
				break;
			case R.id.create_notification_channel_btn:
				//创建通知渠道
				if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
					NotificationManager notificationManager = (NotificationManager) MobSDK.getContext().getSystemService(Context.NOTIFICATION_SERVICE);
					String channelId = notificationChannelIdEdt.getText().toString();
					if (TextUtils.isEmpty(channelId)) {
						showMessage(R.string.create_notification_channel, "channel Id can not be null");
						return;
					}
					String channelName = notificationChannelNameEdt.getText().toString();
					if (TextUtils.isEmpty(channelName)) {
						showMessage(R.string.create_notification_channel, "channel Name can not be null");
						return;
					}
					String channelImportance = notificationChannelImportanceEdt.getText().toString();
					if (TextUtils.isEmpty(channelImportance)) {
						showMessage(R.string.create_notification_channel, "channel Importance can not be null");
						return;
					}
					int importance = -1;
					try {
						importance = Integer.parseInt(channelImportance);
					} catch (NumberFormatException e) {
						e.printStackTrace();
						return;
					}
					if (importance < 0 || importance > 5) {
						showMessage(R.string.create_notification_channel, "channelImportance must be 0~5");
						return;
					}
					NotificationChannel channel = new NotificationChannel(channelId, channelName, NotificationManager.IMPORTANCE_DEFAULT);
					notificationManager.createNotificationChannel(channel);
					showMessage(R.string.create_notification_channel, channelName + "创建成功");
				} else {
					showMessage(R.string.create_notification_channel, "不支持创建通道");
				}
				break;
			case R.id.start_monitor_btn:
				//开始监控
				OHLPush.startNotificationMonitor();
				showMessage(R.string.start_monitor);
				break;
			case R.id.stop_monitor_btn:
				//停止监控
				OHLPush.stopNotificationMonitor();
				showMessage(R.string.stop_monitor);
				break;
			case R.id.setMaxNotificationCount:
				try {
					int count = Integer.parseInt(maxNotificationCountEdt.getText().toString());
					if (count <= 0) {
						return;
					}
					OHLPush.setNotificationMaxCount(count);
					showMessage(R.string.max_notification_count, "已设置最多显示通知数");
					break;
				} catch (Exception e) {
					showMessage(R.string.max_notification_count, "请检查您的数据格式是否为数字");
				}
				break;
			case R.id.set_care_top_event_btn:
				String eventsStr = careTopEventEdt.getText().toString();
				String[] eventStrs = eventsStr.split(",");
				if (eventStrs != null) {
					int size = eventStrs.length;
					if (size <= 0) {
						return;
					}
					int[] events = new int[size];
					for (int i = 0; i < eventStrs.length; i++) {
						try {
							int event = Integer.parseInt(eventStrs[i]);
							events[i] = event;
						} catch (NumberFormatException e) {
							e.printStackTrace();
						}
					}
					OHLPush.setCareTopEvents(events);
					showMessage(R.string.set_notification_event, "已设置触发事件");
				}
				break;
			case R.id.bind_custom_kv:
//				InputParamsDialog bindDialog = new InputParamsDialog(getActivity());
//				bindDialog.setDialogTitle(R.string.update_custom_key);
//				bindDialog.setDialogLeftBtn(R.string.input_cancel);
//				bindDialog.setDialogRightBtn(R.string.input_ok);
//				bindDialog.show();
//				bindDialog.getKeyEditText().setHint(R.string.custom_key);
//				bindDialog.getValueEditText().setHint(R.string.custom_value);
//				bindDialog.getKeyEditText().setInputType(EditorInfo.TYPE_CLASS_TEXT);
//				bindDialog.getValueEditText().setInputType(EditorInfo.TYPE_CLASS_TEXT);
//				bindDialog.getRightBtn().setOnClickListener(new View.OnClickListener() {
//					@Override
//					public void onClick(View v) {
//						String[] customK = bindDialog.getKeyEditText().getText().toString().split(",");
//						String[] customV = bindDialog.getValueEditText().getText().toString().split(",");
//						int count = Math.min(customK.length, customV.length);
//						Map<String, String> map = new HashMap<>();
//						for (int i = 0; i < count; i++) {
//							map.put(customK[i], customV[i]);
//						}
//						showMessage(R.string.update_custom_key, "更新参数：" + HashonHelper.fromObject(map));
//						OHLPush.bindPersonalizedParams(map, new OHLPushCallback<OHLPushResult>() {
//							@Override
//							public void onCallback(OHLPushResult data) {
//								showMessage(R.string.update_custom_key, "更新参数含义返回结果:" + HashonHelper.fromObject(data));
//							}
//						});
//						bindDialog.dismiss();
//					}
//				});
				break;
			case R.id.unbind_custom_kv:
//				InputDialog unbindDialog = new InputDialog(getActivity());
//				unbindDialog.setDialogTitle(R.string.delete_custom_key);
//				unbindDialog.setDialogLeftBtn(R.string.input_cancel);
//				unbindDialog.setDialogRightBtn(R.string.input_ok);
//				unbindDialog.show();
//				unbindDialog.getEditText().setHint(R.string.custom_key);
//				unbindDialog.getEditText().setInputType(EditorInfo.TYPE_CLASS_TEXT);
//				unbindDialog.getRightBtn().setOnClickListener(new View.OnClickListener() {
//					@Override
//					public void onClick(View v) {
//						String[] unBindCustomK = unbindDialog.getEditText().getText().toString().split(",");
//						showMessage(R.string.delete_custom_key, "删除参数含义：" + HashonHelper.fromObject(unBindCustomK));
//						OHLPush.unBindPersonalizedParams(unBindCustomK, new OHLPushCallback<OHLPushResult>() {
//							@Override
//							public void onCallback(OHLPushResult data) {
//								showMessage(R.string.delete_custom_key, "删除参数含义返回结果:" + HashonHelper.fromObject(data));
//							}
//						});
//						unbindDialog.dismiss();
//					}
//				});
				break;
			case R.id.delete_all_custom_key:
				showMessage(R.string.delete_all_custom_key);
//				OHLPush.clearPersonalizedParams(new OHLPushCallback<OHLPushResult>() {
//					@Override
//					public void onCallback(OHLPushResult data) {
//						showMessage(R.string.delete_all_custom_key, "清空所有参数含义返回结果:" + HashonHelper.fromObject(data));
//					}
//				});
				break;
			case R.id.but_gf_open:
//				OHLPush.setGeofenceStatus(true);
//				showMessage(R.string.gf_open);
				break;
			case R.id.but_gf_close:
//				OHLPush.setGeofenceStatus(false);
//				showMessage(R.string.gf_close);
				break;
			case R.id.but_gf_get:
//				OHLPush.getGeofenceStatus(new OHLPushCallback<Boolean>() {
//					@Override
//					public void onCallback(Boolean aBoolean) {
//						showMessage(R.string.get_gf_states, "GeofenceStatus:" + aBoolean);
//					}
//				});
				break;
			case R.id.but_delete_gf_id:
//				String id = deleteGfidEdt.getText().toString();
//				if (!TextUtils.isEmpty(id)) {
//					OHLPush.deleteGeofence(id);
//					showMessage(R.string.delete_gf_id, "删除围栏id:" + id);
//				} else {
//					showMessage(R.string.delete_gf_id, "围栏id为空");
//				}
				break;
			case R.id.strengthenConnectAbility_cb:
				OHLPush.controlSCA(strengthenConnectAbilityCb.isChecked());
				showMessage(R.string.strengthenConnectAbility, "已设置是否强化网络监听为：" + strengthenConnectAbilityCb.isChecked());
				break;
		}
	}


	private void showMessage(int apiNameId) {
		String apiName = requireContext().getString(apiNameId);
		((SettingFragmentPageActivity) getActivity()).upDateMessage(apiName, apiName + " 成功");
	}

	private void showMessage(int apiNameId, String message) {
		String apiName = requireContext().getString(apiNameId);
		((SettingFragmentPageActivity) getActivity()).upDateMessage(apiName, message);
	}

}