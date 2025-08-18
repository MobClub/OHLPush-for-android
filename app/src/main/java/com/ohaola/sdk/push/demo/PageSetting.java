package com.ohaola.sdk.push.demo;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.WindowManager;
import android.view.inputmethod.EditorInfo;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.mob.MobSDK;
import com.mob.OperationCallback;
import com.ohaola.sdk.push.OHLPush;
import com.ohaola.sdk.push.OHLPushCallback;
import com.ohaola.sdk.push.OHLPushLocalNotification;
import com.ohaola.sdk.push.OHLPushResult;
import com.ohaola.sdk.push.demo.dialog.DialogShell;
import com.ohaola.sdk.push.demo.dialog.InputDialog;
import com.ohaola.sdk.push.demo.dialog.InputParamsDialog;
import com.mob.tools.FakeActivity;
import com.mob.tools.utils.HashonHelper;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class PageSetting extends FakeActivity implements View.OnClickListener {
    private Button getRid, getDeviceToken, hiddenNotification, showNotification,
            bindMobile, showBadge, notShowBadge, getShowBadge, getMobile;
    private Button setAlias, deleteAlias, getAlias, addTags, deleteTags, getTags, clearTags,
            btnSendLocal, btnRemoveLocal, btnClearLocal, btnClearAll, btnClearBadge;
    private Button stopPush, restartPush, setLargeIcon, removeLargeIcon, setPolicyTrue, localGone, setPolicyFalse,isStopPush;
    private OHLPushCallback<Boolean> callback;
    private EditText notificationChannelIdEdt;
    private EditText notificationChannelNameEdt;
    private EditText notificationChannelImportanceEdt;
    private Button createNotificationChannelBtn;
    private Button checkTcpStatus;
    private Button startMonitorBtn;
    private Button stopMonitorBtn;
    private Button startTestBtn;
    private Button startTestMdcBtn;
    private Button setBadgeBtn;
    private EditText badgeEdt;//角标数
    private Button setMaxNotificationCountBtn;
    /**
     * 是否开启通知分组
     */
    private CheckBox notification_group_cb;
    private EditText maxNotificationCountEdt;
    private Button setCareTopEventBtn;
    private EditText careTopEventEdt;
    private CheckBox strengthenConnectAbilityCb;

    private static int c = 0;
    public  ExecutorService singleExecutor = Executors.newSingleThreadExecutor();
    protected int onSetTheme(int resid, boolean atLaunch) {
        return super.onSetTheme(android.R.style.Theme_Light_NoTitleBar, atLaunch);
    }

    public void onCreate() {
        super.onCreate();
        activity.getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_ADJUST_PAN);
        activity.setContentView(R.layout.page_setting);
        findView();
        initListener();
        initData();
    }

    private void findView() {
        TextView tvTitle = findViewById(R.id.tvTitle);
        tvTitle.setText(R.string.setting_title);
        removeLargeIcon = findViewById(R.id.removeLargeIcon);
        setLargeIcon = findViewById(R.id.setLargeIcon);
        getRid = findViewById(R.id.getRid);
        getDeviceToken = findViewById(R.id.getDeviceToken);
        hiddenNotification = findViewById(R.id.hiddenNotification);
        showNotification = findViewById(R.id.showNotification);
        bindMobile = findViewById(R.id.bindMobile);
        getMobile = findViewById(R.id.getMobile);
        setPolicyTrue = findViewById(R.id.setPolicy_true);
        setPolicyFalse = findViewById(R.id.setPolicy_false);
        localGone = findViewById(R.id.localGone);

        setAlias = findViewById(R.id.setAlias);
        deleteAlias = findViewById(R.id.deleteAlias);
        getAlias = findViewById(R.id.getAlias);
        addTags = findViewById(R.id.addTags);
        deleteTags = findViewById(R.id.deleteTags);
        getTags = findViewById(R.id.getTags);
        clearTags = findViewById(R.id.clearTags);

        showBadge = findViewById(R.id.showBadge);
        notShowBadge = findViewById(R.id.notShowBadge);
        getShowBadge = findViewById(R.id.getShowBadge);
        setBadgeBtn = findViewById(R.id.setBadge);
        badgeEdt = findViewById(R.id.badgeEdt);

        btnSendLocal = findViewById(R.id.btnSendLocal);
        btnRemoveLocal = findViewById(R.id.btnRemoveLocal);
        btnClearLocal = findViewById(R.id.btnClearLocal);

        btnClearAll = findViewById(R.id.btnClearAll);

        btnClearBadge = findViewById(R.id.btnClearBadge);

        restartPush = findViewById(R.id.restartPush);
        stopPush = findViewById(R.id.stopPush);
        isStopPush = findViewById(R.id.isStopPush);
        notificationChannelIdEdt = findViewById(R.id.notification_channelId_edt);
        notificationChannelNameEdt = findViewById(R.id.notification_channel_name_edt);
        notificationChannelImportanceEdt = findViewById(R.id.notification_channel_importance_edt);
        createNotificationChannelBtn = findViewById(R.id.create_notification_channel_btn);
        checkTcpStatus = findViewById(R.id.check_tcp_btn);
        startMonitorBtn = findViewById(R.id.start_monitor_btn);
        stopMonitorBtn = findViewById(R.id.stop_monitor_btn);
        startTestBtn = findViewById(R.id.startTest);
        startTestMdcBtn = findViewById(R.id.startTestMdc);
        setMaxNotificationCountBtn = findViewById(R.id.setMaxNotificationCount);
        notification_group_cb = findViewById(R.id.notification_group_cb);
        maxNotificationCountEdt = findViewById(R.id.maxNotificationCountEdt);
        setCareTopEventBtn = findViewById(R.id.set_care_top_event_btn);
        careTopEventEdt = findViewById(R.id.careTopEventEdt);
        strengthenConnectAbilityCb = findViewById(R.id.strengthenConnectAbility_cb);
        strengthenConnectAbilityCb.setOnClickListener(this);
        findViewById(R.id.kill_Process).setOnClickListener(this);
        findViewById(R.id.isNotificationsEnabled).setOnClickListener(this);
        findViewById(R.id.bind_custom_kv).setOnClickListener(this);
        findViewById(R.id.unbind_custom_kv).setOnClickListener(this);
        findViewById(R.id.delete_all_custom_key).setOnClickListener(this);
        findViewById(R.id.setToken).setOnClickListener(this);
        findViewById(R.id.set_channel_token).setOnClickListener(this);
        findViewById(R.id.but_gf_open).setOnClickListener(this);
        findViewById(R.id.but_gf_close).setOnClickListener(this);
        findViewById(R.id.but_gf_get).setOnClickListener(this);
        findViewById(R.id.but_delete_gf_id).setOnClickListener(this);
        findViewById(R.id.setIcon).setOnClickListener(this);
        findViewById(R.id.removeIcon).setOnClickListener(this);
        singleExecutor.execute(new Runnable() {
            @Override
            public void run() {
                OHLPush.isControlSCA(new OHLPushCallback<Boolean>() {
                    @Override
                    public void onCallback(Boolean data) {
                        strengthenConnectAbilityCb.setChecked(data);
                    }
                });
//                boolean controlSCA = OHLPush.isControlSCA();
//                strengthenConnectAbilityCb.setChecked(controlSCA);
            }
        });
        singleExecutor.execute(new Runnable() {
            @Override
            public void run() {
                OHLPush.getNotificationMaxCount(new OHLPushCallback<Integer>() {
                    @Override
                    public void onCallback(Integer data) {
                        maxNotificationCountEdt.setText(data + "");
                    }
                });
//                final int count=OHLPush.getNotificationMaxCount();
//                runOnUIThread(new Runnable() {
//                    @Override
//                    public void run() {
//                        maxNotificationCountEdt.setText(count + "");
//                    }
//                });
            }
        });
        singleExecutor.execute(new Runnable() {
                                   @Override
                                   public void run() {
                                       final StringBuffer buffer = new StringBuffer();
                                       OHLPush.getCareTopEvents(new OHLPushCallback<int[]>() {
                                           @Override
                                           public void onCallback(int[] events) {
                                               for (int i = 0; i < events.length; i++) {
                                                   buffer.append(events[i]);
                                                   if (i != events.length - 1) {
                                                       buffer.append(",");
                                                   }
                                               }
                                           }
                                       });
//                                       int[] events = OHLPush.getCareTopEvents();
//                                       for (int i = 0; i < events.length; i++) {
//                                           buffer.append(events[i]);
//                                           if (i != events.length - 1) {
//                                               buffer.append(",");
//                                           }
//                                       }

                                       runOnUIThread(new Runnable() {
                                           @Override
                                           public void run() {
                                               careTopEventEdt.setText(buffer.toString());
                                           }
                                       });
                                   }
                               }
        );
    }

    private void initListener() {
        findViewById(R.id.ivBack).setOnClickListener(this);
        removeLargeIcon.setOnClickListener(this);
        setLargeIcon.setOnClickListener(this);
        getRid.setOnClickListener(this);
        getDeviceToken.setOnClickListener(this);
        hiddenNotification.setOnClickListener(this);
        showNotification.setOnClickListener(this);
        bindMobile.setOnClickListener(this);
        getMobile.setOnClickListener(this);
        setPolicyTrue.setOnClickListener(this);
        setPolicyFalse.setOnClickListener(this);
        localGone.setOnClickListener(this);

        setAlias.setOnClickListener(this);
        deleteAlias.setOnClickListener(this);
        getAlias.setOnClickListener(this);
        addTags.setOnClickListener(this);
        deleteTags.setOnClickListener(this);
        getTags.setOnClickListener(this);
        clearTags.setOnClickListener(this);
        showBadge.setOnClickListener(this);
        notShowBadge.setOnClickListener(this);
        getShowBadge.setOnClickListener(this);

        btnSendLocal.setOnClickListener(this);
        btnRemoveLocal.setOnClickListener(this);
        btnClearLocal.setOnClickListener(this);

        btnClearAll.setOnClickListener(this);

        btnClearBadge.setOnClickListener(this);

        restartPush.setOnClickListener(this);
        stopPush.setOnClickListener(this);
        isStopPush.setOnClickListener(this);
        createNotificationChannelBtn.setOnClickListener(this);
        checkTcpStatus.setOnClickListener(this);
        startMonitorBtn.setOnClickListener(this);
        stopMonitorBtn.setOnClickListener(this);
        setBadgeBtn.setOnClickListener(this);
        startTestBtn.setOnClickListener(this);
        setMaxNotificationCountBtn.setOnClickListener(this);
        setCareTopEventBtn.setOnClickListener(this);
        startTestMdcBtn.setOnClickListener(this);
        OHLPush.getNotificationGroupEnable(new OHLPushCallback<Boolean>() {
            @Override
            public void onCallback(Boolean data) {
                notification_group_cb.setChecked(data);
            }
        });
//        notification_group_cb.setChecked(OHLPush.getNotificationGroupEnable());
        notification_group_cb.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                OHLPush.setNotificationGroupEnable(notification_group_cb.isChecked());
            }
        });
    }

    private void initData() {
        callback = new OHLPushCallback<Boolean>() {
            @Override
            public void onCallback(Boolean data) {
                if (data != null && data) {
                    new DialogShell(activity).autoDismissDialog(R.string.bind_phone_success, "", 1).show();
                } else {

                    new DialogShell(activity).autoDismissDialog(R.string.bind_phone_fail, "", 1).show();
                }
            }
        };
    }

    @Override
    public void onClick(final View v) {
        switch (v.getId()) {
            case R.id.ivBack:
                finish();
                break;

            case R.id.localGone:
                OHLPush.isLocalNotifyExpiredGone(new OHLPushCallback<Boolean>() {
                    @Override
                    public void onCallback(Boolean data) {
                        OHLPush.setLocalNotifyExpiredGone(!data);
                        Toast.makeText(MobSDK.getContext(), "是否处理本地过期通知：" + !data, Toast.LENGTH_LONG).show();
                    }
                });
//                boolean localNotifyExpiredGone = OHLPush.isLocalNotifyExpiredGone();
//                OHLPush.setLocalNotifyExpiredGone(!localNotifyExpiredGone);
//                Toast.makeText(MobSDK.getContext(), "是否处理本地过期通知：" + !localNotifyExpiredGone, Toast.LENGTH_LONG).show();
                break;

            case R.id.setPolicy_true:
                Toast.makeText(MobSDK.getContext(), "同意隐私协议", Toast.LENGTH_LONG).show();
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
                Toast.makeText(MobSDK.getContext(), "不同意隐私协议", Toast.LENGTH_LONG).show();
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
                Toast.makeText(MobSDK.getContext(), "去除图标成功", Toast.LENGTH_LONG).show();
                break;
            case R.id.setLargeIcon:
                OHLPush.setNotifyLargeIcon(R.mipmap.ic_launcher);
                Toast.makeText(MobSDK.getContext(), "设置图标成功", Toast.LENGTH_LONG).show();
                break;
            case R.id.getRid:
                OHLPush.getRegistrationId(new OHLPushCallback<String>() {
                    @Override
                    public void onCallback(String data) {
                        Toast.makeText(MobSDK.getContext(), "rid:\n" + data, Toast.LENGTH_LONG).show();
                    }
                });
                break;
            case R.id.getDeviceToken:
                OHLPush.getDeviceToken(new OHLPushCallback<String>() {
                    @Override
                    public void onCallback(final String data) {
                        v.post(new Runnable() {
                            @Override
                            public void run() {
                                Toast.makeText(MobSDK.getContext(), "厂商token:\n" + data, Toast.LENGTH_LONG).show();
                            }
                        });
                    }
                });
                break;
            case R.id.hiddenNotification:
                OHLPush.setAppForegroundHiddenNotification(true);
                new DialogShell(getContext()).autoDismissDialog(R.string.set_forground_hidden_notification, null, 2);
                break;
            case R.id.showNotification:
                OHLPush.setAppForegroundHiddenNotification(false);
                new DialogShell(getContext()).autoDismissDialog(R.string.set_forground_show_notification, null, 2);
                break;
            case R.id.bindMobile:
                final InputDialog inputDialog = new InputDialog(activity);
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
                        OHLPush.bindPhoneNum(content, callback);
                        inputDialog.dismiss();
                    }
                });
                break;

            case R.id.getMobile:
                OHLPush.getPhoneNum(new OHLPushCallback<String>() {
                    @Override
                    public void onCallback(String data) {
                        Toast.makeText(MobSDK.getContext(), "手机号\n" + data, Toast.LENGTH_LONG).show();
                    }
                });
                break;
            case R.id.setAlias:
                final InputDialog inputDialog1 = new InputDialog(activity);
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
                            inputDialog1.dismiss();
                        }
                    }
                });
                break;
            case R.id.deleteAlias:
                OHLPush.deleteAlias();
                break;
            case R.id.getAlias:
                OHLPush.getAlias();
                break;
            case R.id.addTags:
                final InputDialog inputDialog2 = new InputDialog(activity);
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
                            inputDialog2.dismiss();
                        }
                    }
                });
                break;
            case R.id.deleteTags:
                final InputDialog inputDialog3 = new InputDialog(activity);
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
                            inputDialog3.dismiss();
                        }
                    }
                });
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
                Toast.makeText(MobSDK.getContext(), "显示角标", Toast.LENGTH_LONG).show();
                break;
            case R.id.notShowBadge:
                System.out.println(">>>>>>>>>>>>>>>>>>>>false");
                OHLPush.setShowBadge(false);
                Toast.makeText(MobSDK.getContext(), "关闭角标", Toast.LENGTH_LONG).show();
                break;
            case R.id.getShowBadge:
                OHLPush.getShowBadge(new OHLPushCallback<Boolean>() {
                    @Override
                    public void onCallback(Boolean data) {
                        System.out.println(">>>>>>>>>>>>>>>>>>>>getShowBadge:" + data);
                        Toast.makeText(MobSDK.getContext(), "角标状态：\n" + data, Toast.LENGTH_LONG).show();
                    }
                });
