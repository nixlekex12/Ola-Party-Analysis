package com.applovin.impl.sdk;

import android.content.Intent;
import android.content.IntentFilter;
import com.applovin.impl.h8;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class a implements AppLovinBroadcastManager.Receiver {
    private static final long f = 0;
    private final k a;
    private final t b;
    private final HashSet c;
    private final Object d;

    /* JADX INFO: renamed from: com.applovin.impl.sdk.a$a, reason: collision with other inner class name */
    public interface InterfaceC0138a {
        void onAdExpired(h8 r1);
    }

    static {
        f = TimeUnit.SECONDS.toMillis(2);
    }

    public a(k r2) {
        this.c = new HashSet();
        this.d = new Object();
        this.a = r2;
        this.b = r2.L();
    }

    private void a() {
        Object r0 = this.d;
        monitor-enter(r0);
        Iterator r1 = this.c.iterator();     // Catch: Throwable -> L10
    L6:
        if (r1.hasNext() == false) goto L8;
        ((b) r1.next()).a();     // Catch: Throwable -> L10
        goto L6
    L8:
        monitor-exit(r0);     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        throw th;
    }

    private b b(h8 r6) {
        Object r0 = this.d;
        monitor-enter(r0);
        if (r6 != null) goto L8;
        monitor-exit(r0);     // Catch: Throwable -> L17
        return null;
    L8:
        Iterator r2 = this.c.iterator();     // Catch: Throwable -> L17
    L10:
        if (r2.hasNext() == false) goto L15;
        b r3 = (b) r2.next();     // Catch: Throwable -> L17
        if (r6 != r3.b()) goto L10;
        monitor-exit(r0);     // Catch: Throwable -> L17
        return r3;
    L15:
        monitor-exit(r0);     // Catch: Throwable -> L17
        return null;
    L17:
        th = move-exception;
        throw th;
    }

    private void b() {
        HashSet r0 = new HashSet();
        Object r1 = this.d;
        monitor-enter(r1);
        Iterator r2 = this.c.iterator();     // Catch: Throwable -> L25
    L6:
        if (r2.hasNext() == false) goto L19;
        b r3 = (b) r2.next();     // Catch: Throwable -> L25
        h8 r4 = r3.b();     // Catch: Throwable -> L25
        if (r4 == null) goto L9;
        long r5 = r4.getTimeToLiveMillis();     // Catch: Throwable -> L25
        if (r5 <= 0) goto L13;
        if (t.a() == false) goto L18;
        this.b.a("AdExpirationManager", "Rescheduling expiration with remaining " + TimeUnit.MILLISECONDS.toSeconds(r5) + " seconds for ad: " + r4);     // Catch: Throwable -> L25
    L18:
        r3.a(r5);     // Catch: Throwable -> L25
        goto L6
    L13:
        if (t.a() == false) goto L9;
        this.b.a("AdExpirationManager", "Ad expired while app was paused. Preparing to notify listener for ad: " + r4);     // Catch: Throwable -> L25
    L9:
        r0.add(r3);     // Catch: Throwable -> L25
        goto L6
    L19:
        monitor-exit(r1);     // Catch: Throwable -> L25
        Iterator r6 = r0.iterator();
    L22:
        if (r6.hasNext() == false) goto L24;
        b r7 = (b) r6.next();
        a(r7);
        r7.d();
        goto L22
    L24:
        return;
    L25:
        th = move-exception;
        throw th;
    }

    public void a(h8 r7) {
        Object r0 = this.d;
        monitor-enter(r0);
        b r1 = b(r7);     // Catch: Throwable -> L12
        if (r1 != null) goto L7;
    L10:
        monitor-exit(r0);     // Catch: Throwable -> L12
        return;
    L7:
        if (t.a() == false) goto L9;
        this.b.a("AdExpirationManager", "Cancelling expiration timer for ad: " + r7);     // Catch: Throwable -> L12
    L9:
        r1.a();     // Catch: Throwable -> L12
        a(r1);     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        throw th;
    }

    public void a(b r3) {
        Object r0 = this.d;
        monitor-enter(r0);
        this.c.remove(r3);     // Catch: Throwable -> L9
        if (this.c.isEmpty() == false) goto L7;
        AppLovinBroadcastManager.unregisterReceiver(this);     // Catch: Throwable -> L9
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    }

    public boolean a(h8 r9, InterfaceC0138a r10) {
        Object r0 = this.d;
        monitor-enter(r0);
    L28:
        th = move-exception;
        throw th;
    L5:
        if (b(r9) == null) goto L12;
        if (t.a() == false) goto L9;
        this.b.a("AdExpirationManager", "Ad expiration already scheduled for ad: " + r9);     // Catch: Throwable -> L28
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L28
        return true;
    L12:
        if (r9.getTimeToLiveMillis() > f) goto L20;
        if (t.a() == false) goto L16;
        this.b.a("AdExpirationManager", "Ad has already expired: " + r9);     // Catch: Throwable -> L28
    L16:
        r9.setExpired();     // Catch: Throwable -> L28
        monitor-exit(r0);     // Catch: Throwable -> L28
        return false;
    L20:
        if (t.a() == false) goto L23;
        this.b.a("AdExpirationManager", "Scheduling ad expiration " + TimeUnit.MILLISECONDS.toSeconds(r9.getTimeToLiveMillis()) + " seconds from now for " + r9 + "...");     // Catch: Throwable -> L28
    L23:
        if (this.c.isEmpty() == false) goto L25;
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.application_paused"));     // Catch: Throwable -> L28
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.application_resumed"));     // Catch: Throwable -> L28
    L25:
        this.c.add(b.a(r9, r10, this.a));     // Catch: Throwable -> L28
        monitor-exit(r0);     // Catch: Throwable -> L28
        return true;
    }

    @Override // com.applovin.impl.sdk.AppLovinBroadcastManager.Receiver
    public void onReceive(Intent r1, Map r2) {
        String r3 = r1.getAction();
        if ("com.applovin.application_paused".equals(r3) == false) goto L6;
        a();
        return;
    L6:
        if ("com.applovin.application_resumed".equals(r3) == false) goto L10;
        b();
        return;
    }
}
