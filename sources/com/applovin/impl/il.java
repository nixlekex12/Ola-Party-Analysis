package com.applovin.impl;

import android.content.IntentFilter;
import com.applovin.communicator.AppLovinCommunicatorSubscriber;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import com.applovin.impl.sdk.utils.StringUtils;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class il {
    private final Set a;
    private final Object b;

    public il() {
        this.a = new HashSet(32);
        this.b = new Object();
    }

    private jl a(String r4, AppLovinCommunicatorSubscriber r5) {
        Iterator r0 = this.a.iterator();
    L4:
        if (r0.hasNext() == false) goto L10;
        jl r1 = (jl) r0.next();
        if (r4.equals(r1.b()) == false) goto L4;
        if (r5.equals(r1.a()) == false) goto L4;
        return r1;
    L10:
        return null;
    }

    public boolean a(AppLovinCommunicatorSubscriber r7, String r8) {
        if (r7 != null) goto L4;
    L22:
        com.applovin.impl.sdk.t.h("AppLovinCommunicator", "Unable to subscribe - invalid subscriber (" + r7 + ") or topic (" + r8 + ")");
        return false;
    L4:
        if (StringUtils.isValidString(r8) == false) goto L22;
        Object r0 = this.b;
        monitor-enter(r0);
        jl r1 = a(r8, r7);     // Catch: Throwable -> L19
        if (r1 == null) goto L15;
        com.applovin.impl.sdk.t.h("AppLovinCommunicator", "Attempting to re-subscribe subscriber (" + r7 + ") to topic (" + r8 + ")");     // Catch: Throwable -> L19
        if (r1.c() == true) goto L13;
        r1.a(true);     // Catch: Throwable -> L19
        AppLovinBroadcastManager.registerReceiver(r1, new IntentFilter(r8));     // Catch: Throwable -> L19
    L13:
        monitor-exit(r0);     // Catch: Throwable -> L19
        return true;
    L15:
        jl r2 = new jl(r8, r7);     // Catch: Throwable -> L19
        this.a.add(r2);     // Catch: Throwable -> L19
        monitor-exit(r0);     // Catch: Throwable -> L19
        AppLovinBroadcastManager.registerReceiver(r2, new IntentFilter(r8));
        return true;
    L19:
        th = move-exception;
        throw th;
    }

    public boolean a(String r4) {
        Object r0 = this.b;
        monitor-enter(r0);
        Iterator r1 = this.a.iterator();     // Catch: Throwable -> L15
    L6:
        if (r1.hasNext() == false) goto L12;
        if (r4.equals(((jl) r1.next()).b()) == false) goto L6;
        monitor-exit(r0);     // Catch: Throwable -> L15
        return true;
    L12:
        monitor-exit(r0);     // Catch: Throwable -> L15
        return false;
    L15:
        th = move-exception;
        throw th;
    }

    public void b(AppLovinCommunicatorSubscriber r2, String r3) {
        if (StringUtils.isValidString(r3) == true) goto L5;
        return;
    L5:
        Object r0 = this.b;
        monitor-enter(r0);
        jl r4 = a(r3, r2);     // Catch: Throwable -> L12
        monitor-exit(r0);     // Catch: Throwable -> L12
        if (r4 == null) goto L17;
        r4.a(false);
        AppLovinBroadcastManager.unregisterReceiver(r4);
        return;
    L17:
        return;
    L12:
        th = move-exception;
        throw th;
    }
}
