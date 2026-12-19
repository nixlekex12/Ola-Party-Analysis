package com.applovin.impl.sdk;

import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class AppLovinBroadcastManager {
    private static final Map a = null;
    private static final Map b = null;
    private static final ArrayList c = null;
    private static final Handler d = null;

    public interface Receiver {
        void onReceive(Intent r1, @Nullable Map<String, Object> r2);
    }

    class a extends Handler {
        a(Looper r1) {
            super(r1);
        }

        @Override // android.os.Handler
        public void handleMessage(Message r3) {
            if (r3.what != 1) goto L5;
            AppLovinBroadcastManager.a();
            return;
        L5:
            super.handleMessage(r3);
        }
    }

    private static class b {
        final Intent a;
        final Map b;
        final List c;

        b(Intent r1, Map r2, List r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }
    }

    private static class c {
        final IntentFilter a;
        final Receiver b;
        boolean c;
        boolean d;

        c(IntentFilter r1, Receiver r2) {
            this.a = r1;
            this.b = r2;
        }
    }

    static {
        a = new HashMap();
        b = new HashMap();
        c = new ArrayList();
        d = new a(Looper.getMainLooper());
    }

    public AppLovinBroadcastManager() {
    }

    private static List a(Intent r15) {
        Map r0 = a;
        monitor-enter(r0);
        String r8 = r15.getAction();     // Catch: Throwable -> L29
        Uri r9 = r15.getData();     // Catch: Throwable -> L29
        String r10 = r15.getScheme();     // Catch: Throwable -> L29
        Set<String> r16 = r15.getCategories();     // Catch: Throwable -> L29
        List r1 = (List) b.get(r8);     // Catch: Throwable -> L29
        if (r1 != null) goto L8;
        monitor-exit(r0);     // Catch: Throwable -> L29
        return null;
    L8:
        Iterator r12 = r1.iterator();     // Catch: Throwable -> L29
        ArrayList r13 = null;
    L10:
        if (r12.hasNext() == false) goto L20;
        c r14 = (c) r12.next();     // Catch: Throwable -> L29
        if (r14.c == true) goto L10;
        if (r14.a.match(r8, null, r10, r9, r16, "AppLovinBroadcastManager") < 0) goto L10;
        if (r13 != null) goto L19;
        r13 = new ArrayList();     // Catch: Throwable -> L29
    L19:
        r13.add(r14);     // Catch: Throwable -> L29
        r14.c = true;     // Catch: Throwable -> L29
        goto L10
    L20:
        if (r13 != null) goto L23;
        monitor-exit(r0);     // Catch: Throwable -> L29
        return null;
    L23:
        Iterator r17 = r13.iterator();     // Catch: Throwable -> L29
    L25:
        if (r17.hasNext() == false) goto L27;
        ((c) r17.next()).c = false;     // Catch: Throwable -> L29
        goto L25
    L27:
        monitor-exit(r0);     // Catch: Throwable -> L29
        return r13;
    L29:
        th = move-exception;
        throw th;
    }

    static /* synthetic */ void a() {
        b();
    }

    private static void b() {
    L2:
        Map r0 = a;
        monitor-enter(r0);
        ArrayList r1 = c;     // Catch: Throwable -> L24
        int r2 = r1.size();     // Catch: Throwable -> L24
        if (r2 <= 0) goto L6;
        b[] r3 = new b[r2];     // Catch: Throwable -> L24
        r1.toArray(r3);     // Catch: Throwable -> L24
        r1.clear();     // Catch: Throwable -> L24
        monitor-exit(r0);     // Catch: Throwable -> L24
        int r4 = 0;
    L11:
        if (r4 >= r2) goto L2;
        b r5 = r3[r4];
        if (r5 == null) goto L23;
        Iterator r6 = r5.c.iterator();
    L17:
        if (r6.hasNext() == false) goto L23;
        c r7 = (c) r6.next();
        if (r7 == null) goto L17;
        if (r7.d == true) goto L17;
        r7.b.onReceive(r5.a, r5.b);
    L23:
        r4 = r4 + 1;
        goto L11
    L6:
        monitor-exit(r0);     // Catch: Throwable -> L24
        return;
    L24:
        th = move-exception;
        throw th;
    }

    public static void registerReceiver(Receiver r5, IntentFilter r6) {
        Map r0 = a;
        monitor-enter(r0);
        c r1 = new c(r6, r5);     // Catch: Throwable -> L16
        ArrayList r2 = (ArrayList) r0.get(r5);     // Catch: Throwable -> L16
        if (r2 != null) goto L7;
        r2 = new ArrayList(1);     // Catch: Throwable -> L16
        r0.put(r5, r2);     // Catch: Throwable -> L16
    L7:
        r2.add(r1);     // Catch: Throwable -> L16
        Iterator<String> r7 = r6.actionsIterator();     // Catch: Throwable -> L16
    L9:
        if (r7.hasNext() == false) goto L14;
        String r8 = r7.next();     // Catch: Throwable -> L16
        Map r3 = b;     // Catch: Throwable -> L16
        ArrayList r4 = (ArrayList) r3.get(r8);     // Catch: Throwable -> L16
        if (r4 != null) goto L13;
        r4 = new ArrayList(1);     // Catch: Throwable -> L16
        r3.put(r8, r4);     // Catch: Throwable -> L16
    L13:
        r4.add(r1);     // Catch: Throwable -> L16
        goto L9
    L14:
        monitor-exit(r0);     // Catch: Throwable -> L16
        return;
    L16:
        th = move-exception;
        throw th;
    }

    public static boolean sendBroadcast(Intent r4, @Nullable Map<String, Object> r5) {
        Map r0 = a;
        monitor-enter(r0);
        List r1 = a(r4);     // Catch: Throwable -> L14
        if (r1 == null) goto L7;
        c.add(new b(r4, r5, r1));     // Catch: Throwable -> L14
        Handler r6 = d;     // Catch: Throwable -> L14
        if (r6.hasMessages(1) == true) goto L12;
        r6.sendEmptyMessage(1);     // Catch: Throwable -> L14
    L12:
        monitor-exit(r0);     // Catch: Throwable -> L14
        return true;
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L14
        return false;
    L14:
        th = move-exception;
        throw th;
    }

    public static void sendBroadcastSync(Intent r3, @Nullable Map<String, Object> r4) {
        List r0 = a(r3);
        if (r0 != null) goto L5;
        return;
    L5:
        Iterator r1 = r0.iterator();
    L7:
        if (r1.hasNext() == false) goto L11;
        c r2 = (c) r1.next();
        if (r2.d == true) goto L7;
        r2.b.onReceive(r3, r4);
        goto L7
    }

    public static void sendBroadcastSyncWithPendingBroadcasts(Intent r0, @Nullable Map<String, Object> r1) {
        if (sendBroadcast(r0, r1) == false) goto L6;
        b();
        return;
    }

    public static boolean sendBroadcastWithAdObject(String r2, Object r3) {
        HashMap r0 = new HashMap(1);
        r0.put("ad", r3);
        return sendBroadcast(new Intent(r2), r0);
    }

    public static void unregisterReceiver(Receiver r9) {
        Map r0 = a;
        monitor-enter(r0);
        List r1 = (List) r0.remove(r9);     // Catch: Throwable -> L28
        if (r1 != null) goto L8;
        monitor-exit(r0);     // Catch: Throwable -> L28
        return;
    L8:
        Iterator r2 = r1.iterator();     // Catch: Throwable -> L28
    L10:
        if (r2.hasNext() == false) goto L26;
        c r3 = (c) r2.next();     // Catch: Throwable -> L28
        r3.d = true;     // Catch: Throwable -> L28
        Iterator<String> r4 = r3.a.actionsIterator();     // Catch: Throwable -> L28
    L13:
        if (r4.hasNext() == false) goto L10;
        String r5 = r4.next();     // Catch: Throwable -> L28
        List r6 = (List) b.get(r5);     // Catch: Throwable -> L28
        if (r6 == null) goto L13;
        Iterator r7 = r6.iterator();     // Catch: Throwable -> L28
    L19:
        if (r7.hasNext() == false) goto L24;
        if (((c) r7.next()).b != r9) goto L19;
        r3.d = true;     // Catch: Throwable -> L28
        r7.remove();     // Catch: Throwable -> L28
        goto L19
    L24:
        if (r6.size() > 0) goto L13;
        b.remove(r5);     // Catch: Throwable -> L28
        goto L13
    L26:
        monitor-exit(r0);     // Catch: Throwable -> L28
        return;
    L28:
        th = move-exception;
        throw th;
    }
}
