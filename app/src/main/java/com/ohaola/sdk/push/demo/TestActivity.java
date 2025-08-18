package com.ohaola.sdk.push.demo;

import android.app.Activity;
import android.app.NotificationChannel;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;

import com.mob.MobSDK;
import com.mob.OperationCallback;
import com.ohaola.sdk.push.OHLPush;
import com.ohaola.sdk.push.OHLPushCallback;
import com.ohaola.sdk.push.OHLPushChannelConfigCallback;
import com.ohaola.sdk.push.OHLPushCustomMessage;
import com.ohaola.sdk.push.OHLPushLocalNotification;
import com.ohaola.sdk.push.OHLPushNotifyMessage;
import com.ohaola.sdk.push.OHLPushReceiver;
import com.ohaola.sdk.push.OHLPushResult;

import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class TestActivity extends Activity implements View.OnClickListener {
    private ImageView ivBack;
    private Button singleThreadDerangementBtn;
    private Button multiThreadDerangementBtn;
    private Context context;
    public static final int POOL_COUNT = 20;
    private static ArrayList<Integer> methods;
    public static final int addPushReceiver = 0x1;
    public static final int removePushReceiver = 0x2;
    public static final int addPushReceiverInMain = 0x3;
    public static final int setClickNotificationToLaunchMainActivity = 0x4;
    public static final int isPushStopped = 0x5;
    public static final int isPushStopped_callback = 0x6;
    public static final int replaceTags = 0x7;
    public static final int setSilenceTime = 0x8;
    public static final int addLocalNotification = 0x9;
    public static final int setNotifyIcon = 0x10;
    public static final int setDeviceTokenByUser_channel = 0x11;
    public static final int setDeviceTokenByUser = 0x111;
    public static final int notificationClickAck = 0x12;
    public static final int setNotificationMaxCount = 0x13;
    public static final int setNotificationGroupEnable = 0x14;
    public static final int getNotificationGroupEnable = 0x15;
    public static final int getNotificationMaxCount = 0x16;
    public static final int controlSCA = 0x17;
    public static final int disableDefaultChannel = 0x18;
    public static final int setChannelConfigCallback = 0x19;
    public static final int uploadPLog = 0x20;
    private static OHLPushReceiver OHLPushReceiver = new OHLPushReceiver() {
        @Override
        public void onCustomMessageReceive(Context context, OHLPushCustomMessage message) {

        }

        @Override
        public void onNotifyMessageReceive(Context context, OHLPushNotifyMessage message) {

        }

        @Override
        public void onNotifyMessageOpenedReceive(Context context, OHLPushNotifyMessage message) {

        }

        @Override
        public void onTagsCallback(Context context, String[] tags, int operation, int errorCode) {

        }

        @Override
        public void onAliasCallback(Context context, String alias, int operation, int errorCode) {

        }
    };

    static {
        if (null == methods) {
            methods = new ArrayList<Integer>();
            methods.add(R.id.localGone);
            methods.add(R.id.setPolicy_true);
            methods.add(R.id.setPolicy_false);
            methods.add(R.id.removeLargeIcon);
            methods.add(R.id.setLargeIcon);
            methods.add(R.id.getRid);
            methods.add(R.id.getDeviceToken);
            methods.add(R.id.hiddenNotification);
            methods.add(R.id.showNotification);
            methods.add(R.id.bindMobile);
            methods.add(R.id.setAlias);
            methods.add(R.id.getMobile);
            methods.add(R.id.deleteAlias);
            methods.add(R.id.getAlias);
            methods.add(R.id.addTags);
            methods.add(R.id.deleteTags);
            methods.add(R.id.clearTags);
            methods.add(R.id.showBadge);
            methods.add(R.id.notShowBadge);
            methods.add(R.id.getShowBadge);
            methods.add(R.id.btnSendLocal);
            methods.add(R.id.btnRemoveLocal);
            methods.add(R.id.btnClearLocal);
            methods.add(R.id.btnClearAll);
            methods.add(R.id.btnClearAll);
            methods.add(R.id.btnClearBadge);
            methods.add(R.id.restartPush);
            methods.add(R.id.stopPush);
            methods.add(R.id.check_tcp_btn);
            methods.add(R.id.start_monitor_btn);
            methods.add(R.id.stop_monitor_btn);
            methods.add(R.id.setBadge);
            methods.add(addPushReceiver);
            methods.add(removePushReceiver);
            methods.add(addPushReceiverInMain);
            methods.add(setClickNotificationToLaunchMainActivity);
            methods.add(isPushStopped);
            methods.add(isPushStopped_callback);
            methods.add(replaceTags);
            methods.add(setSilenceTime);
            methods.add(addLocalNotification);
            methods.add(setNotifyIcon);
            methods.add(setDeviceTokenByUser_channel);
            methods.add(setDeviceTokenByUser);
            methods.add(notificationClickAck);
            methods.add(setNotificationMaxCount);
            methods.add(setNotificationGroupEnable);
            methods.add(getNotificationGroupEnable);
            methods.add(getNotificationMaxCount);
            methods.add(controlSCA);
            methods.add(disableDefaultChannel);
            methods.add(setChannelConfigCallback);
            methods.add(uploadPLog);
        }

    }

    private ExecutorService executorService = Executors.newFixedThreadPool(POOL_COUNT);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        context = this;
        setContentView(R.layout.activity_test);
        initView();
    }

    private void initView() {
        ivBack = findViewById(R.id.ivBack);
        singleThreadDerangementBtn = findViewById(R.id.single_thread_derangement_btn);
        multiThreadDerangementBtn = findViewById(R.id.multi_thread_derangement_btn);

        ivBack.setOnClickListener(this);
        singleThreadDerangementBtn.setOnClickListener(this);
        multiThreadDerangementBtn.setOnClickListener(this);
        findViewById(R.id.main_thread_derangement_btn).setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        int id = v.getId();
        switch (id) {
            case R.id.ivBack:
                finish();
                break;
            case R.id.main_thread_derangement_btn:
                reRange();
                for (int i = 0; i < methods.size(); i++) {
                    innvoke(methods.get(i));
                }
                break;
            case R.id.single_thread_derangement_btn:
                reRange();
                executorService.execute(new Runnable() {
                    @Override
                    public void run() {
                        for (int i = 0; i < methods.size(); i++) {
                            innvoke(methods.get(i));
                        }
                    }
                });
                break;
            case R.id.multi_thread_derangement_btn:
                reRange();
                for (int i = 0; i < methods.size(); i++) {
                    final int finalI = i;
                    executorService.execute(new Runnable() {
                        @Override
                        public void run() {
                            innvoke(methods.get(finalI));
                        }
                    });
                }
                break;
        }
    }

    public static void reRange() {
        Collections.shuffle(methods);
        Log.d("OHLPush", "排序:\n" + methods.toString());
    }

    public static void invokeAllApi() {
        for (int i = 0; i < methods.size(); i++) {
            innvoke(methods.get(i));
        }
    }

    private static void innvoke(final int methodId) {
        switch (methodId) {
            case R.id.localGone:
                boolean gone = OHLPush.isLocalNotifyExpiredGone();
                OHLPush.setLocalNotifyExpiredGone(!gone);
                Log.d("OHLPush", "是否处理本地过期通知：" + !gone);
                break;

            case R.id.setPolicy_true:
                Log.d("OHLPush", "同意隐私协议");
                //同意隐私协议
                MobSDK.submitPolicyGrantResult(true, new OperationCallback<Void>() {
                    @Override
                    public void onComplete(Void aVoid) {
                        OHLPush.initOHLPush();
                        Log.d("OHLPush", "submitPolicyGrantResult  onComplete");
                    }

                    @Override
                    public void onFailure(Throwable throwable) {
                        Log.d("OHLPush", "submitPolicyGrantResult  onFailure");
                    }
                });
                break;
            case R.id.setPolicy_false:
                Log.d("OHLPush", "不同意隐私协议");
                //同意隐私协议
                MobSDK.submitPolicyGrantResult(false, new OperationCallback<Void>() {
                    @Override
                    public void onComplete(Void aVoid) {
                        OHLPush.initOHLPush();
                        Log.d("OHLPush", "submitPolicyGrantResult  onComplete");
                    }

                    @Override
                    public void onFailure(Throwable throwable) {
                        Log.d("OHLPush", "submitPolicyGrantResult  onFailure");
                    }
                });
                break;
            case R.id.removeLargeIcon:
                OHLPush.setNotifyLargeIcon(-1);
                Log.d("OHLPush", "去除图标成功");
                break;
            case R.id.setLargeIcon:
                OHLPush.setNotifyLargeIcon(R.mipmap.ic_launcher);
                Log.d("OHLPush", "设置图标成功");
                break;
            case R.id.getRid:
                OHLPush.getRegistrationId(new OHLPushCallback<String>() {
                    @Override
                    public void onCallback(String data) {
                        Log.d("OHLPush", "rid:\n" + data);
                    }
                });
                break;
            case R.id.getDeviceToken:
                OHLPush.getDeviceToken(new OHLPushCallback<String>() {
                    @Override
                    public void onCallback(final String data) {
                        Log.d("OHLPush", "厂商token:\n" + data);
                    }
                });
                break;
            case R.id.hiddenNotification:
                OHLPush.setAppForegroundHiddenNotification(true);
                break;
            case R.id.showNotification:
                OHLPush.setAppForegroundHiddenNotification(false);
                break;
            case R.id.bindMobile:
                OHLPush.bindPhoneNum("12345678911", new OHLPushCallback<Boolean>() {
                    @Override
                    public void onCallback(Boolean data) {
                        if (data != null && data) {
                            Log.d("OHLPush", "设置手机号成功");
                        } else {
                            Log.d("OHLPush", "设置手机号失败");
                        }
                    }
                });
                break;

            case R.id.getMobile:
                OHLPush.getPhoneNum(new OHLPushCallback<String>() {
                    @Override
                    public void onCallback(String data) {
                        Log.d("OHLPush", "手机号\n" + data);
                    }
                });
                break;
            case R.id.setAlias:
                OHLPush.setAlias("11111");
                break;
            case R.id.deleteAlias:
                OHLPush.deleteAlias();
                break;
            case R.id.getAlias:
                OHLPush.getAlias();
                break;
            case R.id.addTags:
                OHLPush.addTags(new String[]{"abc"});
                break;
            case R.id.deleteTags:
                OHLPush.deleteTags(new String[]{"abc"});
                break;
            case R.id.getTags:
                OHLPush.getTags();
                break;
            case R.id.clearTags:
                OHLPush.cleanTags();
                break;
            case R.id.showBadge:
                System.out.println(">>>>>>>>>>>>>>>>>>>>true");
                OHLPush.setShowBadge(true);
                Log.d("OHLPush", "显示角标");
                break;
            case R.id.notShowBadge:
                System.out.println(">>>>>>>>>>>>>>>>>>>>false");
                OHLPush.setShowBadge(false);
                Log.d("OHLPush", "关闭角标");
                break;
            case R.id.getShowBadge:
                System.out.println(">>>>>>>>>>>>>>>>>>>>getShowBadge:" + OHLPush.getShowBadge());
                Log.d("OHLPush", "角标状态：\n" + OHLPush.getShowBadge());
                break;
            case R.id.btnSendLocal:
                OHLPushLocalNotification localNotification = new OHLPushLocalNotification();
                String content = "1";
                localNotification.setNotificationId(Integer.valueOf(content));
                localNotification.setContent("本地推送通知内容，notificationId：" + content);
                localNotification.setTitle("本地推送通知标题");
                OHLPush.sendLocalNotification(localNotification, new OHLPushCallback<OHLPushResult>() {
                    @Override
                    public void onCallback(OHLPushResult data) {
                        Log.d("OHLPush", data != null && data.code == 0 ? "成功" : data.msg);
                    }
                });
                break;
            case R.id.btnRemoveLocal:
                OHLPush.removeLocalNotification(Integer.valueOf(1));
                break;
            case R.id.btnClearLocal:
                OHLPush.clearLocalNotifications();
                Log.d("OHLPush", "清除本地通知");
                break;
            case R.id.btnClearAll:
                OHLPush.clearAllNotification();
                Log.d("OHLPush", "清除所有通知");
                break;
            case R.id.btnClearBadge:
                OHLPush.setBadgeCounts(0);
                Log.d("OHLPush", "清除所有角标");
                break;
            case R.id.restartPush:
                OHLPush.restartPush();
                Log.d("OHLPush", "启动push");
                break;
            case R.id.stopPush:
                OHLPush.stopPush();
                Log.d("OHLPush", "关闭push");
                break;

            case R.id.check_tcp_btn:
                OHLPush.checkTcpStatus(new OHLPushCallback<Boolean>() {
                    @Override
                    public void onCallback(final Boolean data) {
                        Log.d("OHLPush", MobSDK.getContext().getString(R.string.check_tcp_status) + ":" + data);
                    }
                });
                break;
            case R.id.start_monitor_btn:
                OHLPush.startNotificationMonitor();
                break;
            case R.id.stop_monitor_btn:
                OHLPush.stopNotificationMonitor();
                break;
            case R.id.setBadge: {
                int badge = 1;
                if (badge >= 0) {
                    OHLPush.setBadgeCounts(badge);
                    Log.d("OHLPush", "已调用设置角标");
                } else {
                    Log.d("OHLPush", "请正确设置角标数！！！");
                }
            }
            break;
            case addPushReceiver:
                OHLPush.addPushReceiver(OHLPushReceiver);
                break;
            case removePushReceiver:
                OHLPush.removePushReceiver(OHLPushReceiver);
                break;
            case addPushReceiverInMain:
                OHLPush.addPushReceiverInMain(MobSDK.getContext(),OHLPushReceiver);
                break;
            case setClickNotificationToLaunchMainActivity:
                OHLPush.setClickNotificationToLaunchMainActivity(true);
                break;
            case isPushStopped:
                Log.e("OHLPush","isstop"+OHLPush.isPushStopped());
                break;
            case isPushStopped_callback:
                OHLPush.isPushStopped(new OHLPushCallback<Boolean>() {
                    @Override
                    public void onCallback(Boolean data) {

                    }
                });
                break;
            case replaceTags:
                OHLPush.replaceTags(new String[]{"AA"});
                break;
            case setSilenceTime:
                OHLPush.setSilenceTime(1,1,2,2);
                break;
            case addLocalNotification:
                OHLPush.addLocalNotification(new OHLPushLocalNotification());
                break;
            case setNotifyIcon:
                OHLPush.setNotifyIcon(R.id.icon);
                break;
            case setDeviceTokenByUser:
                OHLPush.setDeviceTokenByUser("aaa");
                break;
            case setDeviceTokenByUser_channel:
                OHLPush.setDeviceTokenByUser("hua","bb");
                break;
            case notificationClickAck:
                OHLPush.notificationClickAck(new Intent());
                break;
            case setNotificationMaxCount:
                OHLPush.setNotificationMaxCount(6);
                break;
            case setNotificationGroupEnable:
                OHLPush.setNotificationGroupEnable(true);
                break;
            case getNotificationGroupEnable:
                OHLPush.getNotificationGroupEnable();
                break;
            case getNotificationMaxCount:
                Log.e("OHLPush","getNotificationMaxCount:"+OHLPush.getNotificationMaxCount());
                OHLPush.setDeviceTokenByUser("aaa");
                break;
            case controlSCA:
                OHLPush.controlSCA(true);
                break;
            case disableDefaultChannel:
                OHLPush.disableDefaultChannel(false);
                break;
            case setChannelConfigCallback:
                OHLPush.setChannelConfigCallback(new OHLPushChannelConfigCallback() {
                    @Override
                    public NotificationChannel getDefaultNotificationChannel() {
                        return super.getDefaultNotificationChannel();
                    }

                    @Override
                    public String getDefaultNotificationChannelId() {
                        return super.getDefaultNotificationChannelId();
                    }
                });
                break;
            case uploadPLog:
                OHLPush.uploadPLog();
                break;

        }
    }

}