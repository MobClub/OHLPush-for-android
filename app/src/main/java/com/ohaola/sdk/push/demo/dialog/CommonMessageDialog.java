package com.ohaola.sdk.push.demo.dialog;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;

import com.ohaola.sdk.push.demo.R;

public class CommonMessageDialog extends Dialog {
	private TextView tvMessage, titleView;
	private ImageView btnClose;
	private String message, title;

	public CommonMessageDialog(Context context) {
		super(context);
	}

	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		requestWindowFeature(Window.FEATURE_NO_TITLE);
		setContentView(R.layout.dialog_common_message);

		// 设置对话框背景为透明
		getWindow().setBackgroundDrawableResource(android.R.color.transparent);

		// 设置对话框宽度为屏幕宽度的80%
		WindowManager.LayoutParams params = getWindow().getAttributes();
		params.width = (int) (getContext().getResources().getDisplayMetrics().widthPixels * 0.85);
		getWindow().setAttributes(params);

		initViews();
		setupListeners();
		updateUI();
	}

	private void initViews() {
		tvMessage = findViewById(R.id.tv_message);
		int maxHeight = (int) (getContext().getResources().getDisplayMetrics().heightPixels * 0.5);
		tvMessage.setMaxHeight(maxHeight);
		btnClose = findViewById(R.id.btn_close);
		titleView = findViewById(R.id.tv_title);
	}

	private void setupListeners() {
		btnClose.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View v) {
				dismiss();
			}
		});
	}

	private void updateUI() {
		if (message != null) {
			tvMessage.setText(message);
		}
		if (!TextUtils.isEmpty(title)) {
			titleView.setText(title);
		}
	}

	public void setMessage(String message) {
		this.message = message;
		if (tvMessage != null) {
			tvMessage.setText(message);
		}
	}

	public void setDialogTitle(String titleStr) {
		title = titleStr;
		if (titleView != null) {
			titleView.setText(titleStr);
		}
	}

}