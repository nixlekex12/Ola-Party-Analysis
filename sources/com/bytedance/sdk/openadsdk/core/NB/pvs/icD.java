package com.bytedance.sdk.openadsdk.core.NB.pvs;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import android.os.Process;
import android.util.ArrayMap;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class icD {
    private static volatile icD pvs;
    private long Jd;
    private String Mxy;
    private long NB;
    private boolean Wyp;
    private final ArrayList<String> icD;
    private boolean qh;
    private long sUS;
    private String so;
    private final AtomicBoolean vG;
    private String yiw;

    static {
    }

    public icD() {
        this.icD = new ArrayList();
        this.vG = new AtomicBoolean(false);
        this.Jd = System.currentTimeMillis();
        this.NB = 0;
        this.sUS = 0;
        this.yiw = "";
        this.so = "";
        this.Mxy = "";
        this.Wyp = false;
        this.qh = false;
    }

    private static int pvs(Context r2, String r3) {
        return r2.checkPermission(r3, Process.myPid(), Process.myUid());
    L5:
        if (Build.VERSION.SDK_INT < 23) goto L8;
        return -1;
    L8:
        return 0;
    }

    public static icD pvs(Application r3) {
        if (pvs != null) goto L19;
        monitor-enter(icD.class);
    L15:
        th = move-exception;
        throw th;
    L7:
        if (pvs != null) goto L13;
        icD r1 = new icD();     // Catch: Throwable -> L15
        pvs = r1;     // Catch: Throwable -> L15
        r1.Wyp = pvs(r3);     // Catch: Throwable -> L15
        icD r2 = pvs;     // Catch: Throwable -> L15
        if (pvs(r3.getApplicationContext(), "android.permission.SYSTEM_ALERT_WINDOW") != 0) goto L11;
        boolean r4 = true;
    L12:
        r2.qh = r4;     // Catch: Throwable -> L15
        pvs.pvs();     // Catch: Throwable -> L15
        goto L13
    L11:
        r4 = false;
    L13:
        monitor-exit(icD.class);     // Catch: Throwable -> L15
    L19:
        return pvs;
    }

    private void pvs() {
        Class<?> r0 = Class.forName("android.app.ActivityThread");     // Catch: Exception -> L20
        boolean r2 = false;
        Method r1 = r0.getDeclaredMethod("currentActivityThread", new Class[0]);     // Catch: Exception -> L20
        r1.setAccessible(true);     // Catch: Exception -> L20
        Object r3 = r1.invoke(null, new Object[0]);     // Catch: Exception -> L20
        Field r4 = r0.getDeclaredField("mActivities");     // Catch: Exception -> L20
        r4.setAccessible(true);     // Catch: Exception -> L20
        ArrayMap r5 = (ArrayMap) r4.get(r3);     // Catch: Exception -> L20
        if (r5 != null) goto L5;
        return;
    L5:
        int r6 = r5.size();     // Catch: Exception -> L20
        if (r6 <= 0) goto L27;
        Class<?> r7 = Class.forName("android.app.ActivityThread$ActivityClientRecord");     // Catch: Exception -> L20
        Field r8 = r7.getDeclaredField("stopped");     // Catch: Exception -> L20
        r8.setAccessible(true);     // Catch: Exception -> L20
        Field r9 = r7.getDeclaredField("activity");     // Catch: Exception -> L20
        r9.setAccessible(true);     // Catch: Exception -> L20
        int r10 = 0;
    L8:
        if (r10 >= r6) goto L15;
        Object r11 = r5.valueAt(r10);     // Catch: Exception -> L20
        if (((Boolean) r8.get(r11)).booleanValue() == true) goto L14;
        String r12 = ((Activity) r9.get(r11)).getLocalClassName();     // Catch: Exception -> L20
        if (this.icD.contains(r12) == true) goto L14;
        this.icD.add(r12);     // Catch: Exception -> L20
    L14:
        r10 = r10 + 1;     // Catch: Exception -> L20
        goto L8
    L15:
        AtomicBoolean r13 = this.vG;     // Catch: Exception -> L20
        if (this.icD.size() > 0) goto L18;
        r2 = true;
    L18:
        r13.set(r2);     // Catch: Exception -> L20
        return;
    L27:
        return;
    }

    private static boolean pvs(Context r2) {
        if (r2 != null) goto L5;
        return false;
    L5:
        ApplicationInfo r3 = r2.getApplicationInfo();
        if (r3 != null) goto L8;
    L10:
        return false;
    L8:
        if ((r3.flags & 1) <= 0) goto L10;
        return true;
    }

    public void icD(Activity r3) {
        String r4 = r3.getLocalClassName();
        if (this.icD.contains(r4) == false) goto L6;
        this.icD.remove(r4);
    L6:
        if (this.icD.size() != 0) goto L9;
        this.Jd = System.currentTimeMillis();
        this.vG.set(true);
        this.so = r4;
        return;
    }

    public String pvs(String r10, long r11, int r13) {
        long r1 = System.currentTimeMillis();
        long r3 = r1 - this.NB;
        long r2 = r1 - r11;
        if (r2 >= 500) goto L5;
        int r12 = 1;
    L7:
        if (this.vG.get() == false) goto L12;
        if (this.qh == false) goto L12;
        r12 = r12 | 2;
    L12:
        if (this.vG.get() == false) goto L14;
    L26:
        String r14 = new JSONObject().put("rst", r12).put("adtag", r10).put("bakdur", this.sUS).put("rit", r13).put("poptime", r3).put("unlocktime", r2).put("bakground", this.vG).put("alert", this.qh).put("sys", this.Wyp).put("actsize", this.icD.size()).put("mutiproc", com.bytedance.sdk.openadsdk.multipro.icD.vG()).toString();     // Catch: JSONException -> L23
    L24:
        this.yiw = "";
        this.sUS = 0;
        this.NB = 0;
        this.Jd = System.currentTimeMillis();
        return r14;
    L23:
        r14 = "";
        goto L24
    L14:
        if (this.sUS < 5000) goto L26;
        if (r3 >= 1000) goto L26;
        if (this.so.equals(this.Mxy) == false) goto L20;
        r12 = r12 | 4;
        goto L26
    L20:
        r12 = r12 | 8;
        goto L26
    L5:
        r12 = 0;
        goto L7
    }

    public void pvs(Activity r5) {
        String r6 = r5.getLocalClassName();
        if (this.icD.size() != 0) goto L6;
        this.yiw = r6;
        this.NB = System.currentTimeMillis();
        this.sUS = System.currentTimeMillis() - this.Jd;
        this.vG.set(false);
    L6:
        if (this.icD.contains(r6) == true) goto L9;
        this.icD.add(r6);
    L9:
        if (r6.contains("com.bytedance.sdk.openadsdk.activity.TTFullScreenExpressVideoActivity") == false) goto L11;
        return;
    L11:
        if (r6.contains("com.bytedance.sdk.openadsdk.activity.TTRewardExpressVideoActivity") == true) goto L15;
        this.Mxy = r6;
        return;
    }
}
