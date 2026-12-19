package com.yy.pushsvc.locknotification;

import android.content.Context;
import com.yy.pushsvc.receiver.ScreenChangeReceiver;
import com.yy.pushsvc.receiver.YYPushMsgDispatcher;
import com.yy.pushsvc.util.PushLog;
import com.yy.pushsvc.util.PushThreadPool;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes10.dex */
public class LockNotificationManager implements ScreenChangeReceiver.OnScreenChangeListener {
    private static volatile LockNotificationManager instance;
    private volatile boolean mEnable;
    private volatile boolean unLock;

    private LockNotificationManager() {
        YYPushMsgDispatcher.getInstance().addFirst(LockIntercept.getInstance());
    }

    public static LockNotificationManager getInstance() {
        if (instance != null) goto L15;
        monitor-enter(LockNotificationManager.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (instance != null) goto L9;
        instance = new LockNotificationManager();     // Catch: Throwable -> L11
    L9:
        monitor-exit(LockNotificationManager.class);     // Catch: Throwable -> L11
    L15:
        return instance;
    }

    public void init(Context r1, boolean r2) {
        this.mEnable = r2;
        LockIntercept.getInstance().setEnable(this.mEnable);
        this.unLock = ScreenChangeReceiver.getInstance().isUnLock();
        ScreenChangeReceiver.getInstance().registerListener(this);
    }

    @Override // com.yy.pushsvc.receiver.ScreenChangeReceiver.OnScreenChangeListener
    public void onScreenOff(final Context r3) {
        this.unLock = false;
        PushLog.inst().log("LockNotificationManager,onScreenOff");
        if (this.mEnable == false) goto L6;
        PushThreadPool.getPool().execute(new AnonymousClass1(this, r3));
        return;
    }

    @Override // com.yy.pushsvc.receiver.ScreenChangeReceiver.OnScreenChangeListener
    public void onScreenOn(Context r1) {
    }

    @Override // com.yy.pushsvc.receiver.ScreenChangeReceiver.OnScreenChangeListener
    public void onUnlockScreen(Context r1) {
        this.unLock = true;
    }

    public void showNotification(Context r4, ArrayList<LockInfo> r5) {
        PushLog.inst().log("LockNotificationManager,context = " + r4 + ",entity=" + r5 + ",mEnable = " + this.mEnable);
        if (this.mEnable == false) goto L9;
        if (r5 != null) goto L6;
        return;
    L6:
        if (r5.size() <= 0) goto L11;
        LockActivity.startMyself(r4, r5);
        FackDBHelper.getInstance(r4).removeAllLockInfos();
        return;
    L11:
        return;
    }
}
