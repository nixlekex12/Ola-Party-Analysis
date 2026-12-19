package com.yy.pushsvc.locknotification;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.KeyguardManager;
import android.app.WallpaperManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.RequiresApi;
import androidx.core.content.ContextCompat;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.live.party.R;
import com.yy.hiidostatis.defs.obj.Property;
import com.yy.pushsvc.receiver.YYPushMsgDispatcher;
import com.yy.pushsvc.report.PushReporter;
import com.yy.pushsvc.template.NoficationBar;
import com.yy.pushsvc.util.PushLog;
import com.yy.pushsvc.util.RomUtils;
import com.yy.pushsvc.util.TimeUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public class LockActivity extends Activity {
    private Runnable autoLoop;
    private float downY;
    private ArrayList<LockInfo> entity;
    private boolean isRoll;
    private LinearLayout llUnlock;
    private ViewPager.OnPageChangeListener mOnPageChangeListener;
    private LockIndicator mPagerNavigation;
    private TextView mTimeTv;
    private TextView mYearTv;
    private View.OnTouchListener onTouchListener;
    private ViewPagerAdapter pagerAdapter;
    private SystemTimeChangedReceiver receiver;
    private View rlSwipeUnlock;
    private int scrollState;
    private TextView tvUnlock;
    private ViewPager viewpager;
    private List<View> views;

    class AutoLoopRunnable implements Runnable {
        final /* synthetic */ LockActivity this$0;

        AutoLoopRunnable(LockActivity r1) {
            this.this$0 = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
        L16:
            th = move-exception;
            PushLog.inst().log("LockActivity，AutoLoopRunnable,erro = " + th);
            return;
        L3:
            if (this.this$0.isFinishing() == false) goto L5;
            return;
        L5:
            if (LockActivity.access$400(this.this$0) == 0) goto L7;
        L14:
            LockActivity.access$700(this.this$0).postDelayed(LockActivity.access$800(this.this$0), 5000);     // Catch: Throwable -> L16
            return;
        L7:
            if (LockActivity.access$100(this.this$0) == false) goto L9;
            LockActivity.access$700(this.this$0).setCurrentItem(LockActivity.access$700(this.this$0).getCurrentItem() + 1, true);     // Catch: Throwable -> L16
            goto L14
        L9:
            ViewPager r0 = LockActivity.access$700(this.this$0);     // Catch: Throwable -> L16
            if (LockActivity.access$700(this.this$0).getCurrentItem() != 0) goto L12;
            int r2 = 1;
        L13:
            r0.setCurrentItem(r2, true);     // Catch: Throwable -> L16
            goto L14
        L12:
            r2 = 0;
            goto L13
        }
    }

    class SystemTimeChangedReceiver extends BroadcastReceiver {
        final /* synthetic */ LockActivity this$0;

        SystemTimeChangedReceiver(LockActivity r1) {
            this.this$0 = r1;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context r3, Intent r4) {
        L6:
            th = move-exception;
            PushLog.inst().log("LockActivity，SystemTimeChangedReceiver,erro = " + th);
            return;
        L3:
            if (r4.getAction().equals("android.intent.action.TIME_TICK") == false) goto L11;
            LockActivity.access$500(this.this$0);     // Catch: Throwable -> L6
            return;
        }
    }

    class ViewPagerAdapter extends PagerAdapter {
        final /* synthetic */ LockActivity this$0;

        ViewPagerAdapter(LockActivity r1) {
            this.this$0 = r1;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public void destroyItem(ViewGroup r5, int r6, Object r7) {
        L12:
            th = th;
            int r0 = r6;
        L14:
            PushLog.inst().log("LockActivity,destroyItem,erro = " + th + ",position=" + r6 + ",dataPosition = " + r0);
            return;
        L4:
            if (LockActivity.access$100(this.this$0) == false) goto L10;
            r0 = r6 % LockActivity.access$200(this.this$0).size();     // Catch: Throwable -> L12
            PushLog.inst().log("LockActivity,destroyItem,position= " + r6 + ",dataPosition = " + r0);     // Catch: Throwable -> L8
            r5.removeView((View) LockActivity.access$200(this.this$0).get(r0));     // Catch: Throwable -> L8
        L18:
            return;
        L8:
            th = th;
            goto L14
        L10:
            r5.removeView((View) LockActivity.access$200(this.this$0).get(r6));     // Catch: Throwable -> L12
            goto L18
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
        L7:
            th = move-exception;
            PushLog.inst().log("LockActivity，ViewPagerAdapter,erro = " + th);
            return 0;
        L3:
            if (LockActivity.access$100(this.this$0) == true) goto L12;
            return LockActivity.access$200(this.this$0).size();
        L12:
            return Integer.MAX_VALUE;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public Object instantiateItem(ViewGroup r6, int r7) {
            int r1 = 0;
        L11:
            th = th;
        L12:
            PushLog.inst().log("LockActivity,instantiateItem,erro = " + th + ",position=" + r7 + ",dataPosition = " + r1);
        L13:
            r7 = r1;
        L15:
            return LockActivity.access$200(this.this$0).get(r7);
        L4:
            if (LockActivity.access$100(this.this$0) == false) goto L16;
            r1 = r7 % LockActivity.access$200(this.this$0).size();     // Catch: Throwable -> L11
            PushLog.inst().log("LockActivity,instantiateItem,position= " + r7 + ",dataPosition = " + r1);     // Catch: Throwable -> L11
            r6.addView((View) LockActivity.access$200(this.this$0).get(r1));     // Catch: Throwable -> L11
            goto L13
        L16:
            r6.addView((View) LockActivity.access$200(this.this$0).get(r7));     // Catch: Throwable -> L9
        L9:
            th = th;
            r1 = r7;
            goto L12
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public boolean isViewFromObject(View r1, Object r2) {
            if (r1 != r2) goto L4;
            return true;
        L4:
            return false;
        }
    }

    public LockActivity() {
        this.autoLoop = new AutoLoopRunnable(this);
        this.mOnPageChangeListener = new AnonymousClass2(this);
        this.onTouchListener = new AnonymousClass3(this);
    }

    static /* synthetic */ void access$000(LockActivity r0) {
        r0.keyguardFinish();
    }

    static /* synthetic */ boolean access$100(LockActivity r0) {
        return r0.isRoll;
    }

    static /* synthetic */ List access$200(LockActivity r0) {
        return r0.views;
    }

    static /* synthetic */ LockIndicator access$300(LockActivity r0) {
        return r0.mPagerNavigation;
    }

    static /* synthetic */ int access$400(LockActivity r0) {
        return r0.scrollState;
    }

    static /* synthetic */ int access$402(LockActivity r0, int r1) {
        r0.scrollState = r1;
        return r1;
    }

    static /* synthetic */ void access$500(LockActivity r0) {
        r0.setCurTime();
    }

    static /* synthetic */ float access$600(LockActivity r0) {
        return r0.downY;
    }

    static /* synthetic */ float access$602(LockActivity r0, float r1) {
        r0.downY = r1;
        return r1;
    }

    static /* synthetic */ ViewPager access$700(LockActivity r0) {
        return r0.viewpager;
    }

    static /* synthetic */ Runnable access$800(LockActivity r0) {
        return r0.autoLoop;
    }

    private void hideNavigation() {
        WindowManager.LayoutParams r0 = getWindow().getAttributes();     // Catch: Throwable -> L4
        r0.systemUiVisibility = 2050;     // Catch: Throwable -> L4
        getWindow().setAttributes(r0);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        PushLog.inst().log("LockActivity,hideNavigation error:" + th);
    }

    private void initView() {
        this.viewpager = (ViewPager) findViewById(R.id.ll_lock_pager_viewpager);     // Catch: Throwable -> L10
        this.mPagerNavigation = (LockIndicator) findViewById(R.id.tv_lock_pager_navigation);     // Catch: Throwable -> L10
        this.mTimeTv = (TextView) findViewById(R.id.tv_lock_pager_time);     // Catch: Throwable -> L10
        this.mYearTv = (TextView) findViewById(R.id.tv_lock_pager_year);     // Catch: Throwable -> L10
        this.llUnlock = (LinearLayout) findViewById(R.id.llUnlock);     // Catch: Throwable -> L10
        this.tvUnlock = (TextView) findViewById(R.id.tvUnlock);     // Catch: Throwable -> L10
        View r0 = findViewById(R.id.rlSwipeUnlock);     // Catch: Throwable -> L10
        this.rlSwipeUnlock = r0;     // Catch: Throwable -> L10
        r0.setOnTouchListener(this.onTouchListener);     // Catch: Throwable -> L10
        IntentFilter r1 = new IntentFilter();     // Catch: Throwable -> L10
        r1.addAction("android.intent.action.TIME_TICK");     // Catch: Throwable -> L10
        SystemTimeChangedReceiver r2 = new SystemTimeChangedReceiver(this);     // Catch: Throwable -> L10
        this.receiver = r2;     // Catch: Throwable -> L10
        registerReceiver(r2, r1);     // Catch: Throwable -> L10
        setCurTime();     // Catch: Throwable -> L10
        findViewById(R.id.ll_lock_pager_close).setOnClickListener(new AnonymousClass1(this));     // Catch: Throwable -> L10
        if (this.isRoll == false) goto L7;
        LockIndicator r3 = this.mPagerNavigation;     // Catch: Throwable -> L10
        int r4 = this.views.size() / 2;     // Catch: Throwable -> L10
    L6:
        r3.setSize(r4);     // Catch: Throwable -> L10
        ViewPagerAdapter r5 = new ViewPagerAdapter(this);     // Catch: Throwable -> L10
        this.pagerAdapter = r5;     // Catch: Throwable -> L10
        this.viewpager.setAdapter(r5);     // Catch: Throwable -> L10
        this.viewpager.setOffscreenPageLimit(2);     // Catch: Throwable -> L10
        this.viewpager.setPageTransformer(true, new ZoomOutPagerTransformer(0.8f));     // Catch: Throwable -> L10
        this.viewpager.addOnPageChangeListener(this.mOnPageChangeListener);     // Catch: Throwable -> L10
        return;
    L7:
        r3 = this.mPagerNavigation;     // Catch: Throwable -> L10
        r4 = this.views.size();     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        PushLog.inst().log("LockActivity,initView,erro" + th);
    }

    @RequiresApi
    private boolean isKeyguardLocked() {
        KeyguardManager r1 = (KeyguardManager) getSystemService("keyguard");     // Catch: Throwable -> L7
        if (r1 == null) goto L12;
        return r1.isKeyguardLocked();
    L12:
        return false;
    L7:
        th = move-exception;
        PushLog.inst().log("LockActivity,isKeyguardLocked,erro" + th);
        return false;
    }

    private void keyguardFinish() {
        KeyguardManager r0 = (KeyguardManager) getSystemService("keyguard");     // Catch: Throwable -> L13
        if (r0 != null) goto L5;
    L11:
        finish();     // Catch: Throwable -> L13
        return;
    L5:
        if (Build.VERSION.SDK_INT < 26) goto L11;
        if (RomUtils.isOppo() == true) goto L11;
        if (isKeyguardLocked() == false) goto L11;
        a.a(r0, this, null);     // Catch: Throwable -> L13
    L13:
        th = move-exception;
        PushLog.inst().log("LockActivity,keyguardFinish,erro" + th);
    }

    private void reportShow(long r8, String r10, String r11, String r12) {
        YYPushMsgDispatcher.getInstance().onPushSDKNotificationShow(r8, r10.getBytes(), r12, 2, this);     // Catch: Throwable -> L4
        Property r13 = new Property();     // Catch: Throwable -> L4
        r13.putString("msgid", String.valueOf(r8));     // Catch: Throwable -> L4
        r13.putString("pushid", String.valueOf(r11));     // Catch: Throwable -> L4
        PushReporter.getInstance().reportNotificationEventToHiido(getApplicationContext(), "PushLockNotificationShow", r12, r13);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        PushLog.inst().log("LockActivity,reportShow,erro" + th);
    }

    @SuppressLint({"CheckResult"})
    private void setBlurBackground() {
        Window r0 = getWindow();     // Catch: Exception -> L8
        if (ContextCompat.checkSelfPermission(this, "android.permission.READ_EXTERNAL_STORAGE") == 0) goto L5;
        return;
    L5:
        if (WallpaperManager.getInstance(this).getDrawable() != null) goto L14;
        PushLog.inst().log("LockActivity,wallpaper==null");     // Catch: Exception -> L8
        r0.setBackgroundDrawableResource(R.drawable.icon_gallery_bg_default);     // Catch: Exception -> L8
        return;
    L14:
        return;
    L8:
        e = move-exception;
        PushLog.inst().log("LockActivity,checkSelfPermission error:" + e);
    }

    private void setCurTime() {
        int r0 = TimeUtils.getHourOf24HClock(System.currentTimeMillis());     // Catch: Throwable -> L9
        int r1 = TimeUtils.getMinute(System.currentTimeMillis());     // Catch: Throwable -> L9
        if (r1 >= 10) goto L6;
        TextView r2 = this.mTimeTv;     // Catch: Throwable -> L9
        String r3 = r0 + ":0" + r1;     // Catch: Throwable -> L9
    L5:
        r2.setText(r3);     // Catch: Throwable -> L9
        this.mYearTv.setText(TimeUtils.getFormatTimeString(System.currentTimeMillis(), "year-mon-day"));     // Catch: Throwable -> L9
        return;
    L6:
        r2 = this.mTimeTv;     // Catch: Throwable -> L9
        r3 = r0 + ":" + r1;     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        PushLog.inst().log("LockActivity,setCurTime,erro" + th);
    }

    private void setCurrentItem() {
    L8:
        th = move-exception;
        PushLog.inst().log("LockActivity,setCurrentItem,erro" + th);
        return;
    L3:
        if (this.isRoll == false) goto L5;
        this.viewpager.setCurrentItem(1073741823 - (1073741823 % this.views.size()));     // Catch: Throwable -> L8
    L6:
        startAutoLoop();     // Catch: Throwable -> L8
        return;
    L5:
        this.viewpager.setCurrentItem(0);     // Catch: Throwable -> L8
        goto L6
    }

    private void setLockShow() {
        Window r0 = getWindow();     // Catch: Throwable -> L11
        r0.addFlags(524288);     // Catch: Throwable -> L11
        if (RomUtils.isXiaomi() == false) goto L8;
        if (Build.VERSION.SDK_INT >= 26) goto L8;
        r0.addFlags(4194304);     // Catch: Throwable -> L11
    L8:
        if (Build.VERSION.SDK_INT < 27) goto L16;
        setShowWhenLocked(true);     // Catch: Throwable -> L11
        return;
    L16:
        return;
    L11:
        th = move-exception;
        PushLog.inst().log("LockActivity,setLockShow error:" + th);
    }

    private void setStatusBarColor() {
        getWindow().addFlags(Integer.MIN_VALUE);     // Catch: Throwable -> L6
        getWindow().clearFlags(67108864);     // Catch: Throwable -> L6
        if (Build.VERSION.SDK_INT < 23) goto L11;
        getWindow().setStatusBarColor(0);     // Catch: Throwable -> L6
        return;
    L11:
        return;
    L6:
        th = move-exception;
        PushLog.inst().log("LockActivity,setStatusBarColor error:" + th);
    }

    private void startAutoLoop() {
        List<View> r0 = this.views;     // Catch: Throwable -> L8
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.size() <= 1) goto L14;
        this.viewpager.removeCallbacks(this.autoLoop);     // Catch: Throwable -> L8
        this.viewpager.postDelayed(this.autoLoop, 5);     // Catch: Throwable -> L8
        return;
    L14:
        return;
    L8:
        th = move-exception;
        PushLog.inst().log("LockActivity，startAutoLoop,erro = " + th);
    }

    public static void startMyself(Context r2, ArrayList<LockInfo> r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        PushLog.inst().log("LockActivity,startActivity()");
        Intent r0 = new Intent(r2, LockActivity.class);
        r0.putExtra("INTENT_ENTITY", r3);
        r0.addCategory("android.intent.category.DEFAULT");
        r0.setFlags(268435456);
        r2.startActivity(r0);
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(0, R.anim.notification_finish_exit);
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle r8) {
        PushLog.inst().log("LockActivity,onCreate()");     // Catch: Throwable -> L18
        setImmersiveSticky();     // Catch: Throwable -> L18
        setStatusBarColor();     // Catch: Throwable -> L18
        hideNavigation();     // Catch: Throwable -> L18
        setLockShow();     // Catch: Throwable -> L18
        setBlurBackground();     // Catch: Throwable -> L18
        super.onCreate(r8);     // Catch: Throwable -> L18
        setContentView(R.layout.activity_push_lock_pager);     // Catch: Throwable -> L18
        this.entity = (ArrayList) getIntent().getSerializableExtra("INTENT_ENTITY");     // Catch: Throwable -> L18
        PushLog.inst().log("LockActivity,entitySize=" + this.entity.size());     // Catch: Throwable -> L18
        List<View> r9 = new ViewBuilder().getNotificationView(this, this.entity, new NoficationBar().isDarkNotificationBar(this));     // Catch: Throwable -> L18
        this.views = r9;     // Catch: Throwable -> L18
        if (r9 != null) goto L5;
    L6:
        finish();     // Catch: Throwable -> L18
    L7:
        List<View> r10 = this.views;     // Catch: Throwable -> L18
        if (r10 != null) goto L10;
    L12:
        this.isRoll = false;     // Catch: Throwable -> L18
    L13:
        initView();     // Catch: Throwable -> L18
        Iterator<LockInfo> r11 = this.entity.iterator();     // Catch: Throwable -> L18
    L14:
        if (r11.hasNext() == false) goto L24;
        LockInfo r0 = r11.next();     // Catch: Throwable -> L18
        reportShow(r0.msgId, r0.payload, r0.pushId + "", r0.channelType);     // Catch: Throwable -> L18
        goto L14
    L24:
        return;
    L10:
        if (r10.size() <= 4) goto L12;
        this.isRoll = true;     // Catch: Throwable -> L18
        goto L13
    L5:
        if (r9.size() != 0) goto L7;
    L18:
        th = move-exception;
        finish();
        PushLog.inst().log("LockActivity,onCreate(),erro=" + th.toString());
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        PushLog.inst().log("LockActivity,onDestroy");     // Catch: Throwable -> L7
        this.viewpager.removeCallbacks(this.autoLoop);     // Catch: Throwable -> L7
        SystemTimeChangedReceiver r0 = this.receiver;     // Catch: Throwable -> L7
        if (r0 == null) goto L12;
        unregisterReceiver(r0);     // Catch: Throwable -> L7
        this.receiver = null;     // Catch: Throwable -> L7
        return;
    L12:
        return;
    L7:
        th = move-exception;
        PushLog.inst().log("LockActivity,onDestroy,erro" + th);
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        PushLog.inst().log("LockActivity,onPause");
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        setCurrentItem();
    }

    public void setImmersiveSticky() {
        getWindow().setFlags(67108864, 67108864);     // Catch: Throwable -> L5
        getWindow().getDecorView().setSystemUiVisibility(5888);     // Catch: Throwable -> L5
        return;
    L5:
        th = move-exception;
        PushLog.inst().log("LockActivity,setImmersiveSticky error:" + th);
    }
}
