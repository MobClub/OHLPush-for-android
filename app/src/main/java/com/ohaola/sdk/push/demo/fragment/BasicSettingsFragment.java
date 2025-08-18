package com.ohaola.sdk.push.demo.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.mob.MobSDK;
import com.ohaola.sdk.push.OHLPush;
import com.ohaola.sdk.push.OHLPushCallback;
import com.ohaola.sdk.push.demo.R;
import com.ohaola.sdk.push.demo.SettingFragmentPageActivity;
import com.mob.tools.utils.ResHelper;

public class BasicSettingsFragment extends Fragment implements View.OnClickListener {
	private EditText tokenEdt, channelEdt, channelTokenEdt;

	@Override
	public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
		return inflater.inflate(R.layout.fragment_basic_settings, container, false);
	}

	@Override
	public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
		super.onViewCreated(view, savedInstanceState);
		view.findViewById(R.id.setPolicy_true).setOnClickListener(this);
		view.findViewById(R.id.setPolicy_false).setOnClickListener(this);
		view.findViewById(R.id.getRid).setOnClickListener(this);
		view.findViewById(R.id.getDeviceToken).setOnClickListener(this);
		view.findViewById(R.id.check_tcp_btn).setOnClickListener(this);
		view.findViewById(R.id.isNotificationsEnabled).setOnClickListener(this);
		view.findViewById(R.id.setToken).setOnClickListener(this);
		view.findViewById(R.id.set_channel_token).setOnClickListener(this);
		view.findViewById(R.id.setSite_xjp).setOnClickListener(this);
		view.findViewById(R.id.setSite_cn).setOnClickListener(this);
		tokenEdt = view.findViewById(R.id.tokenEdt);
		channelEdt = view.findViewById(R.id.channelEdt);
		channelTokenEdt = view.findViewById(R.id.channel_tokenEdt);
	}

	@Override
	public void onClick(View v) {
		switch (v.getId()) {
			case R.id.setPolicy_true:
				showMessage(R.string.set_policy_true);
				MobSDK.submitPolicyGrantResult(true);
				break;
			case R.id.setPolicy_false:
				showMessage(ResHelper.getStringRes(getActivity(), "set_policy_false"));
				MobSDK.submitPolicyGrantResult(false);
				break;
			case R.id.getRid:
				int getRid = ResHelper.getStringRes(getActivity(), "get_rid");
				showMessage(getRid);
				OHLPush.getRegistrationId(new OHLPushCallback<String>() {
					@Override
					public void onCallback(String s) {
						showMessage(getRid, s);
					}
				});
				break;
			case R.id.getDeviceToken:
				int getDeviceToken = ResHelper.getStringRes(getActivity(), "get_device_token");
				showMessage(getDeviceToken);
				OHLPush.getDeviceToken(new OHLPushCallback<String>() {
					@Override
					public void onCallback(String s) {
						showMessage(getDeviceToken, s);
					}
				});
				break;
			case R.id.check_tcp_btn:
				int checkTcpStatus = ResHelper.getStringRes(getActivity(), "check_tcp_status");
				showMessage(checkTcpStatus);
				OHLPush.checkTcpStatus(new OHLPushCallback() {
					@Override
					public void onCallback(Object o) {
						showMessage(checkTcpStatus, String.valueOf(o));
					}
				});
				break;
			case R.id.isNotificationsEnabled:
				int isNotificationsEnabled = ResHelper.getStringRes(getActivity(), "isNotificationsEnabled");
				showMessage(isNotificationsEnabled);
				OHLPush.isNotificationsEnabled(new OHLPushCallback<Boolean>() {
					@Override
					public void onCallback(Boolean aBoolean) {
						showMessage(isNotificationsEnabled, String.valueOf(aBoolean));
					}
				});
				break;
			case R.id.setToken:
				String token = tokenEdt.getText().toString();
				int set_Token = ResHelper.getStringRes(getActivity(), "set_Token");
				showMessage(set_Token, "Token:" + token);
				OHLPush.setDeviceTokenByUser(token);
				break;
			case R.id.set_channel_token:
				String channel = channelEdt.getText().toString();
				String channelToken = channelTokenEdt.getText().toString();
				int setChannelToken = ResHelper.getStringRes(getActivity(), "set_channel_Token");
				showMessage(setChannelToken, "Channel:" + channel + ",Token:" + channelToken);
				OHLPush.setDeviceTokenByUser(channel, channelToken);
				break;
			case R.id.setSite_cn:
//				OHLPush.setAppSiteName("");
//				int setSiteCn = ResHelper.getStringRes(getActivity(), "set_app_site_cn");
//				showMessage(setSiteCn, "成功");
				break;
			case R.id.setSite_xjp:
//				OHLPush.setAppSiteName(MobPush.SITE_SINGAPORE);
//				int setSiteXJP = ResHelper.getStringRes(getActivity(), "set_app_site_xjp");
//				showMessage(setSiteXJP, "成功");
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