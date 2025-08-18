package com.ohaola.sdk.push.demo;

import android.Manifest;
import android.app.Activity;
import android.app.admin.DeviceAdminReceiver;
import android.app.admin.DevicePolicyManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import com.mob.MobSDK;
import com.mob.commons.authorize.DeviceAuthorizer;
import com.mob.tools.utils.Data;
import com.mob.tools.utils.Hashon;
import com.ohaola.commons.OHLPUSH;

import java.lang.reflect.Method;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class TestMdcActivity extends Activity {
    //	private static final String SCHEME = "happyanimal3://launchapp/redirect?from=mobtech&launch_quiet_mode=true";
//	private static final String SCHEME = "mlink://com.mob.notification.demo.linkone";
    private static final String SCHEME = "mlink://com.mob.notification.demo.linkone";
    private EditText schemeEdit, oaidEdit, delayEdit, homeSchemeDelayTimeEdit;
    private ExecutorService executorService = Executors.newSingleThreadExecutor();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_test_mdc);
        initView();
    }

    private void initView() {
        TextView hint = findViewById(R.id.hint);
        hint.setSelected(true);
        schemeEdit = findViewById(R.id.scheme_et);
        oaidEdit = findViewById(R.id.oaid);
        delayEdit = findViewById(R.id.delay_time);
        homeSchemeDelayTimeEdit = findViewById(R.id.home_scheme_delay_time);
        findViewById(R.id.back).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
        findViewById(R.id.scene_1).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                new Thread(new Runnable() {
                    @Override
                    public void run() {
                        int delayTime = 0;
                        try {
                            delayTime = Integer.parseInt(delayEdit.getText().toString());
                        } catch (NumberFormatException e) {
                            e.printStackTrace();
                        }
                        if (delayTime > 0) {
                            try {
                                Thread.sleep(delayTime * 1000);
                            } catch (InterruptedException e) {
                                e.printStackTrace();
                            }
                        }
                        startTargetActivity();
                    }
                }).start();

            }
        });

        findViewById(R.id.scene_3).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(1);
            }
        });
        findViewById(R.id.scene_4).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(10);
            }
        });
        findViewById(R.id.scene_5).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                new Thread(new Runnable() {
                    @Override
                    public void run() {
                        //点击按钮后等待一会执行
                        int delayTime = 0;
                        try {
                            delayTime = Integer.parseInt(delayEdit.getText().toString());
                        } catch (NumberFormatException e) {
                            e.printStackTrace();
                        }
                        if (delayTime > 0) {
                            try {
                                Thread.sleep(delayTime * 1000);
                            } catch (InterruptedException e) {
                                e.printStackTrace();
                            }
                        }
                        //启动home
                        tiHome();
                        //延时200ms
                        try {
                            Thread.sleep(200);
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                        //启动link
                        startTargetActivity();
                        //延时2s
                        try {
                            int delay = getHomeSchemeDelayTime();
                            if (delay > 0) {
                                Thread.sleep(delay);
                            }
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                        tiHome();

                    }
                }).start();
            }
        });
        executorService.execute(new Runnable() {
            @Override
            public void run() {
                final String oaid = getOaid();
                if (!TextUtils.isEmpty(oaid)) {
                    runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            oaidEdit.setText(oaid);
                        }
                    });
                }
            }
        });
    }

    private void startActivity(final int MAX) {
        new Thread(new Runnable() {
            @Override
            public void run() {
                int delayTime = 0;
                try {
                    delayTime = Integer.parseInt(delayEdit.getText().toString());
                } catch (NumberFormatException e) {
                    e.printStackTrace();
                }
                if (delayTime > 0) {
                    try {
                        Thread.sleep(delayTime * 1000);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
                int count = 1;
                while (count < MAX + 1) {
                    Log.e("wff", "第" + count + "次拉起");
                    startTargetActivity();
                    try {
                        Thread.sleep(100);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                    tiHome();
                    try {
                        Thread.sleep(1000);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                    count++;
                }
            }
        }).start();
    }

    private void requestPermission() {
        if (Build.VERSION.SDK_INT < 23) {
            return;
        }
        if (PackageManager.PERMISSION_GRANTED != ContextCompat.checkSelfPermission(this, Manifest.permission.WRITE_EXTERNAL_STORAGE) || PackageManager.PERMISSION_GRANTED != ContextCompat.checkSelfPermission(this, Manifest.permission.READ_EXTERNAL_STORAGE)) {
            ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.WRITE_EXTERNAL_STORAGE, Manifest.permission.READ_EXTERNAL_STORAGE}, 1);
        }
    }

    private void tiHome() {
        sh(this);
    }

    public int sh(Context context) {
        Log.e("mobpush", "切换home");
        Intent intent = new Intent(Intent.ACTION_MAIN);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        intent.addCategory(Intent.CATEGORY_HOME);
        intent.addCategory(Intent.CATEGORY_DEFAULT);
        context.startActivity(intent);
        return 1;
    }

    public void lockScreen() {
        DevicePolicyManager policyManager = (DevicePolicyManager) getSystemService(Context.DEVICE_POLICY_SERVICE);
        ComponentName componentName = new ComponentName(this, LockReceiver.class);
        if (policyManager.isAdminActive(componentName)) {//判断是否有权限(激活了设备管理器)
            policyManager.lockNow();// 直接锁屏
            android.os.Process.killProcess(android.os.Process.myPid());
        } else {
            activeManager();//激活设备管理器获取权限
        }
    }

    private void activeManager() {
        //使用隐式意图调用系统方法来激活指定的设备管理器
        ComponentName componentName = new ComponentName(this, LockReceiver.class);
        Intent intent = new Intent(DevicePolicyManager.ACTION_ADD_DEVICE_ADMIN);
        intent.putExtra(DevicePolicyManager.EXTRA_DEVICE_ADMIN, componentName);
        intent.putExtra(DevicePolicyManager.EXTRA_ADD_EXPLANATION, "一键锁屏");
        startActivity(intent);
    }

    public static class LockReceiver extends DeviceAdminReceiver {


        @Override
        public void onReceive(Context context, Intent intent) {
            super.onReceive(context, intent);
            System.out.println("onreceiver");
        }

        @Override
        public void onEnabled(Context context, Intent intent) {
            System.out.println("激活使用");
            super.onEnabled(context, intent);
        }

        @Override
        public void onDisabled(Context context, Intent intent) {
            System.out.println("取消激活");
            super.onDisabled(context, intent);
        }


    }

    private void startTargetActivity() {
        Log.e("mobpush", "启动scheme");
        String uriString = schemeEdit.getText().toString();
        if (TextUtils.isEmpty(uriString)) {
//			uriString = SCHEME;
            runOnUiThread(new Runnable() {
                @Override
                public void run() {
                    Toast.makeText(TestMdcActivity.this, "请先设置调转链接", Toast.LENGTH_SHORT).show();
                }
            });
            return;
        }

        try {
            Intent intent = (Intent) getLaunchIntent(uriString).get(0)[2];
            startActivity(intent);
//            checkAndStartActivityAMTF(intent);
        } catch (final Exception e) {
            e.printStackTrace();
            runOnUiThread(new Runnable() {
                @Override
                public void run() {
                    Toast.makeText(TestMdcActivity.this, "请确认已安装跳转app,\n" + e.getMessage(), Toast.LENGTH_SHORT).show();
                }
            });
        }
    }

    private int checkAndStartActivityAMTF(Intent intent) {
        //startActivity: 0代表activity不存在, 1代表成功, 2代表异常, 3代表拉活的包和当前包名一样
        int res = 0;
        //剔除掉自己拉活自己的情况
        try {
            Bundle bundle = new Bundle();
            bundle.putBoolean("android.activity.avoidMoveToFront", true);
            //解决目标的效果被其他应用覆盖失效的问题
            bundle.putInt("android.activity.activityType", 3);
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.JELLY_BEAN) {
                startActivity(intent, bundle);
                res = 1;
            }
        } catch (Throwable t) {
            t.printStackTrace();
            res = 2;
        }
        return res;
    }

    public List<Object[]> getLaunchIntent(String scheme) {
        if (TextUtils.isEmpty(scheme)) {
            return null;
        }
        Intent intent = new Intent();
        Uri uri = Uri.parse(scheme);
        intent.setData(uri);
        PackageManager pm = getPackageManager();
        List<ResolveInfo> tmpList = pm.queryIntentActivities(intent, 0);
        if (tmpList == null || tmpList.isEmpty()) {
            return null;
        }
        List<Object[]> list = new ArrayList<Object[]>();
        Intent tmpIntent;
        Object[] objs;
        for (ResolveInfo item : tmpList) {
            tmpIntent = new Intent(Intent.ACTION_VIEW);
            //抹去痕迹
            tmpIntent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_EXCLUDE_FROM_RECENTS);
            tmpIntent.setData(uri);
            String md5 = "";
            try {
                md5 = Data.MD5(item.activityInfo.packageName.getBytes("utf-8"));
            } catch (Throwable t) {
            }
            HashMap<String, Object> paramMap = new HashMap<String, Object>();
            paramMap.put("id", String.valueOf(System.currentTimeMillis()));
            paramMap.put("code", 1010);
            paramMap.put("ctime", System.currentTimeMillis());
            paramMap.put("sid", "sid100100100");
            paramMap.put("duid", DeviceAuthorizer.authorize(new OHLPUSH()));
            paramMap.put("appkey", MobSDK.getAppkey());
            paramMap.put("sdi", "sdi100100100");
            String param = new Hashon().fromHashMap(paramMap);
            String encodeStr = Data.Base64AES(param, "aavu8xsGsQjCcQ==");
            tmpIntent.putExtra("ppCcQq", "" + System.currentTimeMillis() + new SecureRandom().nextInt(1000));
            tmpIntent.putExtra("ed", encodeStr);
            tmpIntent.setComponent(new ComponentName(item.activityInfo.packageName, item.activityInfo.name));
            objs = new Object[]{item.activityInfo.packageName, item.activityInfo.name, tmpIntent, md5, item.activityInfo.exported};
            list.add(objs);
        }
        return list;
    }

    private String getOaid() {
        String oaid = null;
        String oaid_md5 = null;
        try {
            Class clz = Class.forName("com.mob.commons.b.d");
            Method m = clz.getDeclaredMethod("c", Context.class);
            m.setAccessible(true);
            oaid = (String) m.invoke(null, getApplicationContext());
        } catch (Throwable t) {
            t.printStackTrace();
        }

        if (!TextUtils.isEmpty(oaid)) {
            oaid_md5 = Data.MD5(oaid);
        }
        return oaid_md5;
    }

    private int getHomeSchemeDelayTime() {
        try {
            return Integer.parseInt(homeSchemeDelayTimeEdit.getText().toString());
        } catch (Exception e) {

        }
        return 0;
    }
}