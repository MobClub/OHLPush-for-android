package com.ohaola.sdk.push.demo.utils;

public class Consts {
	public static final int TYPE_NOTIFY_ARRIVER = 1;
	public static final int TYPE_NOTIFY_CLICK = 2;
	public static final int TYPE_CUSTOM_ARRIVER = 3;
	public static final int TYPE_TGA = 4;
	public static final int TYPE_ALIAS = 5;
	public static final int TYPE_GF = 6;
	public static final int TYPE_IN_APP_ARRIVER = 7;
	public static final int TYPE_IN_APP_SHOW = 8;
	public static final int TYPE_IN_APP_CLICK = 9;
	public static final int TYPE_COMMON = 10;

	public static String getTypeStr(int type) {
		switch (type) {
			case TYPE_NOTIFY_ARRIVER:
				return "通知到达";
			case TYPE_NOTIFY_CLICK:
				return "通知点击";
			case TYPE_CUSTOM_ARRIVER:
				return "透传消息到达";
			case TYPE_TGA:
				return "标签";
			case TYPE_ALIAS:
				return "别名";
			case TYPE_GF:
				return "地理围栏";
			case TYPE_IN_APP_ARRIVER:
				return "应用内消息到达";
			case TYPE_IN_APP_SHOW:
				return "应用内消息展示";
			case TYPE_IN_APP_CLICK:
				return "应用内消息点击";
			case TYPE_COMMON:
				return "普通消息";
		}
		return "";
	}
}
