package com.ohaola.sdk.push.demo;

import android.os.Bundle;
import android.os.Looper;
import android.view.View;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.fragment.app.FragmentActivity;
import androidx.viewpager.widget.ViewPager;

import com.ohaola.sdk.push.demo.adapter.SettingsPagerAdapter;

public class SettingFragmentPageActivity extends FragmentActivity {
	private ViewPager viewPager;
	private final String[] tabTitles = new String[]{"基础设置", "推送设置", "高级设置"};
	private TextView messageText, apiText;

	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.activity_setting_fragment_page);
		getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_ADJUST_PAN);

		TextView tvTitle = findViewById(R.id.tvTitle);
		tvTitle.setText(R.string.setting_title);
		messageText = findViewById(R.id.push_text);
		apiText = findViewById(R.id.push_api);
		findViewById(R.id.ivBack).setOnClickListener(v -> finish());

		// 初始化ViewPager和TabLayout
		viewPager = findViewById(R.id.viewPager);
		LinearLayout tabLayout = findViewById(R.id.tabLayout);

		// 初始化标签页
		for (int i = 0; i < tabLayout.getChildCount(); i++) {
			View tabView = tabLayout.getChildAt(i);
			TextView tabText = tabView.findViewById(R.id.tab_text);
			tabText.setText(tabTitles[i]);
			final int position = i;
			tabView.setOnClickListener(v -> viewPager.setCurrentItem(position));
		}

		// 设置适配器
		SettingsPagerAdapter adapter = new SettingsPagerAdapter(this);
		viewPager.setAdapter(adapter);

		// 更新第一个标签页的选中状态
		updateTabSelection(0);

		// 添加页面切换监听
		viewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() {
			@Override
			public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
			}

			@Override
			public void onPageSelected(int position) {
				// 更新标签页选中状态
				updateTabSelection(position);
			}

			@Override
			public void onPageScrollStateChanged(int state) {
			}
		});
	}

	// 更新标签页选中状态
	private void updateTabSelection(int selectedPosition) {
		LinearLayout tabLayout = findViewById(R.id.tabLayout);
		for (int i = 0; i < tabLayout.getChildCount(); i++) {
			View tabView = tabLayout.getChildAt(i);
			tabView.setSelected(i == selectedPosition);
		}
	}

	public void upDateMessage(String api, String text) {
		if (Looper.myLooper() != Looper.getMainLooper()) {
			runOnUiThread(new Runnable() {
				@Override
				public void run() {
					apiText.setText("API:" + api);
					messageText.setText(text);
				}
			});
		}else {
			apiText.setText("API:" + api);
			messageText.setText(text);
		}
	}

}