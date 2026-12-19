package com.applovin.impl;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.XmlResourceParser;
import android.os.Bundle;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes.dex */
public class t0 {
    private static t0 e;
    private static final Object f = null;
    private final Bundle a;
    private final int b;
    private final boolean c;
    private final String d;

    static {
        f = new Object();
    }

    private t0(Context r10) {
        String r1 = null;
        ApplicationInfo r2 = r10.getPackageManager().getApplicationInfo(r10.getPackageName(), TJ.FLAG_FORCESSE3);     // Catch: Throwable -> L8 PackageManager.NameNotFoundException -> L10
        Bundle r3 = r2.metaData;     // Catch: Throwable -> L8 PackageManager.NameNotFoundException -> L10
        r1 = r2.processName;     // Catch: PackageManager.NameNotFoundException -> L6 Throwable -> L43
    L13:
        this.a = r3;
        this.d = r1;
        boolean r4 = false;
        XmlResourceParser r11 = r10.getAssets().openXmlResourceParser("AndroidManifest.xml");     // Catch: Throwable -> L35
        int r5 = r11.getEventType();     // Catch: Throwable -> L35
        int r6 = 0;
        boolean r7 = false;
    L17:
        if (2 == r5) goto L53;
    L30:
        r5 = r11.next();     // Catch: Throwable -> L33
        if (r5 != 1) goto L17;
        this.b = r6;
        this.c = r7;
        return;
    L53:
        if (r11.getName().equals("application") == false) goto L30;
        int r8 = 0;
    L22:
        if (r8 >= r11.getAttributeCount()) goto L30;
        String r9 = r11.getAttributeName(r8);     // Catch: Throwable -> L33
        String r12 = r11.getAttributeValue(r8);     // Catch: Throwable -> L33
        if (r9.equals("networkSecurityConfig") == false) goto L27;
        r6 = Integer.valueOf(r12.substring(1)).intValue();     // Catch: Throwable -> L33
    L29:
        r8 = r8 + 1;     // Catch: Throwable -> L33
        goto L22
    L27:
        if (r9.equals("usesCleartextTraffic") == false) goto L29;
        r7 = Boolean.valueOf(r12).booleanValue();     // Catch: Throwable -> L33
    L33:
        th = th;
        r4 = r7;
    L51:
        com.applovin.impl.sdk.t.c("AndroidManifest", "Failed to parse AndroidManifest.xml.", th);     // Catch: Throwable -> L40
        this.b = r6;
        this.c = r4;
        return;
    L40:
        th = move-exception;
        this.b = r6;
        this.c = r4;
        throw th;
    L35:
        th = th;
        r6 = 0;
    L6:
        e = e;
    L12:
        com.applovin.impl.sdk.t.c("AndroidManifest", "Failed to get meta data.", e);     // Catch: Throwable -> L43
    L43:
        th = th;
    L44:
        this.a = r3;
        this.d = null;
        throw th;
    L10:
        e = e;
        r3 = null;
    L8:
        th = th;
        r3 = null;
        goto L44
    }

    public static t0 a(Context r2) {
        Object r0 = f;
        monitor-enter(r0);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (e != null) goto L7;
        e = new t0(r2);     // Catch: Throwable -> L10
    L7:
        t0 r3 = e;     // Catch: Throwable -> L10
        monitor-exit(r0);     // Catch: Throwable -> L10
        return r3;
    }

    public String a() {
        return this.d;
    }

    public String a(String r2, String r3) {
        Bundle r0 = this.a;
        if (r0 != null) goto L5;
        return r3;
    L5:
        return r0.getString(r2, r3);
    }

    public boolean a(String r2) {
        Bundle r0 = this.a;
        if (r0 != null) goto L7;
        return false;
    L7:
        return r0.containsKey(r2);
    }

    public boolean a(String r2, boolean r3) {
        Bundle r0 = this.a;
        if (r0 != null) goto L5;
        return r3;
    L5:
        return r0.getBoolean(r2, r3);
    }
}
