package com.yy.pushsvc.receiver;

import android.app.KeyguardManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.yy.pushsvc.util.PushLog;
import com.yy.pushsvc.util.PushThreadPool;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public class ScreenChangeReceiver {
    private final List<OnScreenChangeListener> listeners;
    private final BroadcastReceiver screenReceiver;
    private boolean unLock;

    /* JADX INFO: renamed from: com.yy.pushsvc.receiver.ScreenChangeReceiver$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    private static class Holder {
        private static final ScreenChangeReceiver Instance = null;

        static {
            Instance = new ScreenChangeReceiver(null);
        }

        private Holder() {
        }

        static /* synthetic */ ScreenChangeReceiver access$200() {
            return Instance;
        }
    }

    public interface OnScreenChangeListener {
        void onScreenOff(Context r1);

        void onScreenOn(Context r1);

        void onUnlockScreen(Context r1);
    }

    private class ScreenBroadcastReceiver extends BroadcastReceiver {
        final /* synthetic */ ScreenChangeReceiver this$0;

        private ScreenBroadcastReceiver(ScreenChangeReceiver r1) {
            this.this$0 = r1;
        }

        /* synthetic */ ScreenBroadcastReceiver(ScreenChangeReceiver r1, AnonymousClass1 r2) {
            this(r1);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context r3, Intent r4) {
            String r5 = r4.getAction();     // Catch: Throwable -> L12
            if ("android.intent.action.SCREEN_OFF".equals(r5) == false) goto L6;
            ScreenChangeReceiver.access$300(this.this$0, r3);     // Catch: Throwable -> L12
        L15:
            return;
        L6:
            if ("android.intent.action.USER_PRESENT".equals(r5) == false) goto L9;
            ScreenChangeReceiver.access$400(this.this$0, r3);     // Catch: Throwable -> L12
            goto L15
        L9:
            if ("android.intent.action.SCREEN_ON".equals(r5) == false) goto L15;
            ScreenChangeReceiver.access$500(this.this$0, r3);     // Catch: Throwable -> L12
        L12:
            th = move-exception;
            PushLog.inst().log("ScreenChangeReceiver,onReceive(),erro=" + th.toString());
        }
    }

    private ScreenChangeReceiver() {
        this.screenReceiver = new ScreenBroadcastReceiver(this, null);
        this.listeners = new ArrayList();
    }

    /* synthetic */ ScreenChangeReceiver(AnonymousClass1 r1) {
        this();
    }

    public static /* synthetic */ void a(OnScreenChangeListener r0, Context r1) {
        lambda$onScreenOn$4(r0, r1);
    }

    static /* synthetic */ void access$300(ScreenChangeReceiver r0, Context r1) {
        r0.onScreenOff(r1);
    }

    static /* synthetic */ void access$400(ScreenChangeReceiver r0, Context r1) {
        r0.onUnlockScreen(r1);
    }

    static /* synthetic */ void access$500(ScreenChangeReceiver r0, Context r1) {
        r0.onScreenOn(r1);
    }

    public static /* synthetic */ void b(ScreenChangeReceiver r0, OnScreenChangeListener r1) {
        r0.lambda$registerListener$0(r1);
    }

    public static /* synthetic */ void c(OnScreenChangeListener r0, Context r1) {
        lambda$onUnlockScreen$3(r0, r1);
    }

    public static /* synthetic */ void d(OnScreenChangeListener r0, Context r1) {
        lambda$onScreenOff$2(r0, r1);
    }

    public static /* synthetic */ void e(ScreenChangeReceiver r0, OnScreenChangeListener r1) {
        r0.lambda$unRegisterListener$1(r1);
    }

    public static ScreenChangeReceiver getInstance() {
        return Holder.access$200();
    }

    private static /* synthetic */ void lambda$onScreenOff$2(OnScreenChangeListener r0, Context r1) {
        r0.onScreenOff(r1);
    }

    private static /* synthetic */ void lambda$onScreenOn$4(OnScreenChangeListener r0, Context r1) {
        r0.onScreenOn(r1);
    }

    private static /* synthetic */ void lambda$onUnlockScreen$3(OnScreenChangeListener r0, Context r1) {
        r0.onUnlockScreen(r1);
    }

    private /* synthetic */ void lambda$registerListener$0(OnScreenChangeListener r2) {
        if (this.listeners.contains(r2) == true) goto L6;
        this.listeners.add(r2);
        return;
    }

    private /* synthetic */ void lambda$unRegisterListener$1(OnScreenChangeListener r2) {
        this.listeners.remove(r2);
    }

    private void onScreenOff(final Context r5) {
        int r0 = 0;
        this.unLock = false;
        PushLog.inst().log("ScreenChangeReceiver,onScreenOff");
    L4:
        if (r0 >= this.listeners.size()) goto L6;
        final OnScreenChangeListener r1 = this.listeners.get(r0);
        PushThreadPool.getMainExecutor().execute(new e(r1, r5));
        r0 = r0 + 1;
        goto L4
    }

    private void onScreenOn(final Context r5) {
        PushLog.inst().log("ScreenChangeReceiver,onScreenOn ");
        int r0 = 0;
    L4:
        if (r0 >= this.listeners.size()) goto L6;
        final OnScreenChangeListener r1 = this.listeners.get(r0);
        PushThreadPool.getMainExecutor().execute(new b(r1, r5));
        r0 = r0 + 1;
        goto L4
    }

    private void onUnlockScreen(final Context r5) {
        this.unLock = true;
        PushLog.inst().log("ScreenChangeReceiver,onUnlockScreen ");
        int r0 = 0;
    L4:
        if (r0 >= this.listeners.size()) goto L6;
        final OnScreenChangeListener r1 = this.listeners.get(r0);
        PushThreadPool.getMainExecutor().execute(new c(r1, r5));
        r0 = r0 + 1;
        goto L4
    }

    public boolean isUnLock() {
        return this.unLock;
    }

    public void register(Context r4) {
    L8:
        th = move-exception;
        PushLog.inst().e("ScreenChangeReceiver", "register receiver fail", th);
        return;
    L3:
        if (((KeyguardManager) r4.getSystemService("keyguard")).inKeyguardRestrictedInputMode() == true) goto L5;
        boolean r0 = true;
    L6:
        this.unLock = r0;     // Catch: Throwable -> L8
        IntentFilter r1 = new IntentFilter();     // Catch: Throwable -> L8
        r1.addAction("android.intent.action.SCREEN_OFF");     // Catch: Throwable -> L8
        r1.addAction("android.intent.action.USER_PRESENT");     // Catch: Throwable -> L8
        r1.addAction("android.intent.action.SCREEN_ON");     // Catch: Throwable -> L8
        r4.registerReceiver(this.screenReceiver, r1);     // Catch: Throwable -> L8
        return;
    L5:
        r0 = false;
        goto L6
    }

    public void registerListener(final OnScreenChangeListener r3) {
        PushThreadPool.getMainExecutor().execute(new d(this, r3));
    }

    public void unRegisterListener(final OnScreenChangeListener r3) {
        PushThreadPool.getMainExecutor().execute(new a(this, r3));
    }
}
