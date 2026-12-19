package com.pgl.ssdk;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.huawei.hms.android.HwBuildEx;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes4.dex */
public class C {
    private static C c;
    private Context a;
    private List<Integer> b;

    private C(Context r2) {
        this.a = null;
        this.b = new ArrayList();
        this.a = r2;
    }

    public static C a(Context r2) {
        if (c != null) goto L15;
        monitor-enter(C.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (c != null) goto L9;
        c = new C(r2);     // Catch: Throwable -> L11
    L9:
        monitor-exit(C.class);     // Catch: Throwable -> L11
    L15:
        return c;
    }

    public void a() {
        int r0 = 0;
        monitor-enter(this);     // Catch: Throwable -> L20 Exception -> L22
        Intent r1 = this.a.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));     // Catch: Throwable -> L16
        if (r1 != null) goto L7;
        int r2 = 0;
    L39:
        Intent r3 = this.a.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));     // Catch: Throwable -> L14
        if (r3 == null) goto L12;
        r0 = Math.round(((r3.getIntExtra("level", 0) / r3.getIntExtra("scale", 0)) * 100.0f) * 10.0f) / 10;     // Catch: Throwable -> L14
    L12:
        monitor-exit(this);
        int r4 = (r2 * HwBuildEx.VersionCodes.CUR_DEVELOPMENT) + r0;
    L25:
        if (r4 != (-1)) goto L27;
        return;
    L27:
        this.b.add(Integer.valueOf(r4));
        int r5 = this.b.size();     // Catch: Throwable -> L32
        if (r5 <= 20) goto L44;
        ArrayList r6 = new ArrayList(this.b.subList(r5 - 10, r5));     // Catch: Throwable -> L32
        this.b.clear();     // Catch: Throwable -> L32
        this.b = r6;     // Catch: Throwable -> L32
        return;
    L44:
        return;
    L45:
        return;
    L14:
        th = th;
    L18:
        monitor-exit(this);
        throw th;     // Catch: Throwable -> L20 Exception -> L33
    L23:
        r4 = (r2 * HwBuildEx.VersionCodes.CUR_DEVELOPMENT) + 0;
        goto L25
    L7:
        r2 = r1.getIntExtra("plugged", 0);     // Catch: Throwable -> L16
    L16:
        th = th;
        r2 = 0;
    L20:
        th = move-exception;
        throw th;
    L22:
        r2 = 0;
        goto L23
    }

    public synchronized String b() {
        monitor-enter(this);
    L11:
        th = move-exception;
        throw th;
    L4:
        if (this.b.size() <= 0) goto L6;
        List<Integer> r0 = this.b;     // Catch: Throwable -> L11
        String r1 = String.valueOf(r0.get(r0.size() - 1).intValue() % HwBuildEx.VersionCodes.CUR_DEVELOPMENT);     // Catch: Throwable -> L11
        monitor-exit(this);
        return r1;
    L6:
        monitor-exit(this);
        return "-1";
    }

    public synchronized String c() {
        monitor-enter(this);
        String r0 = new JSONArray(this.b).toString();     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }
}
