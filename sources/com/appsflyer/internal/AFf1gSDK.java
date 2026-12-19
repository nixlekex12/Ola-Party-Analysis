package com.appsflyer.internal;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class AFf1gSDK implements SensorEventListener {

    @NonNull
    private final String AFInAppEventParameterName;
    private final long[] AFInAppEventType;

    @NonNull
    private final String AFKeystoreWrapper;
    private double AFLogger;

    @Nullable
    private Executor afDebugLog;
    private final int afErrorLog;
    private long afRDLog;
    private final int valueOf;
    private final float[][] values;

    AFf1gSDK(Sensor r4) {
        this.values = new float[2][];
        this.AFInAppEventType = new long[2];
        int r0 = r4.getType();
        this.valueOf = r0;
        String r1 = r4.getName();
        String r2 = "";
        if (r1 != null) goto L5;
        r1 = "";
    L5:
        this.AFInAppEventParameterName = r1;
        String r5 = r4.getVendor();
        if (r5 == null) goto L9;
        r2 = r5;
    L9:
        this.AFKeystoreWrapper = r2;
        this.afErrorLog = ((((r0 + 31) * 31) + r1.hashCode()) * 31) + r2.hashCode();
    }

    @NonNull
    private Map<String, Object> AFInAppEventParameterName() {
        ConcurrentHashMap r0 = new ConcurrentHashMap(7);
        r0.put("sT", Integer.valueOf(this.valueOf));
        r0.put("sN", this.AFInAppEventParameterName);
        r0.put("sV", this.AFKeystoreWrapper);
        float[] r1 = this.values[0];
        if (r1 == null) goto L5;
        r0.put("sVS", AFKeystoreWrapper(r1));
    L5:
        float[] r2 = this.values[1];
        if (r2 == null) goto L8;
        r0.put("sVE", AFKeystoreWrapper(r2));
    L8:
        return r0;
    }

    private /* synthetic */ void AFInAppEventType(SensorEvent r1) {
        AFKeystoreWrapper(r1);
    }

    private boolean AFInAppEventType() {
        if (this.values[0] == null) goto L6;
        return true;
    L6:
        return false;
    }

    private static double AFKeystoreWrapper(@NonNull float[] r8, @NonNull float[] r9) {
        int r0 = Math.min(r8.length, r9.length);
        double r1 = 0.0d;
        int r3 = 0;
    L3:
        if (r3 >= r0) goto L6;
        r1 = r1 + StrictMath.pow(r8[r3] - r9[r3], 2.0d);
        r3 = r3 + 1;
        goto L3
    L6:
        return Math.sqrt(r1);
    }

    @NonNull
    private static List<Float> AFKeystoreWrapper(@NonNull float[] r4) {
        ArrayList r0 = new ArrayList(r4.length);
        int r1 = r4.length;
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L5;
        r0.add(Float.valueOf(r4[r2]));
        r2 = r2 + 1;
        goto L3
    L5:
        return r0;
    }

    @WorkerThread
    private void AFKeystoreWrapper(SensorEvent r13) {
        long r0 = r13.timestamp;
        float[] r14 = r13.values;
        long r2 = System.currentTimeMillis();
        float[][] r4 = this.values;
        float[] r6 = r4[0];
        if (r6 != null) goto L6;
        r4[0] = Arrays.copyOf(r14, r14.length);
        this.AFInAppEventType[0] = r2;
        return;
    L6:
        float[] r5 = r4[1];
        if (r5 != null) goto L11;
        float[] r15 = Arrays.copyOf(r14, r14.length);
        this.values[1] = r15;
        this.AFInAppEventType[1] = r2;
        this.AFLogger = AFKeystoreWrapper(r6, r15);
        return;
    L11:
        if (50000000 > (r0 - this.afRDLog)) goto L20;
        this.afRDLog = r0;
        if (Arrays.equals(r5, r14) == false) goto L16;
        this.AFInAppEventType[1] = r2;
        return;
    L16:
        double r1 = AFKeystoreWrapper(r6, r14);
        if (r1 <= this.AFLogger) goto L21;
        this.values[1] = Arrays.copyOf(r14, r14.length);
        this.AFInAppEventType[1] = r2;
        this.AFLogger = r1;
        return;
    L21:
        return;
    }

    public static /* synthetic */ void a(AFf1gSDK r0, SensorEvent r1) {
        r0.AFInAppEventType(r1);
    }

    @NonNull
    private synchronized Executor values() {
        monitor-enter(this);
    L9:
        th = move-exception;
        throw th;
    L4:
        if (this.afDebugLog != null) goto L6;
        this.afDebugLog = com.yy.base.taskexecutor.hook.a.h("\u200bcom.appsflyer.internal.AFf1gSDK", "com.appsflyer.internal.AFf1gSDK#values");     // Catch: Throwable -> L9
    L6:
        Executor r0 = this.afDebugLog;     // Catch: Throwable -> L9
        monitor-exit(this);
        return r0;
    }

    private boolean values(int r2, @NonNull String r3, @NonNull String r4) {
        if (this.valueOf == r2) goto L5;
        return false;
    L5:
        if (this.AFInAppEventParameterName.equals(r3) == true) goto L7;
        return false;
    L7:
        if (this.AFKeystoreWrapper.equals(r4) == false) goto L13;
        return true;
    L13:
        return false;
    }

    public final boolean equals(Object r3) {
        if (r3 != this) goto L6;
        return true;
    L6:
        if ((r3 instanceof AFf1gSDK) == false) goto L9;
        AFf1gSDK r4 = (AFf1gSDK) r3;
        return values(r4.valueOf, r4.AFInAppEventParameterName, r4.AFKeystoreWrapper);
    L9:
        return false;
    }

    public final int hashCode() {
        return this.afErrorLog;
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor r1, int r2) {
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(final SensorEvent r3) {
        if (Looper.myLooper() != Looper.getMainLooper()) goto L6;
        values().execute(new u(this, r3));
        return;
    L6:
        AFKeystoreWrapper(r3);
    }

    final void values(@NonNull Map<AFf1gSDK, Map<String, Object>> r4, boolean r5) {
        if (AFInAppEventType() == false) goto L16;
        r4.put(this, AFInAppEventParameterName());
        if (r5 == false) goto L21;
        int r6 = this.values.length;
        int r7 = 0;
        int r0 = 0;
    L7:
        if (r0 >= r6) goto L9;
        this.values[r0] = null;
        r0 = r0 + 1;
        goto L7
    L9:
        int r8 = this.AFInAppEventType.length;
    L11:
        if (r7 >= r8) goto L13;
        this.AFInAppEventType[r7] = 0;
        r7 = r7 + 1;
        goto L11
    L13:
        this.AFLogger = 0.0d;
        this.afRDLog = 0;
        return;
    L21:
        return;
    L16:
        if (r4.containsKey(this) == true) goto L22;
        r4.put(this, AFInAppEventParameterName());
        return;
    }
}