//                boolean data = OHLPush.getShowBadge();
//                System.out.println(">>>>>>>>>>>>>>>>>>>>getShowBadge:" + data);
//                Toast.makeText(MobSDK.getContext(), "角标状态：\n" + data, Toast.LENGTH_LONG).show();
                break;
            case R.id.btnSendLocal:
                final InputDialog inputDialog4 = new InputDialog(activity);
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
                                    Toast.makeText(activity, data != null && data.code == 0 ? "成功" : data.msg, Toast.LENGTH_SHORT).show();
                                }
                            });
                            inputDialog4.dismiss();
                        }
                    }
                });
                break;
            case R.id.btnRemoveLocal:
                final InputDialog inputDialog5 = new InputDialog(activity);
                inputDialog5.setDialogTitle(R.string.send_local);
                inputDialog5.setDialogLeftBtn(R.string.input_cancel);
                inputDialog5.setDialogRightBtn(R.string.input_ok);
                inputDialog5.show();
                inputDialog5.getEditText().setInputType(EditorInfo.TYPE_CLASS_NUMBER);
                inputDialog5.getRightBtn().setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        String content = inputDialog5.getEditText().getText().toString();
                        if (!TextUtils.isEmpty(content)) {
//                            OHLPush.removeLocalNotification(Integer.valueOf(content));
                            OHLPush.removeLocalNotification(Integer.valueOf(content), new OHLPushCallback<Boolean>() {
                                @Override
                                public void onCallback(Boolean data) {
                                    Toast.makeText(activity, "removeLocalNotification:" + data, Toast.LENGTH_SHORT).show();
                                }
                            });
                            inputDialog5.dismiss();
                        }
                    }
                });
                break;
            case R.id.btnClearLocal:
