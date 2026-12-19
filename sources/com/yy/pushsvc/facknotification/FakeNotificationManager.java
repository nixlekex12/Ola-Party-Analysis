package com.yy.pushsvc.facknotification;

import android.content.Context;
import com.yy.hiidostatis.defs.obj.Property;
import com.yy.pushsvc.receiver.ScreenChangeReceiver;
import com.yy.pushsvc.receiver.YYPushMsgDispatcher;
import com.yy.pushsvc.report.PushReporter;
import com.yy.pushsvc.util.ActivityLifecycleHelper;
import com.yy.pushsvc.util.PushLog;
import com.yy.pushsvc.util.ScreenUtil;

/* JADX INFO: loaded from: classes10.dex */
public class FakeNotificationManager implements ScreenChangeReceiver.OnScreenChangeListener {
    private static volatile FakeNotificationManager instance;
    private FakeNotificationConfig fakeConfig;
    private final FakeNotificationCache mCache;
    private volatile boolean unLock;

    private FakeNotificationManager() {
        this.fakeConfig = FakeNotificationConfig.getDefault();
        this.mCache = new FakeNotificationCache();
        YYPushMsgDispatcher.getInstance().addFirst(new FackIntercept());
    }

    public static FakeNotificationManager getInstance() {
        if (instance != null) goto L15;
        monitor-enter(FakeNotificationManager.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (instance != null) goto L9;
        instance = new FakeNotificationManager();     // Catch: Throwable -> L11
    L9:
        monitor-exit(FakeNotificationManager.class);     // Catch: Throwable -> L11
    L15:
        return instance;
    }

    private void reportArrive(Context r3, long r4, String r6, String r7) {
        Property r0 = new Property();     // Catch: Throwable -> L4
        r0.putString("msgid", String.valueOf(r4));     // Catch: Throwable -> L4
        r0.putString("pushid", String.valueOf(r6));     // Catch: Throwable -> L4
        PushReporter.getInstance().reportNotificationEventToHiido(r3, "PushFackNotificationArrive", r7, r0);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        PushLog.inst().log("FakeManager,reportArrive ,erro =" + th);
    }

    public FakeNotificationConfig getFakeConfig() {
        return this.fakeConfig;
    }

    public FakeNotificationManager init(Context r1) {
        this.unLock = ScreenChangeReceiver.getInstance().isUnLock();
        ScreenChangeReceiver.getInstance().registerListener(this);
        return this;
    }

    @Override // com.yy.pushsvc.receiver.ScreenChangeReceiver.OnScreenChangeListener
    public void onScreenOff(Context r1) {
        this.unLock = false;
    }

    @Override // com.yy.pushsvc.receiver.ScreenChangeReceiver.OnScreenChangeListener
    public void onScreenOn(Context r1) {
    }

    @Override // com.yy.pushsvc.receiver.ScreenChangeReceiver.OnScreenChangeListener
    public void onUnlockScreen(final Context r3) {
        this.unLock = true;
        PushLog.inst().log("FakeManager,onUnlockScreen ");
        this.mCache.getEntity(r3, new AnonymousClass1(this, r3));
    }

    public void setFakeConfig(FakeNotificationConfig r1) {
        this.fakeConfig = r1;
    }

    public void showNotification(Context r9, NotificationEntity r10, boolean r11) {
        PushLog.inst().log("FakeManager,context = " + r9 + ",entity=" + r10 + ",fromCache=" + r11);     // Catch: Throwable -> L27
        if (r11 == true) goto L6;
        reportArrive(r9, r10.msgId, r10.pushId, r10.channelType);     // Catch: Throwable -> L27
    L6:
        if (ActivityLifecycleHelper.isForeground() == false) goto L9;
        this.mCache.saveEntity(r9, r10);     // Catch: Throwable -> L27
        PushLog.inst().log("FakeManager,in_foreground");     // Catch: Throwable -> L27
        return;
    L9:
        FakeNotificationConfig r12 = this.fakeConfig;     // Catch: Throwable -> L27
        if (r12 == null) goto L31;
        if (r9 == null) goto L32;
        if (r10 != null) goto L14;
        return;
    L14:
        if (r12.isFakeNotificationEnable() == true) goto L16;
        return;
    L16:
        if (this.fakeConfig.isOnlyUnlockShow() == false) goto L21;
        if (this.unLock == true) goto L21;
        this.mCache.saveEntity(r9, r10);     // Catch: Throwable -> L27
        return;
    L21:
        if (ScreenUtil.isLandscape(r9) == true) goto L23;
    L25:
        NotificationActivity.startMyself(r9, r10);     // Catch: Throwable -> L27
        return;
    L23:
        if (this.fakeConfig.isLandscapeEnable() == true) goto L25;
        return;
    L32:
        return;
    L31:
        return;
    L27:
        th = move-exception;
        PushLog.inst().e("FakeManager", "showNotification fail", th);
    }
}
