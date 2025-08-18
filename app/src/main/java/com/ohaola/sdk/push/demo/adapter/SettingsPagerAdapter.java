package com.ohaola.sdk.push.demo.adapter;

import android.app.Activity;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentPagerAdapter;

import com.ohaola.sdk.push.demo.fragment.BasicSettingsFragment;
import com.ohaola.sdk.push.demo.fragment.PushSettingsFragment;
import com.ohaola.sdk.push.demo.fragment.AdvancedSettingsFragment;

public class SettingsPagerAdapter extends FragmentPagerAdapter {
	private String[] titles = new String[]{"基础设置", "推送设置", "高级设置"};

	public SettingsPagerAdapter(@NonNull Activity activity) {
		super(((FragmentActivity) activity).getSupportFragmentManager(),
				FragmentPagerAdapter.BEHAVIOR_RESUME_ONLY_CURRENT_FRAGMENT);
	}

	@NonNull
	@Override
	public Fragment getItem(int position) {
		switch (position) {
			case 0:
				return new BasicSettingsFragment();
			case 1:
				return new PushSettingsFragment();
			case 2:
				return new AdvancedSettingsFragment();
			default:
				return new BasicSettingsFragment();
		}
	}

	@Override
	public CharSequence getPageTitle(int position) {
		return titles[position];
	}

	@Override
	public int getCount() {
		return titles.length;
	}
}