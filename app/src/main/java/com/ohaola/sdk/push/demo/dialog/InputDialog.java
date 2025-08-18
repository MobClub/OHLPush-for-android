package com.ohaola.sdk.push.demo.dialog;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.InputFilter;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.Window;
import android.view.inputmethod.EditorInfo;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.LinearLayout.LayoutParams;
import android.widget.TextView;

import com.ohaola.sdk.push.demo.R;
import com.ohaola.sdk.push.demo.utils.SizeHelper;
import com.mob.tools.gui.RoundRectLayout;
import com.mob.tools.utils.ResHelper;

public class InputDialog extends Dialog implements OnClickListener {
	private int dialogTitle;
	private int btnText;
	private int btnLeftText;
	private int btnRightText;
	private int tvTipsText;
	private LinearLayout linear;
	private TextView titleView;
	private EditText editText;
	private Button btn;
	private Button btnRight;
	private Button btnLeft;
	private TextView tvTips;


	public InputDialog(Context context) {
		super(context);
	}

	public InputDialog(Context context, int themeid) {
		super(context, themeid);
	}

	/**
	 * 设置dialog标题
	 */
	public void setDialogTitle(int title) {
		this.dialogTitle = title;
	}

	/**
	 * 设置dialog主按钮
	 */
	public void setDialogBtn(int btnText) {
		this.btnText = btnText;
	}

	/**
	 * 设置dialog左按钮
	 */
	public void setDialogLeftBtn(int btnLeftText) {
		this.btnLeftText = btnLeftText;
	}

	/**
	 * 设置dialog右按钮
	 */
	public void setDialogRightBtn(int btnRightText) {
		this.btnRightText = btnRightText;
	}

	public Button getRightBtn() {
		return btnRight;
	}

	public EditText getEditText() {
		return editText;
	}

	public TextView getTvTips() {
		return tvTips;
	}

