package com.huawei.agconnect;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class LocalBrdMnger {
    private static final Object M_LOCK = null;
    private static LocalBrdMnger mInstance;
    private final HashMap<String, ArrayList<ReceiverRecord>> mActions;
    private final Context mAppContext;
    private final Handler mHandler;
    private final ArrayList<BroadcastRecord> mPendingBroadcasts;
    private final HashMap<BroadcastReceiver, ArrayList<IntentFilter>> mReceivers;

    private static class BroadcastRecord {
        final Intent intent;
        final ArrayList<ReceiverRecord> receivers;

        BroadcastRecord(Intent r1, ArrayList<ReceiverRecord> r2) {
            this.intent = r1;
            this.receivers = r2;
        }
    }

    private static class ReceiverRecord {
        boolean broadcasting;
        final IntentFilter filter;
        final BroadcastReceiver receiver;

        ReceiverRecord(IntentFilter r1, BroadcastReceiver r2) {
            this.filter = r1;
            this.receiver = r2;
        }

        public String toString() {
            return "Receiver{" + this.receiver + " filter=" + this.filter + "}";
        }
    }

    static {
        M_LOCK = new Object();
    }

    private LocalBrdMnger(Context r2) {
        this.mReceivers = new HashMap();
        this.mActions = new HashMap();
        this.mPendingBroadcasts = new ArrayList();
        this.mAppContext = r2;
        final Looper r3 = r2.getMainLooper();
        this.mHandler = new AnonymousClass1(this, r3);
    }

    static /* synthetic */ void access$000(LocalBrdMnger r0) {
        r0.executePendingBroadcasts();
    }

    private void executePendingBroadcasts() {
    L2:
        HashMap<BroadcastReceiver, ArrayList<IntentFilter>> r0 = this.mReceivers;
        monitor-enter(r0);
        int r1 = this.mPendingBroadcasts.size();     // Catch: Throwable -> L17
        if (r1 <= 0) goto L6;
        BroadcastRecord[] r2 = new BroadcastRecord[r1];     // Catch: Throwable -> L17
        this.mPendingBroadcasts.toArray(r2);     // Catch: Throwable -> L17
        this.mPendingBroadcasts.clear();     // Catch: Throwable -> L17
        monitor-exit(r0);     // Catch: Throwable -> L17
        int r3 = 0;
    L11:
        if (r3 >= r1) goto L2;
        BroadcastRecord r4 = r2[r3];
        int r5 = 0;
    L14:
        if (r5 >= r4.receivers.size()) goto L16;
        r4.receivers.get(r5).receiver.onReceive(this.mAppContext, r4.intent);
        r5 = r5 + 1;
        goto L14
    L16:
        r3 = r3 + 1;
        goto L11
    L6:
        monitor-exit(r0);     // Catch: Throwable -> L17
        return;
    L17:
        th = move-exception;
        throw th;
    }

    public static LocalBrdMnger getInstance(Context r2) {
        Object r0 = M_LOCK;
        monitor-enter(r0);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (mInstance != null) goto L7;
        mInstance = new LocalBrdMnger(r2.getApplicationContext());     // Catch: Throwable -> L10
    L7:
        LocalBrdMnger r3 = mInstance;     // Catch: Throwable -> L10
        monitor-exit(r0);     // Catch: Throwable -> L10
        return r3;
    }

    public void registerReceiver(BroadcastReceiver r7, IntentFilter r8) {
        HashMap<BroadcastReceiver, ArrayList<IntentFilter>> r0 = this.mReceivers;
        monitor-enter(r0);
        ReceiverRecord r1 = new ReceiverRecord(r8, r7);     // Catch: Throwable -> L16
        ArrayList<IntentFilter> r2 = this.mReceivers.get(r7);     // Catch: Throwable -> L16
        if (r2 != null) goto L7;
        r2 = new ArrayList(1);     // Catch: Throwable -> L16
        this.mReceivers.put(r7, r2);     // Catch: Throwable -> L16
    L7:
        r2.add(r8);     // Catch: Throwable -> L16
        int r9 = 0;
    L9:
        if (r9 >= r8.countActions()) goto L14;
        String r3 = r8.getAction(r9);     // Catch: Throwable -> L16
        ArrayList<ReceiverRecord> r4 = this.mActions.get(r3);     // Catch: Throwable -> L16
        if (r4 != null) goto L13;
        r4 = new ArrayList(1);     // Catch: Throwable -> L16
        this.mActions.put(r3, r4);     // Catch: Throwable -> L16
    L13:
        r4.add(r1);     // Catch: Throwable -> L16
        r9 = r9 + 1;     // Catch: Throwable -> L16
        goto L9
    L14:
        monitor-exit(r0);     // Catch: Throwable -> L16
        return;
    L16:
        th = move-exception;
        throw th;
    }

    public boolean sendBroadcast(Intent r22) {
        HashMap<BroadcastReceiver, ArrayList<IntentFilter>> r2 = this.mReceivers;
        monitor-enter(r2);
        String r10 = r22.getAction();     // Catch: Throwable -> L34
        String r11 = r22.resolveTypeIfNeeded(this.mAppContext.getContentResolver());     // Catch: Throwable -> L34
        Uri r12 = r22.getData();     // Catch: Throwable -> L34
        String r13 = r22.getScheme();     // Catch: Throwable -> L34
        Set<String> r14 = r22.getCategories();     // Catch: Throwable -> L34
        ArrayList<ReceiverRecord> r15 = this.mActions.get(r22.getAction());     // Catch: Throwable -> L34
        if (r15 == null) goto L31;
        ArrayList r8 = null;
        int r7 = 0;
    L8:
        if (r7 >= r15.size()) goto L20;
        ReceiverRecord r5 = r15.get(r7);     // Catch: Throwable -> L34
        if (r5.broadcasting == false) goto L12;
        int r19 = r7;
        String r17 = r10;
        String r18 = r11;
        Uri r20 = r12;
        ArrayList r16 = r8;
    L18:
        r8 = r16;
    L19:
        r7 = r19 + 1;     // Catch: Throwable -> L34
        r10 = r17;
        r11 = r18;
        r12 = r20;
        goto L8
    L12:
        r17 = r10;
        r18 = r11;
        r19 = r7;
        r16 = r8;
        r20 = r12;
        if (r5.filter.match(r10, r11, r13, r12, r14, "LocalBroadcastManager") < 0) goto L18;
        if (r16 != null) goto L16;
        r8 = new ArrayList();     // Catch: Throwable -> L34
    L17:
        r8.add(r5);     // Catch: Throwable -> L34
        r5.broadcasting = true;     // Catch: Throwable -> L34
        goto L19
    L16:
        r8 = r16;
        goto L17
    L20:
        ArrayList r110 = r8;
        boolean r111 = false;
        if (r110 == null) goto L32;
        int r9 = 0;
    L24:
        if (r9 >= r110.size()) goto L26;
        ((ReceiverRecord) r110.get(r9)).broadcasting = false;     // Catch: Throwable -> L34
        r9 = r9 + 1;     // Catch: Throwable -> L34
        goto L24
    L26:
        this.mPendingBroadcasts.add(new BroadcastRecord(r22, r110));     // Catch: Throwable -> L34
        if (this.mHandler.hasMessages(1) == true) goto L29;
        this.mHandler.sendEmptyMessage(1);     // Catch: Throwable -> L34
    L29:
        monitor-exit(r2);     // Catch: Throwable -> L34
        return true;
    L32:
        monitor-exit(r2);     // Catch: Throwable -> L34
        return r111;
    L31:
        r111 = false;
    L34:
        th = move-exception;
        throw th;
    }

    public void unregisterReceiver(BroadcastReceiver r11) {
        HashMap<BroadcastReceiver, ArrayList<IntentFilter>> r0 = this.mReceivers;
        monitor-enter(r0);
        ArrayList<IntentFilter> r1 = this.mReceivers.remove(r11);     // Catch: Throwable -> L30
        if (r1 != null) goto L8;
        monitor-exit(r0);     // Catch: Throwable -> L30
        return;
    L8:
        int r3 = 0;
    L10:
        if (r3 >= r1.size()) goto L28;
        IntentFilter r4 = r1.get(r3);     // Catch: Throwable -> L30
        int r5 = 0;
    L13:
        if (r5 >= r4.countActions()) goto L27;
        String r6 = r4.getAction(r5);     // Catch: Throwable -> L30
        ArrayList<ReceiverRecord> r7 = this.mActions.get(r6);     // Catch: Throwable -> L30
        if (r7 == null) goto L26;
        int r8 = 0;
    L18:
        if (r8 >= r7.size()) goto L24;
        if (r7.get(r8).receiver != r11) goto L22;
        r7.remove(r8);     // Catch: Throwable -> L30
        r8 = r8 - 1;     // Catch: Throwable -> L30
    L22:
        r8 = r8 + 1;     // Catch: Throwable -> L30
        goto L18
    L24:
        if (r7.size() > 0) goto L26;
        this.mActions.remove(r6);     // Catch: Throwable -> L30
    L26:
        r5 = r5 + 1;     // Catch: Throwable -> L30
        goto L13
    L27:
        r3 = r3 + 1;     // Catch: Throwable -> L30
        goto L10
    L28:
        monitor-exit(r0);     // Catch: Throwable -> L30
        return;
    L30:
        th = move-exception;
        throw th;
    }
}
