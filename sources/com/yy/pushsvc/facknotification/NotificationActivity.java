package com.yy.pushsvc.facknotification;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.view.animation.TranslateAnimation;
import android.widget.LinearLayout;
import com.live.party.R;
import com.yy.hiidostatis.defs.obj.Property;
import com.yy.pushsvc.locknotification.ClipLinearview;
import com.yy.pushsvc.receiver.YYPushMsgDispatcher;
import com.yy.pushsvc.report.PushReporter;
import com.yy.pushsvc.template.NoficationBar;
import com.yy.pushsvc.util.PushLog;
import com.yy.pushsvc.util.ScreenUtil;

/* JADX INFO: loaded from: classes10.dex */
public class NotificationActivity extends Activity {
    private long createTime;
    private NotificationEntity entity;
    private FakeNotificationConfig fakeConfig;
    private boolean isFinishAct;
    private GestureDetector mDetector;
    private ClipLinearview notificationView;

    public NotificationActivity() {
    }

    static /* synthetic */ ClipLinearview access$000(NotificationActivity r0) {
        return r0.notificationView;
    }

    static /* synthetic */ void access$100(NotificationActivity r0) {
        r0.hideNotificationView();
    }

    static /* synthetic */ long access$200(NotificationActivity r2) {
        return r2.createTime;
    }

    private int getNotificationWidth() {
        WindowManager r0 = (WindowManager) getSystemService("window");
        DisplayMetrics r1 = new DisplayMetrics();
        r0.getDefaultDisplay().getMetrics(r1);
        if (ScreenUtil.isLandscape(this) == false) goto L6;
        return r1.heightPixels;
    L6:
        return r1.widthPixels;
    }

    private void hideNavigation() {
        WindowManager.LayoutParams r0 = getWindow().getAttributes();
        r0.systemUiVisibility = 2050;
        getWindow().setAttributes(r0);
    }

    private void hideNotificationView() {
        PushLog.inst().log("NotificationActivity,showTime=" + this.fakeConfig.getShowTime());
        this.notificationView.postDelayed(new AnonymousClass4(this), (long) this.fakeConfig.getShowTime());
    }

    private void initDetector() {
        this.mDetector = new GestureDetector(this, new AnonymousClass2(this));
    }

    private void reportShow(long r8, String r10, String r11, String r12) {
        YYPushMsgDispatcher.getInstance().onPushSDKNotificationShow(r8, r10.getBytes(), r12, 2, this);
        Property r13 = new Property();
        r13.putString("msgid", String.valueOf(r8));
        r13.putString("pushid", String.valueOf(r11));
        PushReporter.getInstance().reportNotificationEventToHiido(getApplicationContext(), "PushFackNotificationShow", r12, r13);
    }

    private void setStatusBarColor() {
        getWindow().addFlags(Integer.MIN_VALUE);
        getWindow().clearFlags(67108864);
        getWindow().setStatusBarColor(0);
    }

    public static void startMyself(Context r2, NotificationEntity r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        Intent r0 = new Intent(r2, NotificationActivity.class);
        r0.addFlags(536870912);
        r0.setFlags(67108864);
        r0.setFlags(268435456);
        r0.putExtra("INTENT_ENTITY", r3);
        r2.startActivity(r0);
        PushLog.inst().log("NotificationActivity,startActivity()");
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent r5) {
        GestureDetector r0 = this.mDetector;     // Catch: Throwable -> L8
        if (r0 == null) goto L11;
        if (r0.onTouchEvent(r5) == false) goto L11;
        return true;
    L11:
        return super.dispatchTouchEvent(r5);
    L8:
        th = move-exception;
        PushLog.inst().log("NotificationActivity.erro= " + th.toString());
        goto L11
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(0, R.anim.notification_finish_exit);
    }

    public void finishAct() {
    L7:
        th = move-exception;
        PushLog.inst().log("NotificationActivity,finishAct,erro=" + th);
        finish();
        return;
    L3:
        if (this.isFinishAct == false) goto L5;
        return;
    L5:
        this.isFinishAct = true;     // Catch: Throwable -> L7
        topFinishToViewLocation(this.notificationView, 300);     // Catch: Throwable -> L7
        this.notificationView.postDelayed(new AnonymousClass3(this), 400);     // Catch: Throwable -> L7
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle r7) {
        super.onCreate(r7);
        PushLog.inst().log("NotificationActivity,onCreate()");     // Catch: Throwable -> L16
        this.createTime = System.currentTimeMillis();     // Catch: Throwable -> L16
        this.fakeConfig = FakeNotificationManager.getInstance().getFakeConfig();     // Catch: Throwable -> L16
        this.entity = (NotificationEntity) getIntent().getSerializableExtra("INTENT_ENTITY");     // Catch: Throwable -> L16
        hideNavigation();     // Catch: Throwable -> L16
        setStatusBarColor();     // Catch: Throwable -> L16
        setContentView(R.layout.notification_act);     // Catch: Throwable -> L16
        ClipLinearview r8 = (ClipLinearview) findViewById(R.id.notification_view);     // Catch: Throwable -> L16
        this.notificationView = r8;     // Catch: Throwable -> L16
        r8.setRadius(5);     // Catch: Throwable -> L16
        if (ScreenUtil.isLandscape(this) == false) goto L6;
        LinearLayout.LayoutParams r9 = (LinearLayout.LayoutParams) this.notificationView.getLayoutParams();     // Catch: Throwable -> L16
        r9.width = getNotificationWidth();     // Catch: Throwable -> L16
        this.notificationView.setLayoutParams(r9);     // Catch: Throwable -> L16
    L6:
        boolean r10 = new NoficationBar().isDarkNotificationBar(this);     // Catch: Throwable -> L16
        ClipLinearview r0 = this.notificationView;     // Catch: Throwable -> L16
        if (r10 == false) goto L9;
        int r11 = -16777216;
    L10:
        r0.setBackgroundColor(r11);     // Catch: Throwable -> L16
        final View r12 = new ViewBuilder().getNotificationView(this.entity, this.notificationView, this);     // Catch: Throwable -> L16
        if (r12 != null) goto L13;
        PushLog.inst().log("NotificationActivity,view=null");     // Catch: Throwable -> L16
        finish();     // Catch: Throwable -> L16
    L14:
        initDetector();     // Catch: Throwable -> L16
        return;
    L13:
        this.notificationView.postDelayed(new AnonymousClass1(this, r12), 2000);     // Catch: Throwable -> L16
        NotificationEntity r13 = this.entity;     // Catch: Throwable -> L16
        reportShow(r13.msgId, r13.pushId, r13.payload, r13.channelType);     // Catch: Throwable -> L16
        goto L14
    L9:
        r11 = -1;
    L16:
        th = move-exception;
        finish();
        PushLog.inst().log("NotificationActivity,onCreate(),erro=" + th.toString());
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        PushLog.inst().log("NotificationActivity,onDestroy");
    }

    public void topFinishToViewLocation(View r11, long r12) {
        TranslateAnimation r9 = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 0.0f, 1, -1.0f);
        r9.setDuration(r12);
        r11.clearAnimation();
        r11.setAnimation(r9);
        r11.setVisibility(8);
    }

    public void topMoveToViewLocation(View r11, long r12) {
        r11.setVisibility(0);
        TranslateAnimation r0 = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, -1.0f, 1, 0.0f);
        r0.setDuration(r12);
        r11.clearAnimation();
        r11.setAnimation(r0);
    }
}
