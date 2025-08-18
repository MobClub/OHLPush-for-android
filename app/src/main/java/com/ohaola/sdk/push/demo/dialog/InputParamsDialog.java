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
import android.view.Window;
import android.view.inputmethod.EditorInfo;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.ohaola.sdk.push.demo.R;
import com.ohaola.sdk.push.demo.utils.SizeHelper;
import com.mob.tools.gui.RoundRectLayout;
import com.mob.tools.utils.ResHelper;

public class InputParamsDialog extends Dialog implements View.OnClickListener {
	public InputParamsDialog(@NonNull Context context) {
		super(context);
	}
	private int dialogTitle;
	private int btnText;
	private int btnLeftText;
	private int btnRightText;
	private int tvTipsText;
	private LinearLayout linear;
	private TextView titleView;
	private EditText keyEditText,valueEditText;
	private Button btn;
	private Button btnRight;
	private Button btnLeft;
	private TextView tvTips;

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

	public EditText getKeyEditText() {
		return keyEditText;
	}

	public EditText getValueEditText() {
		return valueEditText;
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
		LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(ResHelper.getScreenWidth(getContext()) / 4 * 3, LinearLayout.LayoutParams.WRAP_CONTENT);
		int padding = SizeHelper.fromPxWidth(15);
		linear.setLayoutParams(lp);
		if (dialogTitle != 0) {
			titleView = new TextView(getContext());
			LinearLayout.LayoutParams titleViewParams = new LinearLayout.LayoutParams(LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT);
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

		keyEditText = new EditText(getContext());
		LinearLayout.LayoutParams textViewParams = new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT,
				SizeHelper.fromPxWidth(60));
		textViewParams.setMargins(padding, padding * 2, padding, 0);
		keyEditText.setHint(R.string.please_input_content);
		keyEditText.setLayoutParams(textViewParams);
		keyEditText.setTextColor(0xff333333);
		keyEditText.setSingleLine(true);
//		InputFilter[] filter = {new InputFilter.LengthFilter(15)};
//		keyEditText.setFilters(filter);
		keyEditText.setInputType(EditorInfo.TYPE_CLASS_PHONE);
		keyEditText.setBackgroundResource(R.drawable.bg_input);
		keyEditText.setTextSize(TypedValue.COMPLEX_UNIT_PX, SizeHelper.fromPxWidth(20));
		linear.addView(keyEditText);


		valueEditText = new EditText(getContext());
		LinearLayout.LayoutParams valueTextViewParams = new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT,
				SizeHelper.fromPxWidth(60));
		valueTextViewParams.setMargins(padding, padding * 2, padding, 0);
		valueEditText.setHint(R.string.please_input_content);
		valueEditText.setLayoutParams(valueTextViewParams);
		valueEditText.setTextColor(0xff333333);
		valueEditText.setSingleLine(true);
//		InputFilter[] valueFilter = {new InputFilter.LengthFilter(15)};
//		valueEditText.setFilters(valueFilter);
		valueEditText.setInputType(EditorInfo.TYPE_CLASS_PHONE);
		valueEditText.setBackgroundResource(R.drawable.bg_input);
		valueEditText.setTextSize(TypedValue.COMPLEX_UNIT_PX, SizeHelper.fromPxWidth(20));
		linear.addView(valueEditText);

		tvTips = new TextView(getContext());
		textViewParams = new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT,
				LinearLayout.LayoutParams.WRAP_CONTENT);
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
			LinearLayout.LayoutParams lineHorizontalParams = new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT,
					SizeHelper.fromPxWidth(1));
			lineHorizontalParams.setMargins(0, padding * 3, 0, 0);
			lineHorizontal.setLayoutParams(lineHorizontalParams);
			lineHorizontal.setBackgroundColor(0XffE6E6EC);
			linear.addView(lineHorizontal);
		}

		if (btnText != 0) {
			btn = new Button(getContext());
			lp = new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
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
			lp = new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
			btnLinear.setLayoutParams(lp);

			btnLeft = new Button(getContext());
			LinearLayout.LayoutParams btnLeftParams = new LinearLayout.LayoutParams(0, SizeHelper.fromPxWidth(65), 1);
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
			LinearLayout.LayoutParams lineVerticalParams = new LinearLayout.LayoutParams(SizeHelper.fromPxWidth(1),
					LinearLayout.LayoutParams.MATCH_PARENT);
			lineVertical.setLayoutParams(lineVerticalParams);
			lineVertical.setBackgroundColor(0XffE6E6EC);
			btnLinear.addView(lineVertical);

			btnRight = new Button(getContext());
			LinearLayout.LayoutParams btnRightParams = new LinearLayout.LayoutParams(0, SizeHelper.fromPxWidth(65), 1);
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
