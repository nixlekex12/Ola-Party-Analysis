package com.applovin.impl.sdk;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class f extends BroadcastReceiver implements AppLovinBroadcastManager.Receiver {
    public static int i = -1;
    private final AudioManager a;
    private final Context b;
    private final k c;
    private final Set d;
    private final Object f;
    private boolean g;
    private int h;

    public interface a {
        void a(int r1);
    }

    static {
    }

    f(k r2) {
        this.d = new HashSet();
        this.f = new Object();
        this.c = r2;
        Context r3 = k.k();
        this.b = r3;
        this.a = (AudioManager) r3.getSystemService("audio");
    }

    private static /* synthetic */ void a(a r0, int r1) {
        r0.a(r1);
    }

    public static boolean a(int r1) {
        if (r1 == 0) goto L8;
        if (r1 == 1) goto L9;
        return false;
    L9:
        return true;
    L8:
        return true;
    }

    private void b() {
        this.c.L();
        if (t.a() == false) goto L5;
        this.c.L().a("AudioSessionManager", "Observing ringer mode...");
    L5:
        this.h = i;
        this.b.registerReceiver(this, new IntentFilter("android.media.RINGER_MODE_CHANGED"));
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.application_paused"));
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.application_resumed"));
    }

    private void b(final int r5) {
        if (this.g == false) goto L5;
        return;
    L5:
        this.c.L();
        if (t.a() == false) goto L8;
        this.c.L().a("AudioSessionManager", "Ringer mode is " + r5);
    L8:
        Object r0 = this.f;
        monitor-enter(r0);
        Iterator r1 = this.d.iterator();     // Catch: Throwable -> L16
    L12:
        if (r1.hasNext() == false) goto L14;
        final a r2 = (a) r1.next();     // Catch: Throwable -> L16
        AppLovinSdkUtils.runOnUiThread(new g0(r2, r5));     // Catch: Throwable -> L16
        goto L12
    L14:
        monitor-exit(r0);     // Catch: Throwable -> L16
        return;
    L16:
        th = move-exception;
        throw th;
    }

    public static /* synthetic */ void b(a r0, int r1) {
        a(r0, r1);
    }

    private void c() {
        this.c.L();
        if (t.a() == false) goto L5;
        this.c.L().a("AudioSessionManager", "Stopping observation of mute switch state...");
    L5:
        this.b.unregisterReceiver(this);
        AppLovinBroadcastManager.unregisterReceiver(this);
    }

    public int a() {
        return this.a.getRingerMode();
    }

    public void a(a r3) {
        Object r0 = this.f;
        monitor-enter(r0);
    L13:
        th = move-exception;
        throw th;
    L5:
        if (this.d.contains(r3) == false) goto L8;
        monitor-exit(r0);     // Catch: Throwable -> L13
        return;
    L8:
        this.d.add(r3);     // Catch: Throwable -> L13
        if (this.d.size() != 1) goto L11;
        b();     // Catch: Throwable -> L13
    L11:
        monitor-exit(r0);     // Catch: Throwable -> L13
    }

    public void b(a r3) {
        Object r0 = this.f;
        monitor-enter(r0);
    L13:
        th = move-exception;
        throw th;
    L5:
        if (this.d.contains(r3) == true) goto L8;
        monitor-exit(r0);     // Catch: Throwable -> L13
        return;
    L8:
        this.d.remove(r3);     // Catch: Throwable -> L13
        if (this.d.isEmpty() == false) goto L11;
        c();     // Catch: Throwable -> L13
    L11:
        monitor-exit(r0);     // Catch: Throwable -> L13
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context r1, Intent r2) {
        if ("android.media.RINGER_MODE_CHANGED".equals(r2.getAction()) == false) goto L6;
        b(this.a.getRingerMode());
        return;
    }

    @Override // com.applovin.impl.sdk.AppLovinBroadcastManager.Receiver
    public void onReceive(Intent r1, Map r2) {
        String r3 = r1.getAction();
        if ("com.applovin.application_paused".equals(r3) == false) goto L6;
        this.g = true;
        this.h = this.a.getRingerMode();
        return;
    L6:
        if ("com.applovin.application_resumed".equals(r3) == false) goto L12;
        this.g = false;
        if (this.h == this.a.getRingerMode()) goto L13;
        this.h = i;
        b(this.a.getRingerMode());
        return;
    L13:
        return;
    }
}
