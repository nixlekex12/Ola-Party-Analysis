package com.bytedance.adsdk.lottie;

import com.huawei.hms.framework.common.ContainerUtils;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class Ju<K, V> {
    private int Jd;
    private int NB;
    private int icD;
    private final LinkedHashMap<K, V> pvs;
    private int sUS;
    private int so;
    private int vG;
    private int yiw;

    public Ju(int r4) {
        if (r4 <= 0) goto L7;
        this.vG = r4;
        this.pvs = new LinkedHashMap(0, 0.75f, true);
        return;
    L7:
        throw new IllegalArgumentException("maxSize <= 0");
    }

    private int vG(K r4, V r5) {
        int r0 = icD(r4, r5);
        if (r0 < 0) goto L6;
        return r0;
    L6:
        throw new IllegalStateException("Negative size: " + r4 + ContainerUtils.KEY_VALUE_DELIMITER + r5);
    }

    protected int icD(K r1, V r2) {
        return 1;
    }

    protected V icD(K r1) {
        return null;
    }

    public final V pvs(K r4) {
        if (r4 == null) goto L32;
        monitor-enter(this);
        V r0 = this.pvs.get(r4);     // Catch: Throwable -> L28
        if (r0 == null) goto L9;
        this.yiw++;     // Catch: Throwable -> L28
        monitor-exit(this);     // Catch: Throwable -> L28
        return r0;
    L9:
        this.so++;     // Catch: Throwable -> L28
        monitor-exit(this);     // Catch: Throwable -> L28
        V r1 = icD(r4);
        if (r1 != null) goto L15;
        return null;
    L15:
        monitor-enter(this);
        this.NB++;     // Catch: Throwable -> L25
        V r2 = this.pvs.put(r4, r1);     // Catch: Throwable -> L25
        if (r2 == null) goto L19;
        this.pvs.put(r4, r2);     // Catch: Throwable -> L25
    L20:
        monitor-exit(this);     // Catch: Throwable -> L25
        if (r2 == null) goto L23;
        return r2;
    L23:
        pvs(this.vG);
        return r1;
    L19:
        this.icD += vG(r4, r1);     // Catch: Throwable -> L25
    L25:
        th = move-exception;
        throw th;
    L28:
        th = move-exception;
        throw th;
    L32:
        throw new NullPointerException("key == null");
    }

    public final V pvs(K r3, V r4) {
        if (r3 == null) goto L15;
        if (r4 == null) goto L15;
        monitor-enter(this);
        this.Jd++;     // Catch: Throwable -> L11
        this.icD += vG(r3, r4);     // Catch: Throwable -> L11
        V r5 = this.pvs.put(r3, r4);     // Catch: Throwable -> L11
        if (r5 == null) goto L8;
        this.icD -= vG(r3, r5);     // Catch: Throwable -> L11
    L8:
        monitor-exit(this);     // Catch: Throwable -> L11
        pvs(this.vG);
        return r5;
    L11:
        th = move-exception;
        throw th;
    L15:
        throw new NullPointerException("key == null || value == null");
    }

    public void pvs(int r4) {
    L2:
        monitor-enter(this);
    L21:
        th = move-exception;
        throw th;
    L4:
        if (this.icD < 0) goto L20;
        if (this.pvs.isEmpty() == false) goto L10;
        if (this.icD != 0) goto L20;
    L10:
        if (this.icD <= r4) goto L17;
        if (this.pvs.isEmpty() == true) goto L17;
        Map.Entry<K, V> r0 = this.pvs.entrySet().iterator().next();     // Catch: Throwable -> L21
        K r1 = r0.getKey();     // Catch: Throwable -> L21
        V r2 = r0.getValue();     // Catch: Throwable -> L21
        this.pvs.remove(r1);     // Catch: Throwable -> L21
        this.icD -= vG(r1, r2);     // Catch: Throwable -> L21
        this.sUS++;     // Catch: Throwable -> L21
        monitor-exit(this);     // Catch: Throwable -> L21
    L17:
        monitor-exit(this);     // Catch: Throwable -> L21
        return;
    L20:
        throw new IllegalStateException(getClass().getName() + ".sizeOf() is reporting inconsistent results!");     // Catch: Throwable -> L21
    }

    public final synchronized String toString() {
        monitor-enter(this);
        int r0 = this.yiw;     // Catch: Throwable -> L10
        int r1 = this.so + r0;     // Catch: Throwable -> L10
        if (r1 == 0) goto L6;
        int r2 = (r0 * 100) / r1;     // Catch: Throwable -> L10
    L7:
        String r3 = String.format(Locale.US, "LruCache[maxSize=%d,hits=%d,misses=%d,hitRate=%d%%]", new Object[]{Integer.valueOf(this.vG), Integer.valueOf(this.yiw), Integer.valueOf(this.so), Integer.valueOf(r2)});     // Catch: Throwable -> L10
        monitor-exit(this);
        return r3;
    L6:
        r2 = 0;
    L10:
        th = move-exception;
        throw th;
    }
}
