package com.applovin.impl;

import android.content.Intent;
import com.applovin.communicator.AppLovinCommunicatorMessage;
import com.applovin.communicator.AppLovinCommunicatorSubscriber;
import com.applovin.impl.communicator.CommunicatorMessageImpl;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import java.lang.ref.WeakReference;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class jl implements AppLovinBroadcastManager.Receiver {
    private boolean a;
    private final String b;
    private final WeakReference c;
    private final Set d;
    private final Object f;

    jl(String r2, AppLovinCommunicatorSubscriber r3) {
        this.a = true;
        this.d = new LinkedHashSet();
        this.f = new Object();
        this.b = r2;
        this.c = new WeakReference(r3);
    }

    public AppLovinCommunicatorSubscriber a() {
        return (AppLovinCommunicatorSubscriber) this.c.get();
    }

    public void a(boolean r1) {
        this.a = r1;
    }

    public String b() {
        return this.b;
    }

    public boolean c() {
        return this.a;
    }

    public boolean equals(Object r6) {
        if (this != r6) goto L6;
        return true;
    L6:
        if ((r6 instanceof jl) == true) goto L8;
        return false;
    L8:
        AppLovinCommunicatorSubscriber r1 = (AppLovinCommunicatorSubscriber) this.c.get();
        jl r7 = (jl) r6;
        AppLovinCommunicatorSubscriber r3 = (AppLovinCommunicatorSubscriber) r7.c.get();
        if (b().equals(r7.b()) == false) goto L16;
        if (r1 != null) goto L12;
        if (r1 != r3) goto L16;
        return true;
    L12:
        if (r1.equals(r3) == false) goto L16;
        return true;
    L16:
        return false;
    }

    public int hashCode() {
        int r0 = this.b.hashCode();
        AppLovinCommunicatorSubscriber r1 = (AppLovinCommunicatorSubscriber) this.c.get();
        int r2 = r0 * 31;
        if (r1 == null) goto L5;
        int r3 = r1.hashCode();
    L7:
        return r2 + r3;
    L5:
        r3 = 0;
        goto L7
    }

    @Override // com.applovin.impl.sdk.AppLovinBroadcastManager.Receiver
    public void onReceive(Intent r4, Map r5) {
        if (a() != null) goto L6;
        com.applovin.impl.sdk.t.h("AppLovinCommunicator", "Message received for GC'd subscriber");
        return;
    L6:
        CommunicatorMessageImpl r6 = (CommunicatorMessageImpl) r4;
        boolean r7 = false;
        Object r0 = this.f;
        monitor-enter(r0);
    L15:
        th = move-exception;
        throw th;
    L9:
        if (this.d.contains(r6.getUniqueId()) == true) goto L11;
        this.d.add(r6.getUniqueId());     // Catch: Throwable -> L15
        r7 = true;
    L11:
        monitor-exit(r0);     // Catch: Throwable -> L15
        if (r7 == false) goto L20;
        a().onMessageReceived((AppLovinCommunicatorMessage) r6);
        return;
    }
}
