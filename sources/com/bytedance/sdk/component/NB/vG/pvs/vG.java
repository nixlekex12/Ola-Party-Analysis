package com.bytedance.sdk.component.NB.vG.pvs;

import android.util.Log;
import com.huawei.hms.framework.common.ContainerUtils;
import java.lang.ref.SoftReference;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class vG<K, V> {
    private int Jd;
    private int NB;
    private int icD;
    private final LinkedHashMap<K, SoftReference<V>> pvs;
    private int sUS;
    private int so;
    private int vG;
    private int yiw;

    public vG(int r4) {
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

    public final V pvs(K r5) {
        if (r5 == null) goto L37;
        monitor-enter(this);
        SoftReference<V> r0 = this.pvs.get(r5);     // Catch: Throwable -> L33
        if (r0 == null) goto L12;
        V r1 = r0.get();     // Catch: Throwable -> L33
        if (r1 == null) goto L11;
        this.yiw++;     // Catch: Throwable -> L33
        monitor-exit(this);     // Catch: Throwable -> L33
        return r1;
    L11:
        this.pvs.remove(r5);     // Catch: Throwable -> L33
    L13:
        this.so++;     // Catch: Throwable -> L33
        monitor-exit(this);     // Catch: Throwable -> L33
        V r2 = icD(r5);
        if (r2 != null) goto L18;
        return null;
    L18:
        monitor-enter(this);
        this.NB++;     // Catch: Throwable -> L30
        SoftReference<V> r3 = this.pvs.put(r5, new SoftReference(r2));     // Catch: Throwable -> L30
        if (r3 == null) goto L22;
        r1 = r3.get();     // Catch: Throwable -> L30
    L22:
        if (r1 == null) goto L24;
        this.pvs.put(r5, r3);     // Catch: Throwable -> L30
    L25:
        monitor-exit(this);     // Catch: Throwable -> L30
        if (r1 == null) goto L28;
        return r1;
    L28:
        pvs(this.vG);
        return r2;
    L24:
        this.icD += vG(r5, r2);     // Catch: Throwable -> L30
    L30:
        th = move-exception;
        throw th;
    L12:
        r1 = null;
    L33:
        th = move-exception;
        throw th;
    L37:
        throw new NullPointerException("key == null");
    }

    public final V pvs(K r4, V r5) {
        if (r4 == null) goto L18;
        if (r5 == null) goto L18;
        V r0 = null;
        monitor-enter(this);
        this.Jd++;     // Catch: Throwable -> L14
        this.icD += vG(r4, r5);     // Catch: Throwable -> L14
        SoftReference<V> r6 = this.pvs.put(r4, new SoftReference(r5));     // Catch: Throwable -> L14
        if (r6 == null) goto L11;
        r0 = r6.get();     // Catch: Throwable -> L14
        if (r0 == null) goto L11;
        this.icD -= vG(r4, r0);     // Catch: Throwable -> L14
    L11:
        monitor-exit(this);     // Catch: Throwable -> L14
        pvs(this.vG);
        return r0;
    L14:
        th = move-exception;
        throw th;
    L18:
        throw new NullPointerException("key == null || value == null");
    }

    public void pvs(int r4) {
    L2:
        monitor-enter(this);
    L27:
        th = move-exception;
        throw th;
    L4:
        if (this.icD < 0) goto L24;
        if (this.pvs.isEmpty() == false) goto L11;
        if (this.icD != 0) goto L24;
    L11:
        if (this.icD <= r4) goto L12;
        Map.Entry<K, SoftReference<V>> r0 = this.pvs.entrySet().iterator().next();     // Catch: Throwable -> L27
        if (r0 == null) goto L16;
        K r1 = r0.getKey();     // Catch: Throwable -> L27
        SoftReference<V> r2 = r0.getValue();     // Catch: Throwable -> L27
        this.pvs.remove(r1);     // Catch: Throwable -> L27
        if (r2 == null) goto L21;
        this.icD -= vG(r1, r2.get());     // Catch: Throwable -> L27
    L21:
        this.sUS++;     // Catch: Throwable -> L27
        monitor-exit(this);     // Catch: Throwable -> L27
        goto L2
    L16:
        monitor-exit(this);     // Catch: Throwable -> L27
        return;
    L12:
        monitor-exit(this);     // Catch: Throwable -> L27
        return;
    L24:
        Log.e("LruCache", "oom maybe occured, clear cache. size= " + this.icD + ", maxSize: " + r4);     // Catch: Throwable -> L27
        this.icD = 0;     // Catch: Throwable -> L27
        this.pvs.clear();     // Catch: Throwable -> L27
        monitor-exit(this);     // Catch: Throwable -> L27
    }

    public final synchronized String toString() {
        monitor-enter(this);
        int r0 = this.yiw;     // Catch: Throwable -> L10
        int r1 = this.so + r0;     // Catch: Throwable -> L10
        if (r1 == 0) goto L6;
        int r2 = (r0 * 100) / r1;     // Catch: Throwable -> L10
    L7:
        String r3 = String.format("LruCache[maxSize=%d,hits=%d,misses=%d,hitRate=%d%%]", new Object[]{Integer.valueOf(this.vG), Integer.valueOf(this.yiw), Integer.valueOf(this.so), Integer.valueOf(r2)});     // Catch: Throwable -> L10
        monitor-exit(this);
        return r3;
    L6:
        r2 = 0;
    L10:
        th = move-exception;
        throw th;
    }
}
