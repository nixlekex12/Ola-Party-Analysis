package com.pgl.ssdk;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class D implements SensorEventListener {
    private static D f;
    private SensorManager a;
    private int b;
    private int c;
    private float[] d;
    private List<String> e;

    private D(Context r2) {
        this.a = null;
        this.c = 0;
        this.d = new float[3];
        this.e = new ArrayList();
        Context r3 = r2.getApplicationContext();
        if (r3 == null) goto L9;
        this.a = (SensorManager) r3.getSystemService("sensor");     // Catch: Throwable -> L6
        return;
    L10:
        return;
    }

    public static D a(Context r2) {
        if (f != null) goto L15;
        monitor-enter(D.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (f != null) goto L9;
        f = new D(r2);     // Catch: Throwable -> L11
    L9:
        monitor-exit(D.class);     // Catch: Throwable -> L11
    L15:
        return f;
    }

    private synchronized void c() {
        monitor-enter(this);
        SensorManager r0 = this.a;     // Catch: Throwable -> L10 Exception -> L15
        if (r0 == null) goto L13;
        int r1 = this.b - 1;     // Catch: Throwable -> L10 Exception -> L15
        this.b = r1;     // Catch: Throwable -> L10 Exception -> L15
        if (r1 != 0) goto L13;
        r0.unregisterListener(this);     // Catch: Throwable -> L10 Exception -> L15
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    L13:
        monitor-exit(this);
    }

    public void a() {
        monitor-enter(this);     // Catch: Throwable -> L30
        SensorManager r3 = this.a;     // Catch: Throwable -> L12 Exception -> L42
        if (r3 == null) goto L15;
        if (this.b == 0) goto L9;
    L10:
        this.b++;     // Catch: Throwable -> L12 Exception -> L42
        goto L15
    L9:
        if (this.a.registerListener(this, r3.getDefaultSensor(1), 3) == false) goto L15;
    L12:
        th = move-exception;
        throw th;     // Catch: Throwable -> L30
    L15:
        monitor-exit(this);     // Catch: Throwable -> L30
        monitor-enter(this);     // Catch: Throwable -> L30
        int r4 = 0;
    L44:
    L27:
        th = move-exception;
        throw th;     // Catch: Throwable -> L30
    L19:
        if (this.c != 0) goto L23;
        if (r4 >= 10) goto L23;
        r4 = r4 + 1;     // Catch: Throwable -> L27
        wait(100);     // Catch: Throwable -> L27
    L23:
        monitor-exit(this);     // Catch: Throwable -> L27
        DecimalFormat r5 = new DecimalFormat("0.0");     // Catch: Throwable -> L33
        StringBuilder r6 = new StringBuilder();     // Catch: Throwable -> L33
        r6.append(r5.format(this.d[0]));     // Catch: Throwable -> L33
        r6.append(",");     // Catch: Throwable -> L33
        r6.append(r5.format(this.d[1]));     // Catch: Throwable -> L33
        r6.append(",");     // Catch: Throwable -> L33
        double r7 = this.d[2];     // Catch: Throwable -> L33
    L25:
        r6.append(r5.format(r7));     // Catch: Throwable -> L33
        String r0 = r6.toString();     // Catch: Throwable -> L33
    L34:
        c();
        this.c = 0;
        if (r0 != null) goto L37;
        return;
    L37:
        this.e.add(r0);
        int r1 = this.e.size();     // Catch: Throwable -> L43
        if (r1 <= 20) goto L53;
        ArrayList r2 = new ArrayList(this.e.subList(r1 - 10, r1));     // Catch: Throwable -> L43
        this.e.clear();     // Catch: Throwable -> L43
        this.e = r2;     // Catch: Throwable -> L43
        return;
    L53:
        return;
    L54:
        return;
    L30:
        r5 = new DecimalFormat("0.0");     // Catch: Throwable -> L33
        r6 = new StringBuilder();     // Catch: Throwable -> L33
        r6.append(r5.format(this.d[0]));     // Catch: Throwable -> L33
        r6.append(",");     // Catch: Throwable -> L33
        r6.append(r5.format(this.d[1]));     // Catch: Throwable -> L33
        r6.append(",");     // Catch: Throwable -> L33
        r7 = this.d[2];     // Catch: Throwable -> L33
    L33:
        r0 = null;
        goto L34
    }

    public synchronized String b() {
        monitor-enter(this);
        String r0 = "";
        int r1 = this.e.size();     // Catch: Throwable -> L22
        if (r1 > 0) goto L8;
        monitor-exit(this);
        return "";
    L8:
        if (r1 != 1) goto L26;
        String r2 = this.e.get(0);     // Catch: Throwable -> L22
        monitor-exit(this);
        return r2;
    L26:
        List<String> r4 = this.e;     // Catch: Throwable -> L25
        int r5 = r1 - 10;     // Catch: Throwable -> L25
        if (r5 > 0) goto L15;
        r5 = 0;
    L15:
        List<String> r3 = r4.subList(r5, r1);     // Catch: Throwable -> L25
        int r6 = 0;
    L17:
        if (r6 >= r3.size()) goto L19;
        r0 = r0 + r3.get(r6) + HiAnalyticsConstant.REPORT_VAL_SEPARATOR;     // Catch: Throwable -> L25
        r6 = r6 + 1;     // Catch: Throwable -> L25
        goto L17
    L19:
        r0 = r0.substring(0, r0.length() - 1);     // Catch: Throwable -> L25
    L20:
        monitor-exit(this);
        return r0;
    L22:
        th = move-exception;
        throw th;
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor r1, int r2) {
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent r1) {
        this.d = r1.values;
        this.c = 1;
    }
}