	public void setTvTipsText(int tvTipsText) {
		this.tvTipsText = tvTipsText;
	}

	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		requestWindowFeature(Window.FEATURE_NO_TITLE);
		getWindow().setBackgroundDrawableResource(android.R.color.transparent);
		initView();
		RoundRectLayout roundLayout = new RoundRectLayout(getContext());
		roundLayout.setRound(30.0f);
		roundLayout.addView(linear);
		setContentView(roundLayout);
	}

	@SuppressLint("ClickableViewAccessibility")
	private void initView() {
		SizeHelper.prepare(getContext().getApplicationContext());
		linear = new LinearLayout(getContext());
		linear.setOrientation(LinearLayout.VERTICAL);
		linear.setGravity(Gravity.CENTER);
		linear.setBackgroundColor(Color.WHITE);
		LayoutParams lp = new LayoutParams(ResHelper.getScreenWidth(getContext()) / 4 * 3, LayoutParams.WRAP_CONTENT);
		int padding = SizeHelper.fromPxWidth(15);
		linear.setLayoutParams(lp);
		if (dialogTitle != 0) {
			titleView = new TextView(getContext());
			LayoutParams titleViewParams = new LayoutParams(LayoutParams.WRAP_CONTENT, LayoutParams.WRAP_CONTENT);
			titleViewParams.topMargin = padding * 2;
			titleView.setLayoutParams(titleViewParams);
			padding = SizeHelper.fromPxWidth(15);
			titleView.setGravity(Gravity.CENTER);
			titleView.setBackgroundColor(Color.WHITE);
			titleView.setText(dialogTitle);
			titleView.setTextColor(0xff333333);
			titleView.setTextSize(TypedValue.COMPLEX_UNIT_PX, SizeHelper.fromPxWidth(26));
			titleView.setGravity(Gravity.CENTER);
			titleView.setTypeface(Typeface.DEFAULT_BOLD);
			linear.addView(titleView);
		}

		editText = new EditText(getContext());
		LayoutParams textViewParams = new LayoutParams(LayoutParams.MATCH_PARENT,
				SizeHelper.fromPxWidth(60));
		textViewParams.setMargins(padding, padding * 2, padding, 0);
		editText.setHint(R.string.please_input_content);
		editText.setLayoutParams(textViewParams);
		editText.setTextColor(0xff333333);
		editText.setSingleLine(true);
		InputFilter[] filter = {new InputFilter.LengthFilter(15)};
		editText.setFilters(filter);
		editText.setInputType(EditorInfo.TYPE_CLASS_PHONE);
		editText.setBackgroundResource(R.drawable.bg_input);
		editText.setTextSize(TypedValue.COMPLEX_UNIT_PX, SizeHelper.fromPxWidth(20));
		linear.addView(editText);

		tvTips = new TextView(getContext());
		textViewParams = new LayoutParams(LayoutParams.MATCH_PARENT,
				LayoutParams.WRAP_CONTENT);
		textViewParams.setMargins(padding, padding / 2, padding, 0);
		tvTips.setLayoutParams(textViewParams);
		tvTips.setTextColor(0xFFFF0000);
		tvTips.setTextSize(TypedValue.COMPLEX_UNIT_PX, SizeHelper.fromPxWidth(10));
		linear.addView(tvTips);
		tvTips.setVisibility(View.INVISIBLE);
		if (tvTipsText > 0) {
			tvTips.setText(tvTipsText);
		}

		if (btnText != 0 || btnLeftText != 0 || btnRightText != 0) {
			View lineHorizontal = new View(getContext());
			LayoutParams lineHorizontalParams = new LayoutParams(LayoutParams.MATCH_PARENT,
					SizeHelper.fromPxWidth(1));
			lineHorizontalParams.setMargins(0, padding * 3, 0, 0);
			lineHorizontal.setLayoutParams(lineHorizontalParams);
			lineHorizontal.setBackgroundColor(0XffE6E6EC);
			linear.addView(lineHorizontal);
		}

		if (btnText != 0) {
			btn = new Button(getContext());
			lp = new LayoutParams(LayoutParams.MATCH_PARENT, LayoutParams.WRAP_CONTENT);
			btn.setLayoutParams(lp);
			padding = SizeHelper.fromPxWidth(15);
			btn.setPadding(0, padding, 0, padding);
			btn.setText(btnText);
			btn.setTextColor(0xff2975fe);
			btn.setTextSize(TypedValue.COMPLEX_UNIT_PX, SizeHelper.fromPxWidth(24));
			btn.setBackgroundColor(Color.WHITE);
			btn.setOnTouchListener(new View.OnTouchListener() {
				public boolean onTouch(View v, MotionEvent event) {
					if (event.getAction() == MotionEvent.ACTION_DOWN) {
						v.setBackgroundColor(0xffe8e8e8);
					} else if (event.getAction() == MotionEvent.ACTION_UP) {
						v.setBackgroundColor(Color.WHITE);
					}
					return false;
				}
			});
			btn.setOnClickListener(new View.OnClickListener() {
				public void onClick(View v) {
					dismiss();
				}
			});
			linear.addView(btn, lp);
		}

		if (btnRightText != 0 && btnLeftText != 0) {
			LinearLayout btnLinear = new LinearLayout(getContext());
			btnLinear.setOrientation(LinearLayout.HORIZONTAL);
			lp = new LayoutParams(LayoutParams.MATCH_PARENT, LayoutParams.WRAP_CONTENT);
			btnLinear.setLayoutParams(lp);

			btnLeft = new Button(getContext());
			LayoutParams btnLeftParams = new LayoutParams(0, SizeHelper.fromPxWidth(65), 1);
			btnLeftParams.rightMargin = SizeHelper.fromPxWidth(1);
			btnLeft.setLayoutParams(btnLeftParams);
			padding = SizeHelper.fromPxWidth(12);
			btnLeft.setPadding(padding, padding, padding, padding);
			btnLeft.setBackgroundColor(Color.WHITE);
			btnLeft.setText(btnLeftText);
			btnLeft.setTextColor(0xff2975fe);
			btnLeft.setTextSize(TypedValue.COMPLEX_UNIT_PX, SizeHelper.fromPxWidth(24));
			btnLeft.setOnTouchListener(new View.OnTouchListener() {
				public boolean onTouch(View v, MotionEvent event) {
					if (event.getAction() == MotionEvent.ACTION_DOWN) {
						v.setBackgroundColor(0xffe8e8e8);
					} else if (event.getAction() == MotionEvent.ACTION_UP) {
						v.setBackgroundColor(Color.WHITE);
					}
					return false;
				}
			});
			btnLeft.setOnClickListener(new View.OnClickListener() {
				public void onClick(View v) {
					dismiss();
				}
			});
			btnLinear.addView(btnLeft);

			View lineVertical = new View(getContext());
			LayoutParams lineVerticalParams = new LayoutParams(SizeHelper.fromPxWidth(1),
					LayoutParams.MATCH_PARENT);
			lineVertical.setLayoutParams(lineVerticalParams);
			lineVertical.setBackgroundColor(0XffE6E6EC);
			btnLinear.addView(lineVertical);

			btnRight = new Button(getContext());
			LayoutParams btnRightParams = new LayoutParams(0, SizeHelper.fromPxWidth(65), 1);
			btnRightParams.rightMargin = SizeHelper.fromPxWidth(1);
			btnRight.setLayoutParams(btnRightParams);
			btnRight.setPadding(padding, padding, padding, padding);
			btnRight.setBackgroundColor(Color.WHITE);
			btnRight.setId(ResHelper.getIdRes(getContext(), "btn_right"));
			btnRight.setText(btnRightText);
			btnRight.setTextColor(0xff2975fe);
			btnRight.setTextSize(TypedValue.COMPLEX_UNIT_PX, SizeHelper.fromPxWidth(24));
			btnRight.setOnClickListener(new View.OnClickListener() {
				public void onClick(View v) {
					dismiss();
				}
			});
			btnRight.setOnTouchListener(new View.OnTouchListener() {
				public boolean onTouch(View v, MotionEvent event) {
					if (event.getAction() == MotionEvent.ACTION_DOWN) {
						v.setBackgroundColor(0xffe8e8e8);
					} else if (event.getAction() == MotionEvent.ACTION_UP) {
						v.setBackgroundColor(Color.WHITE);
					}
					return false;
				}
			});
			btnLinear.addView(btnRight);

			linear.addView(btnLinear);
		}
	}

	@Override
	public void setOnDismissListener(OnDismissListener listener) {
		super.setOnDismissListener(listener);
	}

	@Override
	public void onClick(View v) {
		if (btn == v || btnLeft == v) {
			dismiss();
		}
	}
}


