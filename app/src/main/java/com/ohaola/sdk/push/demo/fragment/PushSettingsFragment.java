package com.ohaola.sdk.push.demo.fragment;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.widget.EditText;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;


import com.ohaola.sdk.push.OHLPush;
import com.ohaola.sdk.push.OHLPushCallback;
import com.ohaola.sdk.push.OHLPushLocalNotification;
import com.ohaola.sdk.push.OHLPushResult;
import com.ohaola.sdk.push.demo.R;
import com.ohaola.sdk.push.demo.SettingFragmentPageActivity;
import com.ohaola.sdk.push.demo.dialog.InputDialog;
import com.mob.tools.utils.ResHelper;

public class PushSettingsFragment extends Fragment implements View.OnClickListener {
	private EditText badgeEdt,languageEdt;

	@Override
	public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
		return inflater.inflate(R.layout.fragment_push_settings, container, false);
	}

	@Override
	public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
		super.onViewCreated(view, savedInstanceState);
		view.findViewById(R.id.setLargeIcon).setOnClickListener(this);
		view.findViewById(R.id.removeLargeIcon).setOnClickListener(this);
		view.findViewById(R.id.setIcon).setOnClickListener(this);
		view.findViewById(R.id.removeIcon).setOnClickListener(this);
		view.findViewById(R.id.hiddenNotification).setOnClickListener(this);
		view.findViewById(R.id.showNotification).setOnClickListener(this);
		view.findViewById(R.id.bindMobile).setOnClickListener(this);
		view.findViewById(R.id.getMobile).setOnClickListener(this);
		view.findViewById(R.id.restartPush).setOnClickListener(this);
		view.findViewById(R.id.stopPush).setOnClickListener(this);
		view.findViewById(R.id.isStopPush).setOnClickListener(this);
		view.findViewById(R.id.setAlias).setOnClickListener(this);
		view.findViewById(R.id.deleteAlias).setOnClickListener(this);
		view.findViewById(R.id.getAlias).setOnClickListener(this);
		view.findViewById(R.id.addTags).setOnClickListener(this);
		view.findViewById(R.id.deleteTags).setOnClickListener(this);
		view.findViewById(R.id.getTags).setOnClickListener(this);
		view.findViewById(R.id.clearTags).setOnClickListener(this);
		view.findViewById(R.id.showBadge).setOnClickListener(this);
		view.findViewById(R.id.notShowBadge).setOnClickListener(this);
		view.findViewById(R.id.getShowBadge).setOnClickListener(this);
		view.findViewById(R.id.setBadge).setOnClickListener(this);
		view.findViewById(R.id.btnSendLocal).setOnClickListener(this);
		view.findViewById(R.id.btnRemoveLocal).setOnClickListener(this);
		view.findViewById(R.id.btnClearLocal).setOnClickListener(this);
		view.findViewById(R.id.btnClearAll).setOnClickListener(this);
		view.findViewById(R.id.btnClearBadge).setOnClickListener(this);
		view.findViewById(R.id.setLanguage).setOnClickListener(this);
		languageEdt = view.findViewById(R.id.languageEdt);
		badgeEdt = view.findViewById(R.id.badgeEdt);
	}

	@Override
	public void onClick(View v) {
		switch (v.getId()) {
			case R.id.setLargeIcon:
				OHLPush.setNotifyLargeIcon(R.mipmap.ic_launcher);
				showMessage(R.string.set_large_icon);

				break;
			case R.id.removeLargeIcon:
				OHLPush.setNotifyLargeIcon(-1);
				showMessage(R.string.remove_large_icon);

				break;
			case R.id.setIcon:
				OHLPush.setNotifyIcon(R.raw.raw_img);
				showMessage(R.string.setIcon);

				break;
			case R.id.removeIcon:
				OHLPush.setNotifyIcon(0);
				showMessage(R.string.removeIcon);

				break;
			case R.id.hiddenNotification:
				OHLPush.setAppForegroundHiddenNotification(true);
				showMessage(R.string.set_forground_hidden_notification);

				break;
			case R.id.showNotification:
				OHLPush.setAppForegroundHiddenNotification(false);
				showMessage(R.string.set_forground_show_notification);

				break;
			case R.id.bindMobile:
				final InputDialog inputDialog = new InputDialog(getActivity());
				inputDialog.setDialogTitle(R.string.bind_mobile);
				inputDialog.setDialogLeftBtn(R.string.input_cancel);
				inputDialog.setDialogRightBtn(R.string.input_ok);
				inputDialog.setTvTipsText(R.string.tips_input_correct_mobile);
				inputDialog.show();
				inputDialog.getRightBtn().setOnClickListener(new View.OnClickListener() {
					@Override
					public void onClick(View v) {
						String content = inputDialog.getEditText().getText().toString();
						inputDialog.getTvTips().setVisibility(View.INVISIBLE);
						showMessage(R.string.bind_mobile, String.valueOf(content));
						OHLPush.bindPhoneNum(content, new OHLPushCallback<Boolean>() {
							@Override
							public void onCallback(Boolean aBoolean) {
								showMessage(R.string.bind_mobile, "绑定手机号:" + aBoolean);
							}
						});
						inputDialog.dismiss();
					}
				});

				break;
			case R.id.getMobile:
				OHLPush.getPhoneNum(new OHLPushCallback<String>() {
					@Override
					public void onCallback(String data) {
						showMessage(R.string.get_mobile, "手机号：" + data);
					}
				});

				break;
			case R.id.restartPush:
				OHLPush.restartPush();
				showMessage(R.string.restart_push);

				break;
			case R.id.stopPush:
				OHLPush.stopPush();
				showMessage(R.string.stop_push);

				break;
			case R.id.isStopPush:
				OHLPush.isPushStopped(new OHLPushCallback<Boolean>() {
					@Override
					public void onCallback(Boolean aBoolean) {
						showMessage(R.string.is_stop_push, String.valueOf(aBoolean));
					}
				});

				break;
			case R.id.setAlias:
				final InputDialog inputDialog1 = new InputDialog(getActivity());
				inputDialog1.setDialogTitle(R.string.set_alias);
				inputDialog1.setDialogLeftBtn(R.string.input_cancel);
				inputDialog1.setDialogRightBtn(R.string.input_ok);
				inputDialog1.show();
				inputDialog1.getEditText().setInputType(EditorInfo.TYPE_CLASS_TEXT);
				inputDialog1.getRightBtn().setOnClickListener(new View.OnClickListener() {
					@Override
					public void onClick(View v) {
						String content = inputDialog1.getEditText().getText().toString();
						if (!TextUtils.isEmpty(content)) {
							OHLPush.setAlias(content);
							showMessage(R.string.set_alias, content);
							inputDialog1.dismiss();
						}
					}
				});

				break;
			case R.id.deleteAlias:
				OHLPush.deleteAlias();
				showMessage(R.string.delete_alias);
				break;
			case R.id.getAlias:
				OHLPush.getAlias();
				showMessage(R.string.get_alias);
				break;
			case R.id.addTags:
				final InputDialog inputDialog2 = new InputDialog(getActivity());
				inputDialog2.setDialogTitle(R.string.add_tags);
				inputDialog2.setDialogLeftBtn(R.string.input_cancel);
				inputDialog2.setDialogRightBtn(R.string.input_ok);
				inputDialog2.show();
				inputDialog2.getEditText().setInputType(EditorInfo.TYPE_CLASS_TEXT);
				inputDialog2.getRightBtn().setOnClickListener(new View.OnClickListener() {
					@Override
					public void onClick(View v) {
						String content = inputDialog2.getEditText().getText().toString();
						if (!TextUtils.isEmpty(content)) {
							OHLPush.addTags(new String[]{content});
							showMessage(R.string.add_tags, content);
							inputDialog2.dismiss();
						}
					}
				});
				break;
			case R.id.deleteTags:
				final InputDialog inputDialog3 = new InputDialog(getActivity());
				inputDialog3.setDialogTitle(R.string.delete_tags);
				inputDialog3.setDialogLeftBtn(R.string.input_cancel);
				inputDialog3.setDialogRightBtn(R.string.input_ok);
				inputDialog3.show();
				inputDialog3.getEditText().setInputType(EditorInfo.TYPE_CLASS_TEXT);
				inputDialog3.getRightBtn().setOnClickListener(new View.OnClickListener() {
					@Override
					public void onClick(View v) {
						String content = inputDialog3.getEditText().getText().toString();
						if (!TextUtils.isEmpty(content)) {
							OHLPush.deleteTags(new String[]{content});
							showMessage(R.string.add_tags, content);
							inputDialog3.dismiss();
						}
					}
				});
				break;
			case R.id.getTags:
				OHLPush.getTags();
				showMessage(R.string.get_tags);
				break;
			case R.id.clearTags:
				OHLPush.cleanTags();
				showMessage(R.string.clear_tags);
				break;
			case R.id.showBadge:
				OHLPush.setShowBadge(true);
				showMessage(R.string.show_badge);
				break;
			case R.id.notShowBadge:
				OHLPush.setShowBadge(false);
				showMessage(R.string.not_show_badge);
				break;
			case R.id.getShowBadge:
				OHLPush.getShowBadge(new OHLPushCallback<Boolean>() {
					@Override
					public void onCallback(Boolean data) {
						showMessage(R.string.get_show_badge, "角标状态：" + data);
					}
				});
				break;
			case R.id.setBadge:
				int badge = -1;
				try {
					badge = Integer.parseInt(badgeEdt.getText().toString());
				} catch (Throwable e) {
					e.printStackTrace();
				}
				if (badge >= 0) {
					OHLPush.setBadgeCounts(badge);
					showMessage(R.string.set_badge, "设置角标数：" + badge);
				} else {
					showMessage(R.string.set_badge, "请正确设置角标数！！！");
				}
				break;

			case R.id.btnSendLocal:
				final InputDialog inputDialog4 = new InputDialog(getActivity());
				inputDialog4.setDialogTitle(R.string.send_local);
				inputDialog4.setDialogLeftBtn(R.string.input_cancel);
				inputDialog4.setDialogRightBtn(R.string.input_ok);
				inputDialog4.show();
				inputDialog4.getEditText().setInputType(EditorInfo.TYPE_CLASS_NUMBER);
				inputDialog4.getRightBtn().setOnClickListener(new View.OnClickListener() {
					@Override
					public void onClick(View v) {
						String content = inputDialog4.getEditText().getText().toString();
						if (!TextUtils.isEmpty(content)) {
							OHLPushLocalNotification localNotification = new OHLPushLocalNotification();
							localNotification.setNotificationId(Integer.valueOf(content));
							localNotification.setContent("本地推送通知内容，notificationId：" + content);
							localNotification.setTitle("本地推送通知标题");
							OHLPush.sendLocalNotification(localNotification, new OHLPushCallback<OHLPushResult>() {
								@Override
								public void onCallback(OHLPushResult data) {
									showMessage(R.string.send_local, data != null && data.code == 0 ? "成功" : data.msg);
								}
							});
							inputDialog4.dismiss();
						}
					}
				});

				break;
			case R.id.btnRemoveLocal:
				final InputDialog inputDialog5 = new InputDialog(getActivity());
				inputDialog5.setDialogTitle(R.string.remove_local);
				inputDialog5.setDialogLeftBtn(R.string.input_cancel);
				inputDialog5.setDialogRightBtn(R.string.input_ok);
				inputDialog5.show();
				inputDialog5.getEditText().setInputType(EditorInfo.TYPE_CLASS_NUMBER);
				inputDialog5.getRightBtn().setOnClickListener(new View.OnClickListener() {
					@Override
					public void onClick(View v) {
						String content = inputDialog5.getEditText().getText().toString();
						if (!TextUtils.isEmpty(content)) {
//
							OHLPush.removeLocalNotification(Integer.valueOf(content), new OHLPushCallback<Boolean>() {
								@Override
								public void onCallback(Boolean data) {
									showMessage(R.string.remove_local, String.valueOf(data));
								}
							});
							inputDialog5.dismiss();
						}
					}
				});

				break;
			case R.id.btnClearLocal:
				OHLPush.clearLocalNotifications(new OHLPushCallback<Boolean>() {
					@Override
					public void onCallback(Boolean data) {
						showMessage(R.string.clear_local, "清除本地通知:" + data);
					}
				});
				break;
			case R.id.btnClearAll: {
				OHLPush.clearAllNotification();
				showMessage(R.string.clear_all);
			}
			break;
			case R.id.btnClearBadge: {
				OHLPush.setBadgeCounts(0);
				showMessage(R.string.clear_badge);
			}
			break;
			case R.id.setLanguage:
				String language = languageEdt.getText().toString();
				showMessage(R.string.set_language, "language:" + language);
				OHLPush.setUserLanguage(language);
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