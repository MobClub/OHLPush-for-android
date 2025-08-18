package com.ohaola.sdk.push.demo;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.widget.Toast;

import com.mob.MobSDK;
import com.ohaola.sdk.push.OHLPushCustomNotification;
import com.ohaola.sdk.push.OHLPushNotifyMessage;
import com.ohaola.sdk.push.OHLPushTailorNotification;


/**
 * Created by jychen on 2018/4/3.
 */

public class CustomNotification extends OHLPushTailorNotification implements OHLPushCustomNotification {
    private static final String CHANNELID = "mobpush_notify";
    private static final String CHANNELNAME = "Channel";
    private Handler handler = new Handler(Looper.getMainLooper());

    @Override
    public Notification getNotification(final Context context, NotificationManager notificationManager, OHLPushNotifyMessage mobPushNotifyMessage) {
        handler.post(new Runnable() {
            @Override
            public void run() {
                Toast.makeText(context, "用户实现自定义通知-MobPushTailorNotification", Toast.LENGTH_SHORT).show();
            }
        });
        if (mobPushNotifyMessage == null) {
            return null;
        }

        //TODO 此处设置点击要启动的app
        PendingIntent pi = PendingIntent.getActivity(context, 1001, new Intent(context, MainActivity.class), PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
        //通知必须设置：小图标、标题、内容

        Notification.Builder builder = null;
        if (Build.VERSION.SDK_INT >= 26) {
            NotificationChannel notificationChannel = new NotificationChannel(CHANNELID,
                    CHANNELNAME, NotificationManager.IMPORTANCE_DEFAULT);
            notificationChannel.enableLights(true); //是否在桌面icon右上角展示小红点
            notificationChannel.setLightColor(Color.GREEN); //小红点颜色
            notificationChannel.setShowBadge(true); //是否在久按桌面图标时显示此渠道的通知
            notificationManager.createNotificationChannel(notificationChannel);
            builder = new Notification.Builder(MobSDK.getContext(), CHANNELID);
        } else {
            builder = new Notification.Builder(MobSDK.getContext());
        }

        if (Build.VERSION.SDK_INT >= 21) {
            builder.setSmallIcon(R.mipmap.default_ic_launcher);
        } else {
            builder.setSmallIcon(R.mipmap.ic_launcher);
        }

        String title = mobPushNotifyMessage.getTitle();
        String content = mobPushNotifyMessage.getContent();

        if (TextUtils.isEmpty(title)) {
            builder.setContentTitle(context.getString(R.string.app_name) + " DIY");
        } else {
            builder.setContentTitle(title + " DIY");
        }
        builder.setContentText(content);
        builder.setTicker(title);
        builder.setWhen(mobPushNotifyMessage.getTimestamp());
        if (Build.VERSION.SDK_INT >= 21) {
            builder.setColor(0xff000000);
        }
        builder.setContentIntent(pi);
        builder.setAutoCancel(true);

        boolean voice = mobPushNotifyMessage.isVoice();
        boolean shake = mobPushNotifyMessage.isShake();
        boolean light = mobPushNotifyMessage.isLight();
        if (voice && shake && light) {
            builder.setDefaults(Notification.DEFAULT_ALL);
        } else if (voice && shake) {
            builder.setDefaults(Notification.DEFAULT_SOUND | Notification.DEFAULT_VIBRATE);
        } else if (voice && light) {
            builder.setDefaults(Notification.DEFAULT_SOUND | Notification.DEFAULT_LIGHTS);
        } else if (shake && light) {
            builder.setDefaults(Notification.DEFAULT_VIBRATE | Notification.DEFAULT_LIGHTS);
        } else if (voice) {
            builder.setDefaults(Notification.DEFAULT_SOUND);
        } else if (shake) {
            builder.setDefaults(Notification.DEFAULT_VIBRATE);
        } else {
            builder.setSound(null);
            builder.setVibrate(null);
            if (light) {
                builder.setDefaults(Notification.DEFAULT_LIGHTS);
            } else {
                builder.setLights(0, 0, 0);
            }
        }
        int style = mobPushNotifyMessage.getStyle();
        String styleContent = mobPushNotifyMessage.getStyleContent();
        String[] inboxStyleContent = mobPushNotifyMessage.getInboxStyleContent();
        if (Build.VERSION.SDK_INT >= 16) {
            if (style == OHLPushNotifyMessage.STYLE_BIG_TEXT) {    //大段文本
                Notification.BigTextStyle textStyle = new Notification.BigTextStyle();
                textStyle.setBigContentTitle(title).bigText(styleContent);
                builder.setStyle(textStyle);
            } else if (style == OHLPushNotifyMessage.STYLE_INBOX) {//收件箱
                Notification.InboxStyle textStyle = new Notification.InboxStyle();
                textStyle.setBigContentTitle(title);
                if (inboxStyleContent != null && inboxStyleContent.length > 0) {
                    for (String item : inboxStyleContent) {
                        if (item == null) {
                            item = "";
                        }
                        textStyle.addLine(item);
                    }
                }
                builder.setStyle(textStyle);
            } else if (style == OHLPushNotifyMessage.STYLE_BIG_PICTURE) {//大图类型
                Notification.BigPictureStyle textStyle = new Notification.BigPictureStyle();
                Bitmap bitmap = BitmapFactory.decodeFile(styleContent);
                if (bitmap != null) {
                    textStyle.setBigContentTitle(title).bigPicture(bitmap);
                }
                builder.setStyle(textStyle);
            }
        }
        return Build.VERSION.SDK_INT >= 16 ? builder.build() : builder.getNotification();
    }

    @Override
    public Notification getNotification(final Context context, NotificationManager notificationManager, long when, String tickerText, String title, String content, int flag, int style, String styleContent, String[] inboxStyleContent, boolean voice, boolean shake, boolean light) {
        handler.post(new Runnable() {
            @Override
            public void run() {
                Toast.makeText(context, "用户实现自定义通知-MobPushCustomNotification", Toast.LENGTH_SHORT).show();
            }
        });

        //TODO 此处设置点击要启动的app
        PendingIntent pi = PendingIntent.getActivity(context, 1001, new Intent(context, MainActivity.class), PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
        //通知必须设置：小图标、标题、内容

        Notification.Builder builder = null;
        if (Build.VERSION.SDK_INT >= 26) {
            NotificationChannel notificationChannel = new NotificationChannel(CHANNELID,
                    CHANNELNAME, NotificationManager.IMPORTANCE_DEFAULT);
            notificationChannel.enableLights(true); //是否在桌面icon右上角展示小红点
            notificationChannel.setLightColor(Color.GREEN); //小红点颜色
            notificationChannel.setShowBadge(true); //是否在久按桌面图标时显示此渠道的通知
            notificationManager.createNotificationChannel(notificationChannel);
            builder = new Notification.Builder(MobSDK.getContext(), CHANNELID);
        } else {
            builder = new Notification.Builder(MobSDK.getContext());
        }

        if (Build.VERSION.SDK_INT >= 21) {
            builder.setSmallIcon(R.mipmap.default_ic_launcher);
        } else {
            builder.setSmallIcon(R.mipmap.ic_launcher);
        }
        if (TextUtils.isEmpty(title)) {
            builder.setContentTitle(context.getString(R.string.app_name) + " DIY");
        } else {
            builder.setContentTitle(title + " DIY");
        }
        builder.setContentText(content);
        builder.setTicker(title);
        builder.setWhen(when);
        if (Build.VERSION.SDK_INT >= 21) {
            builder.setColor(0xff000000);
        }
        builder.setContentIntent(pi);
        builder.setAutoCancel(true);

        if (voice && shake && light) {
            builder.setDefaults(Notification.DEFAULT_ALL);
        } else if (voice && shake) {
            builder.setDefaults(Notification.DEFAULT_SOUND | Notification.DEFAULT_VIBRATE);
        } else if (voice && light) {
            builder.setDefaults(Notification.DEFAULT_SOUND | Notification.DEFAULT_LIGHTS);
        } else if (shake && light) {
            builder.setDefaults(Notification.DEFAULT_VIBRATE | Notification.DEFAULT_LIGHTS);
        } else if (voice) {
            builder.setDefaults(Notification.DEFAULT_SOUND);
        } else if (shake) {
            builder.setDefaults(Notification.DEFAULT_VIBRATE);
        } else {
            builder.setSound(null);
            builder.setVibrate(null);
            if (light) {
                builder.setDefaults(Notification.DEFAULT_LIGHTS);
            } else {
                builder.setLights(0, 0, 0);
            }
        }
        if (Build.VERSION.SDK_INT >= 16) {
            if (style == OHLPushNotifyMessage.STYLE_BIG_TEXT) {    //大段文本
                Notification.BigTextStyle textStyle = new Notification.BigTextStyle();
                textStyle.setBigContentTitle(title).bigText(styleContent);
                builder.setStyle(textStyle);
            } else if (style == OHLPushNotifyMessage.STYLE_INBOX) {//收件箱
                Notification.InboxStyle textStyle = new Notification.InboxStyle();
                textStyle.setBigContentTitle(title);
                if (inboxStyleContent != null && inboxStyleContent.length > 0) {
                    for (String item : inboxStyleContent) {
                        if (item == null) {
                            item = "";
                        }
                        textStyle.addLine(item);
                    }
                }
                builder.setStyle(textStyle);
            } else if (style == OHLPushNotifyMessage.STYLE_BIG_PICTURE) {//大图类型
                Notification.BigPictureStyle textStyle = new Notification.BigPictureStyle();
                Bitmap bitmap = BitmapFactory.decodeFile(styleContent);
                if (bitmap != null) {
                    textStyle.setBigContentTitle(title).bigPicture(bitmap);
                }
                builder.setStyle(textStyle);
            }
        }
        return Build.VERSION.SDK_INT >= 16 ? builder.build() : builder.getNotification();
    }
}