//                OHLPush.clearLocalNotifications();
                OHLPush.clearLocalNotifications(new OHLPushCallback<Boolean>() {
                    @Override
                    public void onCallback(Boolean data) {
                        Toast.makeText(MobSDK.getContext(), "清除本地通知:" + data, Toast.LENGTH_LONG).show();
                    }
                });
                break;
            case R.id.btnClearAll:
                OHLPush.clearAllNotification();
                Toast.makeText(MobSDK.getContext(), "清除所有通知", Toast.LENGTH_LONG).show();
                break;
            case R.id.btnClearBadge:
                OHLPush.setBadgeCounts(0);
                Toast.makeText(MobSDK.getContext(), "清除所有角标", Toast.LENGTH_LONG).show();
                break;
            case R.id.restartPush:
                OHLPush.restartPush();
                Toast.makeText(MobSDK.getContext(), "启动push", Toast.LENGTH_LONG).show();
                break;
            case R.id.stopPush:
                OHLPush.stopPush();
                Toast.makeText(MobSDK.getContext(), "关闭push", Toast.LENGTH_LONG).show();
                break;
            case R.id.isStopPush:
                OHLPush.isPushStopped(new OHLPushCallback<Boolean>() {
                    @Override
                    public void onCallback(Boolean data) {
                        Toast.makeText(MobSDK.getContext(), "是否关闭push" + data, Toast.LENGTH_LONG).show();
                    }
                });
                break;
            case R.id.create_notification_channel_btn: {
                if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
                    NotificationManager notificationManager = (NotificationManager) MobSDK.getContext().getSystemService(Context.NOTIFICATION_SERVICE);
                    String channelId = notificationChannelIdEdt.getText().toString();
                    if (TextUtils.isEmpty(channelId)) {
                        Toast.makeText(MobSDK.getContext(), "channel Id can not be null", Toast.LENGTH_LONG).show();
                        return;
                    }
                    String channelName = notificationChannelNameEdt.getText().toString();
                    if (TextUtils.isEmpty(channelName)) {
                        Toast.makeText(MobSDK.getContext(), "channel Name can not be null", Toast.LENGTH_LONG).show();
                        return;
                    }
                    String channelImportance = notificationChannelImportanceEdt.getText().toString();
                    if (TextUtils.isEmpty(channelImportance)) {
                        Toast.makeText(MobSDK.getContext(), "channel Importance can not be null", Toast.LENGTH_LONG).show();
                        return;
                    }
                    int importance = -1;
                    try {
                        importance = Integer.parseInt(channelImportance);
                    } catch (NumberFormatException e) {
                        e.printStackTrace();
                        return;
                    }
                    if (importance < 0 || importance > 5) {
                        Toast.makeText(MobSDK.getContext(), "channelImportance must be 0~5", Toast.LENGTH_LONG).show();
                        return;
                    }
                    NotificationChannel channel = new NotificationChannel(channelId, channelName, NotificationManager.IMPORTANCE_DEFAULT);
                    notificationManager.createNotificationChannel(channel);
                    Toast.makeText(MobSDK.getContext(), "已创建", Toast.LENGTH_LONG).show();
                } else {
                    Toast.makeText(MobSDK.getContext(), "不支持创建通道", Toast.LENGTH_LONG).show();
                }
            }
            break;
            case R.id.check_tcp_btn:
                checkTcpStatus.setText(getContext().getString(R.string.check_tcp_status));
                OHLPush.checkTcpStatus(new OHLPushCallback<Boolean>() {
                    @Override
                    public void onCallback(final Boolean data) {
                        runOnUIThread(new Runnable() {
                            @Override
                            public void run() {
                                checkTcpStatus.setText(getContext().getString(R.string.check_tcp_status) + ":" + data);
                            }
                        });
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
                int badge = -1;
                try {
                    badge = Integer.parseInt(badgeEdt.getText().toString());
                } catch (Throwable e) {
                    e.printStackTrace();
                }
                if (badge >= 0) {
                    OHLPush.setBadgeCounts(badge);
                    Toast.makeText(MobSDK.getContext(), "已调用设置角标", Toast.LENGTH_LONG).show();
                } else {
                    Toast.makeText(MobSDK.getContext(), "请正确设置角标数！！！", Toast.LENGTH_LONG).show();
                }
            }
            break;
            case R.id.startTest:
                c++;
                if (c >= 10) {
                    getContext().startActivity(new Intent(getContext(), TestActivity.class));
                }
                break;
            case R.id.startTestMdc:
                c++;
                if (c >= 10) {
                    getContext().startActivity(new Intent(getContext(), TestMdcActivity.class));
                }
                break;
            case R.id.setMaxNotificationCount:
                try {
                    int count = Integer.parseInt(maxNotificationCountEdt.getText().toString());
                    if (count <= 0) {
                        return;
                    }
                    OHLPush.setNotificationMaxCount(count);
                    Toast.makeText(MobSDK.getContext(), "已设置最多显示通知数" + count, Toast.LENGTH_LONG).show();
                    break;
                } catch (Exception e) {
                    Toast.makeText(MobSDK.getContext(), "请检查您的数据格式是否为数字", Toast.LENGTH_LONG).show();
                }
            case R.id.set_care_top_event_btn:
                Toast.makeText(MobSDK.getContext(), "已设置触发事件", Toast.LENGTH_LONG).show();
                String eventsStr = careTopEventEdt.getText().toString();
                String[] eventStrs = eventsStr.split(",");
                if (eventStrs != null) {
                    int size = eventStrs.length;
                    if (size <= 0) {
                        return;
                    }
                    int[] events = new int[size];
                    for (int i = 0; i < eventStrs.length; i++) {
                        try {
                            int event = Integer.parseInt(eventStrs[i]);
                            events[i] = event;
                        } catch (NumberFormatException e) {
                            e.printStackTrace();
                        }
                    }
                    OHLPush.setCareTopEvents(events);
                }
                break;
            case R.id.strengthenConnectAbility_cb:
                OHLPush.controlSCA(strengthenConnectAbilityCb.isChecked());
                Toast.makeText(MobSDK.getContext(), "已设置是否强化网络监听为"+strengthenConnectAbilityCb.isChecked(), Toast.LENGTH_LONG).show();
                break;
            case R.id.kill_Process:
                System.exit(0);
                break;
            case R.id.isNotificationsEnabled:
                OHLPush.isNotificationsEnabled(new OHLPushCallback<Boolean>() {
                    @Override
                    public void onCallback(Boolean data) {
                        Toast.makeText(MobSDK.getContext(), "通知权限是否开启:" + data, Toast.LENGTH_SHORT).show();
                    }
                });
                break;
            case R.id.bind_custom_kv:
//                InputParamsDialog bindDialog = new InputParamsDialog(activity);
//                bindDialog.setDialogTitle(R.string.update_custom_key);
//                bindDialog.setDialogLeftBtn(R.string.input_cancel);
//                bindDialog.setDialogRightBtn(R.string.input_ok);
//                bindDialog.show();
//                bindDialog.getKeyEditText().setHint(R.string.custom_key);
//                bindDialog.getValueEditText().setHint(R.string.custom_value);
//                bindDialog.getKeyEditText().setInputType(EditorInfo.TYPE_CLASS_TEXT);
//                bindDialog.getValueEditText().setInputType(EditorInfo.TYPE_CLASS_TEXT);
//                bindDialog.getRightBtn().setOnClickListener(new View.OnClickListener() {
//                    @Override
//                    public void onClick(View v) {
//                        String[] customK = bindDialog.getKeyEditText().getText().toString().split(",");
//                        String[] customV = bindDialog.getValueEditText().getText().toString().split(",");
//                        int count = Math.min(customK.length, customV.length);
//                        Map<String, String> map = new HashMap<>();
//                        for (int i = 0; i < count; i++) {
//                            map.put(customK[i], customV[i]);
//                        }
//                        OHLPush.bindPersonalizedParams(map, new OHLPushCallback<OHLPushResult>() {
//                            @Override
//                            public void onCallback(OHLPushResult data) {
//                                Toast.makeText(MobSDK.getContext(), "更新参数含义返回结果:" + HashonHelper.fromObject(data), Toast.LENGTH_SHORT).show();
//                            }
//                        });
//                        bindDialog.dismiss();
//                    }
//                });
                break;
            case R.id.unbind_custom_kv:
//                InputDialog unbindDialog = new InputDialog(activity);
//                unbindDialog.setDialogTitle(R.string.update_custom_key);
//                unbindDialog.setDialogLeftBtn(R.string.input_cancel);
//                unbindDialog.setDialogRightBtn(R.string.input_ok);
//                unbindDialog.show();
//                unbindDialog.getEditText().setHint(R.string.custom_key);
//                unbindDialog.getEditText().setInputType(EditorInfo.TYPE_CLASS_TEXT);
//                unbindDialog.getRightBtn().setOnClickListener(new View.OnClickListener() {
//                    @Override
//                    public void onClick(View v) {
//                        String[] unBindCustomK = unbindDialog.getEditText().getText().toString().split(",");
//                        OHLPush.unBindPersonalizedParams(unBindCustomK, new OHLPushCallback<OHLPushResult>() {
//                            @Override
//                            public void onCallback(OHLPushResult data) {
//                                Toast.makeText(MobSDK.getContext(), "删除参数含义返回结果:" + HashonHelper.fromObject(data), Toast.LENGTH_SHORT).show();
//                            }
//                        });
//                        unbindDialog.dismiss();
//                    }
//                });
//                break;
            case R.id.delete_all_custom_key:
//                OHLPush.clearPersonalizedParams(new OHLPushCallback<OHLPushResult>() {
//                    @Override
//                    public void onCallback(OHLPushResult data) {
//                        Toast.makeText(MobSDK.getContext(), "清空所有参数含义返回结果:" + HashonHelper.fromObject(data), Toast.LENGTH_SHORT).show();
//                    }
//                });
                break;
            case R.id.setToken:
                EditText tokenEdt = findViewById(R.id.tokenEdt);
                String token = tokenEdt.getText().toString();
                OHLPush.setDeviceTokenByUser(token);
                break;
            case R.id.set_channel_token:
                EditText channelEdt = findViewById(R.id.channelEdt);
                EditText channelTokenEdt = findViewById(R.id.channel_tokenEdt);
                String channel = channelEdt.getText().toString();
                String channelToken = channelTokenEdt.getText().toString();
                OHLPush.setDeviceTokenByUser(channel, channelToken);
                break;
            case R.id.but_gf_open:
//                OHLPush.setGeofenceStatus(true);
                break;
            case R.id.but_gf_close:
//                OHLPush.setGeofenceStatus(false);
                break;
            case R.id.but_gf_get:
//                OHLPush.getGeofenceStatus(new OHLPushCallback<Boolean>() {
//                    @Override
//                    public void onCallback(Boolean aBoolean) {
//                        Toast.makeText(activity, "GeofenceStatus:" + aBoolean, Toast.LENGTH_SHORT).show();
//                    }
//                });
                break;
            case R.id.but_delete_gf_id:
//                EditText deleteGfidEdt = findViewById(R.id.delete_gf_id);
//                String id = deleteGfidEdt.getText().toString();
//                if (!TextUtils.isEmpty(id)){
//                    OHLPush.deleteGeofence(id);
//                }else {
//                    Toast.makeText(activity, "围栏id为空", Toast.LENGTH_SHORT).show();
//                }
                break;
            case R.id.setIcon:
                OHLPush.setNotifyIcon(R.raw.raw_img);
                break;
            case R.id.removeIcon:
                OHLPush.setNotifyIcon(0);
                break;
        }
    }
}
