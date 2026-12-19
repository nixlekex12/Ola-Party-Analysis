package com.yy.hiidostatis.defs.controller;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorListener;
import android.hardware.SensorManager;
import android.os.Build;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yy.hiidostatis.api.StatisContent;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class m implements SensorEventListener, SensorListener {
    private static volatile StatisContent x;
    private float a;
    private float b;
    private float c;
    private int d;
    private int f;
    private int g;
    private LinkedList<c> h;
    private LinkedList<c> i;
    private LinkedList<c> j;
    private Sensor k;
    private Sensor l;
    private Sensor m;
    private boolean n;
    private b o;
    private SensorManager p;
    private final boolean q;
    private volatile int r;
    private volatile int s;
    private int t;
    private int u;
    private int v;
    private Context w;

    class a implements Runnable {
        final /* synthetic */ Context a;
        final /* synthetic */ boolean b;
        final /* synthetic */ m c;

        a(m r1, Context r2, boolean r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            m.a(this.c, this.a, this.b);
        }
    }

    private static class b {
        public int a;
        int b;
        private float c;
        private int d;

        public b() {
        }

        public static b a(Context r6) {
            Intent r7 = r6.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));     // Catch: Throwable -> L5
            int r1 = r7.getIntExtra("status", -1);     // Catch: Throwable -> L5
            int r3 = r7.getIntExtra("level", -1);     // Catch: Throwable -> L5
            float r5 = (r3 * 100) / r7.getIntExtra("scale", -1);     // Catch: Throwable -> L5
            int r8 = r7.getIntExtra("plugged", -1);     // Catch: Throwable -> L5
            b r2 = new b();     // Catch: Throwable -> L5
            r2.b = r3;     // Catch: Throwable -> L5
            r2.a = r1;     // Catch: Throwable -> L5
            r2.c = r5;     // Catch: Throwable -> L5
            r2.d = r8;     // Catch: Throwable -> L5
            return r2;
        L5:
            th = move-exception;
            com.yy.hiidostatis.inner.util.log.c.c("", th.getMessage(), new Object[0]);
            return null;
        }

        public String toString() {
            return String.format("%d,%d,%f,%d", new Object[]{Integer.valueOf(this.a), Integer.valueOf(this.b), Float.valueOf(this.c), Integer.valueOf(this.d)});
        }
    }

    private static class c {
        public float[] a;
        public long b;

        public c(float[] r1, long r2) {
            this.a = r1;
            this.b = r2;
        }
    }

    static {
    }

    public m(Context r2, float r3, float r4, float r5, boolean r6) {
        this.h = new LinkedList();
        this.i = new LinkedList();
        this.j = new LinkedList();
        this.a = r3;
        this.b = r4;
        this.c = r5;
        this.q = r6;
        this.w = r2;
        if (r6 == true) goto L10;
        return;
    L10:
        SensorManager r7 = (SensorManager) r2.getSystemService("sensor");     // Catch: Throwable -> L7
        this.p = r7;     // Catch: Throwable -> L7
        this.k = r7.getDefaultSensor(4);     // Catch: Throwable -> L7
        this.l = this.p.getDefaultSensor(1);     // Catch: Throwable -> L7
        this.m = this.p.getDefaultSensor(5);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        com.yy.hiidostatis.inner.util.log.c.c(this, th.getMessage(), new Object[0]);
    }

    static /* synthetic */ void a(m r0, Context r1, boolean r2) {
        r0.m(r1, r2);
    }

    private void b(float[] r6, LinkedList<c> r7) {
        if (r7.size() >= 10) goto L5;
        r7.add(new c(e(r6), System.currentTimeMillis()));
        return;
    L5:
        c r2 = r7.remove(5);
        r2.a = e(r6);
        r2.b = System.currentTimeMillis();
        r7.add(r2);
    L7:
        if (r7.size() <= 10) goto L11;
        r7.remove(5);
        goto L7
    }

    private boolean c() {
        if (((System.currentTimeMillis() / 1000) - ((long) this.s)) >= Math.min(this.r * 5, 300)) goto L6;
        return false;
    L6:
        if (this.d == 0) goto L8;
        return true;
    L8:
        if (this.f == 0) goto L10;
        return true;
    L10:
        if (this.g != 0) goto L15;
        return false;
    L15:
        return true;
    }

    private boolean d(float[] r7, float[] r8, float r9) {
        if (r7.length == r8.length) goto L5;
        return true;
    L5:
        int r1 = 0;
    L7:
        if (r1 >= r7.length) goto L22;
        if (r9 > 0.0f) goto L11;
        float r4 = r7[r1];
        if (r4 == 0.0f) goto L19;
        if (((Math.abs(r8[r1] - r4) * 100.0f) / Math.abs(r7[r1])) <= (-r9)) goto L21;
        return true;
    L21:
        r1 = r1 + 1;
        goto L7
    L19:
        if (r8[r1] == 0.0f) goto L21;
        return true;
    L11:
        if (Math.abs(r7[r1] - r8[r1]) <= r9) goto L21;
        return true;
    L22:
        return false;
    }

    private static float[] e(float[] r3) {
        float[] r0 = new float[r3.length];
        System.arraycopy(r3, 0, r0, 0, r3.length);
        return r0;
    }

    public static synchronized void f(Context r2) {
        monitor-enter(m.class);
        StatisContent r3 = g(r2);     // Catch: Throwable -> L11
        if (r3 != null) goto L7;
    L9:
        monitor-exit(m.class);
        return;
    L7:
        if (r3.d() == true) goto L9;
        x = r3;     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    }

    public static synchronized StatisContent g(Context r8) {
        monitor-enter(m.class);
    L33:
        th = move-exception;
        throw th;
    L5:
        if (x == null) goto L9;
        StatisContent r9 = x;     // Catch: Throwable -> L33
        x = null;     // Catch: Throwable -> L33
        monitor-exit(m.class);
        return r9;
    L9:
        StatisContent r1 = new StatisContent();     // Catch: Throwable -> L33
        String r3 = com.yy.hiidostatis.inner.util.c.b().d(r8, "SENSOR_gyro", null);     // Catch: Throwable -> L29
        String r4 = com.yy.hiidostatis.inner.util.c.b().d(r8, "SENSOR_accel", null);     // Catch: Throwable -> L29
        String r5 = com.yy.hiidostatis.inner.util.c.b().d(r8, "SENSOR_light", null);     // Catch: Throwable -> L29
        String r2 = com.yy.hiidostatis.inner.util.c.b().d(r8, "SENSOR_batlv", null);     // Catch: Throwable -> L29
        if (r3 != null) goto L13;
    L15:
        if (r4 != null) goto L17;
    L19:
        if (r5 != null) goto L21;
    L23:
        if (r2 != null) goto L25;
    L27:
        com.yy.hiidostatis.inner.util.c.b().a(r8, "SENSOR_gyro");     // Catch: Throwable -> L29
        com.yy.hiidostatis.inner.util.c.b().a(r8, "SENSOR_accel");     // Catch: Throwable -> L29
        com.yy.hiidostatis.inner.util.c.b().a(r8, "SENSOR_light");     // Catch: Throwable -> L29
        com.yy.hiidostatis.inner.util.c.b().a(r8, "SENSOR_batlv");     // Catch: Throwable -> L29
    L31:
        monitor-exit(m.class);
        return r1;
    L25:
        if (r2.isEmpty() == true) goto L27;
        r1.h("batlv", r2);     // Catch: Throwable -> L29
        goto L27
    L21:
        if (r5.isEmpty() == true) goto L23;
        r1.h("light", r5);     // Catch: Throwable -> L29
        goto L23
    L17:
        if (r4.isEmpty() == true) goto L19;
        r1.h("accel", r4);     // Catch: Throwable -> L29
        goto L19
    L13:
        if (r3.isEmpty() == true) goto L15;
        r1.h("gyro", r3);     // Catch: Throwable -> L29
    L29:
        th = move-exception;
        com.yy.hiidostatis.inner.util.log.c.c("", th.getMessage(), new Object[0]);     // Catch: Throwable -> L33
        goto L31
    }

    private void j(int r5, List<c> r6, StringBuilder r7) {
        r7.append(r5);
        if (r5 <= 0) goto L15;
        r7.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
        Iterator<c> r8 = r6.iterator();
    L6:
        if (r8.hasNext() == false) goto L11;
        c r9 = r8.next();
        float[] r0 = r9.a;
        int r1 = r0.length;
        int r2 = 0;
    L8:
        if (r2 >= r1) goto L10;
        r7.append(r0[r2]);
        r7.append(',');
        r2 = r2 + 1;
        goto L8
    L10:
        r7.append(r9.b);
        r7.append(':');
        goto L6
    L11:
        r7.setLength(r7.length() - 1);
        return;
    }

    private void k(Context r5) {
        if (this.n == false) goto L5;
        return;
    L5:
        Sensor r6 = this.k;
        if (r6 != null) goto L8;
    L12:
        Sensor r7 = this.l;
        if (r7 != null) goto L15;
    L19:
        Sensor r8 = this.m;
        if (r8 != null) goto L22;
        return;
    L22:
        if (Build.VERSION.SDK_INT < 24) goto L24;
        this.p.registerListener(this, r8, 3);
    L25:
        this.n = true;
        return;
    L24:
        this.p.registerListener(this, 5);
        goto L25
    L15:
        if (Build.VERSION.SDK_INT < 24) goto L17;
        this.p.registerListener(this, r7, 3);
    L18:
        this.n = true;
        goto L19
    L17:
        this.p.registerListener(this, 1, 3);
        goto L18
    L8:
        if (Build.VERSION.SDK_INT < 24) goto L10;
        this.p.registerListener(this, r6, 3);
    L11:
        this.n = true;
        goto L12
    L10:
        this.p.registerListener(this, 4, 3);
        goto L11
    }

    private synchronized void m(Context r6, boolean r7) {
        monitor-enter(this);
        this.s = (int) (System.currentTimeMillis() / 1000);     // Catch: Throwable -> L24
        if (r7 == true) goto L6;
        this.r++;     // Catch: Throwable -> L24
    L6:
        this.t = this.d;     // Catch: Throwable -> L24
        this.u = this.f;     // Catch: Throwable -> L24
        this.v = this.g;     // Catch: Throwable -> L24
        StatisContent r8 = o();     // Catch: Throwable -> L24
        String r0 = r8.b("gyro");     // Catch: Throwable -> L24
        String r1 = r8.b("accel");     // Catch: Throwable -> L24
        String r2 = r8.b("light");     // Catch: Throwable -> L24
        String r9 = r8.b("batlv");     // Catch: Throwable -> L24
        if (r0 != null) goto L9;
    L11:
        if (r1 != null) goto L13;
    L15:
        if (r2 != null) goto L17;
    L19:
        if (r9 != null) goto L21;
    L26:
        monitor-exit(this);
        return;
    L21:
        if (r9.isEmpty() == true) goto L26;
        com.yy.hiidostatis.inner.util.c.b().h(r6, "SENSOR_batlv", r9);     // Catch: Throwable -> L24
        goto L26
    L17:
        if (r2.isEmpty() == true) goto L19;
        com.yy.hiidostatis.inner.util.c.b().h(r6, "SENSOR_light", r2);     // Catch: Throwable -> L24
        goto L19
    L13:
        if (r1.isEmpty() == true) goto L15;
        com.yy.hiidostatis.inner.util.c.b().h(r6, "SENSOR_accel", r1);     // Catch: Throwable -> L24
        goto L15
    L9:
        if (r0.isEmpty() == true) goto L11;
        com.yy.hiidostatis.inner.util.c.b().h(r6, "SENSOR_gyro", r0);     // Catch: Throwable -> L24
    L24:
        th = move-exception;
        com.yy.hiidostatis.inner.util.log.c.c(this, th.getMessage(), new Object[0]);     // Catch: Throwable -> L28
    L28:
        th = move-exception;
        throw th;
    }

    private void n(Context r3, boolean r4) {
        if (c() == true) goto L6;
        if (r4 == true) goto L6;
        return;
    L6:
        com.yy.hiidostatis.inner.util.l.d().a(new a(this, r3, r4));
    }

    private StatisContent o() {
        StatisContent r0 = new StatisContent();
        StringBuilder r1 = new StringBuilder();
        j(this.d, this.h, r1);
        r0.h("gyro", r1.toString());
        r1.setLength(0);
        j(this.f, this.i, r1);
        r0.h("accel", r1.toString());
        r1.setLength(0);
        j(this.g, this.j, r1);
        r0.h("light", r1.toString());
        if (this.o == null) goto L5;
        r0.h("batlv", this.o.toString() + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + b.a(this.w).toString());
    L5:
        return r0;
    }

    private void p(Context r2) {
        if (this.n == true) goto L5;
        return;
    L5:
        if (Build.VERSION.SDK_INT < 24) goto L7;
        this.p.unregisterListener(this, this.k);
        this.p.unregisterListener(this, this.l);
        this.p.unregisterListener(this, this.m);
    L8:
        this.n = false;
        return;
    L7:
        this.p.unregisterListener(this, 2);
        this.p.unregisterListener(this, 16);
        this.p.unregisterListener(this, 127);
        goto L8
    }

    private void q(int r6, float[] r7) {
        if (r6 == 1) goto L26;
        if (r6 == 4) goto L18;
        if (r6 == 5) goto L10;
        return;
    L10:
        if (this.j.isEmpty() == false) goto L13;
        this.j.add(new c(e(r7), System.currentTimeMillis()));
        this.g++;
    L28:
        n(this.w, true);
        return;
    L13:
        if (d(this.j.getLast().a, r7, this.c) == false) goto L34;
        b(r7, this.j);
        int r8 = this.g + 1;
        this.g = r8;
        if ((r8 - this.v) <= 10) goto L35;
    L16:
        n(this.w, false);
        return;
    L35:
        return;
    L34:
        return;
    L18:
        if (this.h.isEmpty() == false) goto L21;
        this.h.add(new c(e(r7), System.currentTimeMillis()));
        this.d++;
        goto L28
    L21:
        if (d(this.h.getLast().a, r7, this.a) == false) goto L37;
        b(r7, this.h);
        int r9 = this.d + 1;
        this.d = r9;
        if ((r9 - this.t) > 10) goto L16;
        return;
    L37:
        return;
    L26:
        if (this.i.isEmpty() == false) goto L30;
        this.i.add(new c(e(r7), System.currentTimeMillis()));
        this.f++;
        goto L28
    L30:
        if (d(this.i.getLast().a, r7, this.b) == false) goto L40;
        b(r7, this.i);
        int r10 = this.f + 1;
        this.f = r10;
        if ((r10 - this.u) > 10) goto L16;
        return;
    }

    public void h(Context r2) {
        if (this.q == true) goto L6;
        return;
    L6:
        if (this.o != null) goto L8;
        this.o = b.a(r2);
    L8:
        k(r2);
    }

    public void i(Context r2) {
        if (this.q == true) goto L5;
        return;
    L5:
        p(r2);
        m(r2, true);
    }

    public void l(Context r2) {
        if (this.q == true) goto L5;
        return;
    L5:
        this.g = 0;
        this.f = 0;
        this.d = 0;
        this.h.clear();
        this.i.clear();
        this.j.clear();
        this.o = b.a(r2);
    }

    @Override // android.hardware.SensorListener
    public void onAccuracyChanged(int r1, int r2) {
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor r1, int r2) {
    }

    @Override // android.hardware.SensorListener
    public void onSensorChanged(int r2, float[] r3) {
        if (this.q == true) goto L10;
        return;
    L10:
        q(r2, r3);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        com.yy.hiidostatis.inner.util.log.c.c(this, th.getMessage(), new Object[0]);
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent r2) {
        if (this.q == true) goto L10;
        return;
    L10:
        q(r2.sensor.getType(), r2.values);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        com.yy.hiidostatis.inner.util.log.c.c(this, th.getMessage(), new Object[0]);
    }
}
