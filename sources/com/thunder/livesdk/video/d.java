package com.thunder.livesdk.video;

import android.content.BroadcastReceiver;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.huawei.hms.framework.common.ContainerUtils;
import com.thunder.livesdk.video.serviceConfig.VideoConfigManager;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class d {
    private static ContentResolver f;
    private static int g;
    private static LinkedHashMap<String, Object> h;
    private static LinkedHashMap<String, Object> i;
    private Context a;
    private b b;
    private IntentFilter c;
    private boolean d;
    private Object e;

    static /* synthetic */ class a {
    }

    private class b extends BroadcastReceiver {
        final /* synthetic */ d a;

        private b(d r1) {
            this.a = r1;
        }

        /* synthetic */ b(d r1, a r2) {
            this(r1);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context r1, Intent r2) {
            d.a(r2.getExtras().getInt("level"));
        }
    }

    static {
        h = new LinkedHashMap();
        i = new LinkedHashMap();
    }

    public d(Context r2) {
        this.e = new Object();
        this.a = r2;
        f = r2.getContentResolver();
    }

    static /* synthetic */ int a(int r0) {
        g = r0;
        return r0;
    }

    public static String b() {
        int r0 = VideoConfigManager.getAppCpuSupportMode();
        if (r0 <= 0) goto L13;
        int r1 = com.thunder.livesdk.video.a.h();
        int r2 = -1;
        if (r1 != (-1)) goto L7;
        r1 = com.thunder.livesdk.video.a.c(r0);
    L7:
        LinkedHashMap<String, Object> r3 = i;
        if (r1 == 0) goto L11;
        r2 = r1;
    L11:
        r3.put("s7", Integer.valueOf(r2));
    L13:
        return d(i);
    }

    public static String c() {
        int r0 = VideoConfigManager.getAppCpuSupportMode();
        if (r0 <= 0) goto L13;
        int r1 = com.thunder.livesdk.video.a.h();
        int r3 = -1;
        if (com.thunder.livesdk.video.a.h() != (-1)) goto L7;
        r1 = com.thunder.livesdk.video.a.c(r0);
    L7:
        LinkedHashMap<String, Object> r2 = h;
        if (r1 == 0) goto L11;
        r3 = r1;
    L11:
        r2.put("s7", Integer.valueOf(r3));
    L13:
        return d(h);
    }

    private static String d(Map<String, Object> r4) {
        String r0 = "";
        if (r4 == null) goto L8;
        ArrayList r1 = new ArrayList(r4.size());
        r1.addAll(r4.keySet());
        Collections.sort(r1);
        Iterator r2 = r1.iterator();
    L6:
        if (r2.hasNext() == false) goto L8;
        String r3 = (String) r2.next();
        r0 = r0 + ContainerUtils.FIELD_DELIMITER + r3 + ContainerUtils.KEY_VALUE_DELIMITER + r4.get(r3);
    L8:
        return r0;
    }

    public void e() {
        IntentFilter r0 = new IntentFilter("android.intent.action.BATTERY_CHANGED");
        this.b = new b(this, null);
        if (this.a == null) goto L12;
        Object r1 = this.e;
        monitor-enter(r1);
        this.a.registerReceiver(this.b, r0);     // Catch: Throwable -> L9
        this.d = true;     // Catch: Throwable -> L9
        monitor-exit(r1);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    }

    public void f() {
        if (this.a == null) goto L14;
        Object r0 = this.e;
        monitor-enter(r0);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (this.d == false) goto L9;
        this.a.unregisterReceiver(this.b);     // Catch: Throwable -> L11
        this.d = false;     // Catch: Throwable -> L11
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L11
    L14:
        this.b = null;
        f = null;
        this.c = null;
    }
}
