package com.applovin.impl;

import android.content.Intent;
import android.content.IntentFilter;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class w1 implements AppLovinBroadcastManager.Receiver {
    private static final Set c = null;
    private final ho a;
    private final com.applovin.impl.sdk.k b;

    static {
        c = new HashSet();
    }

    private w1(long r2, com.applovin.impl.sdk.k r4, final Runnable r5) {
        this.a = ho.a(r2, r4, new t80(this, r5));
        this.b = r4;
        c.add(this);
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.application_paused"));
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.application_resumed"));
    }

    public static w1 a(long r1, com.applovin.impl.sdk.k r3, Runnable r4) {
        return new w1(r1, r3, r4);
    }

    public static /* synthetic */ void a(w1 r0, Runnable r1) {
        r0.a(r1);
    }

    private /* synthetic */ void a(Runnable r1) {
        a();
        if (r1 == null) goto L6;
        r1.run();
        return;
    }

    public void a() {
        this.a.a();
        AppLovinBroadcastManager.unregisterReceiver(this);
        c.remove(this);
    }

    public long b() {
        return this.a.c();
    }

    @Override // com.applovin.impl.sdk.AppLovinBroadcastManager.Receiver
    public void onReceive(Intent r1, Map r2) {
        String r3 = r1.getAction();
        if ("com.applovin.application_paused".equals(r3) == false) goto L6;
        this.a.d();
        return;
    L6:
        if ("com.applovin.application_resumed".equals(r3) == false) goto L10;
        this.a.e();
        return;
    }
}
