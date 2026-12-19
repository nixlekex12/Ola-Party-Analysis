package com.bytedance.sdk.component.NB.vG.pvs.pvs;

import android.util.Log;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.concurrent.ExecutorService;
import okio.Segment;

/* JADX INFO: loaded from: classes.dex */
public class icD implements com.bytedance.sdk.component.NB.vG {
    private pvs icD;
    private long pvs;

    public icD(File r7, long r8, ExecutorService r10) {
        this.pvs = r8;
        this.icD = pvs.pvs(r7, 20210302, 1, r8, r10);     // Catch: IOException -> L5
        return;
    L5:
        e = move-exception;
        Log.w("LruCountDiskCache", e.toString());
    }

    @Override // com.bytedance.sdk.component.NB.pvs
    public /* synthetic */ boolean icD(String r1) {
        return vG(r1);
    }

    /* JADX INFO: renamed from: icD, reason: avoid collision after fix types in other method */
    public byte[] icD2(String r7) {
        pvs r0 = this.icD;
        InputStream r1 = null;
        if (r0 == null) goto L40;
        if (r7 == null) goto L40;
        pvs.vG r8 = r0.pvs(r7);     // Catch: Throwable -> L29 IOException -> L31
        if (r8 != null) goto L11;
        com.bytedance.sdk.component.NB.vG.vG.icD.pvs(null);
        com.bytedance.sdk.component.NB.vG.vG.icD.pvs(null);
        return null;
    L11:
        InputStream r9 = r8.pvs(0);     // Catch: Throwable -> L29 IOException -> L31
        if (r9 != null) goto L44;
        ByteArrayOutputStream r2 = null;
    L24:
        byte[] r3 = r2.toByteArray();     // Catch: IOException -> L27 Throwable -> L36
        com.bytedance.sdk.component.NB.vG.vG.icD.pvs(r9);
        com.bytedance.sdk.component.NB.vG.vG.icD.pvs(r2);
        return r3;
    L27:
        e = e;
    L33:
        Log.w("LruCountDiskCache", e.toString());     // Catch: Throwable -> L36
        com.bytedance.sdk.component.NB.vG.vG.icD.pvs(r9);
        com.bytedance.sdk.component.NB.vG.vG.icD.pvs(r2);
        return null;
    L36:
        th = th;
    L37:
        r1 = r9;
    L38:
        com.bytedance.sdk.component.NB.vG.vG.icD.pvs(r1);
        com.bytedance.sdk.component.NB.vG.vG.icD.pvs(r2);
        throw th;
    L44:
        r2 = new ByteArrayOutputStream();     // Catch: Throwable -> L19 IOException -> L21
    L41:
        byte[] r4 = new byte[Segment.SHARE_MINIMUM];     // Catch: IOException -> L27 Throwable -> L36
    L16:
        int r5 = r9.read(r4);     // Catch: IOException -> L27 Throwable -> L36
        if (r5 == (-1)) goto L24;
        r2.write(r4, 0, r5);     // Catch: IOException -> L27 Throwable -> L36
    L21:
        e = e;
        r2 = null;
    L19:
        th = th;
        r2 = null;
        goto L37
    L31:
        e = e;
        r9 = null;
        r2 = null;
    L29:
        th = th;
        r2 = null;
    L40:
        return null;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.sdk.component.NB.vG
    public InputStream pvs(String r3) {
        pvs r0 = this.icD;
        if (r0 != null) goto L12;
        return null;
    L12:
        pvs.vG r4 = r0.pvs(r3);     // Catch: IOException -> L9
        if (r4 == null) goto L11;
        return r4.pvs(0);
    L11:
        return null;
    L9:
        e = move-exception;
        Log.w("LruCountDiskCache", e.getMessage());
        goto L11
    }

    @Override // com.bytedance.sdk.component.NB.pvs
    public /* synthetic */ byte[] pvs(String r1) {
        return icD2(r1);
    }

    @Override // com.bytedance.sdk.component.NB.pvs
    public /* bridge */ /* synthetic */ boolean pvs(String r1, byte[] r2) {
        return pvs2(r1, r2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX INFO: renamed from: pvs, reason: avoid collision after fix types in other method */
    public boolean pvs2(String r7, byte[] r8) {
        pvs r1 = this.icD;
        if (r1 == null) goto L37;
        if (r8 == null) goto L37;
        if (r7 == null) goto L37;
        pvs.C0202pvs r3 = null;
        ?? r4 = 0;
        pvs.C0202pvs r2 = r1.icD(r7);     // Catch: Throwable -> L24 IOException -> L26
        if (r2 != null) goto L14;
        Log.w("LruCountDiskCache", "save " + r7 + " failed for edit null");     // Catch: IOException -> L22 Throwable -> L24
        com.bytedance.sdk.component.NB.vG.vG.icD.pvs(null);
        return false;
    L14:
        OutputStream r5 = r2.pvs(0);     // Catch: IOException -> L22 Throwable -> L24
        if (r5 != pvs.vG) goto L19;
        Log.w("LruCountDiskCache", "save " + r7 + " failed for null OutputStream");     // Catch: IOException -> L22 Throwable -> L24
        com.bytedance.sdk.component.NB.vG.vG.icD.pvs(r5);
        return false;
    L19:
        r5.write(r8);     // Catch: IOException -> L22 Throwable -> L24
        r2.pvs();     // Catch: IOException -> L22 Throwable -> L24
        this.icD.pvs();     // Catch: IOException -> L22 Throwable -> L24
        com.bytedance.sdk.component.NB.vG.vG.icD.pvs(r5);
        return true;
    L22:
        e = e;
        r3 = r2;
    L40:
        Log.w("LruCountDiskCache", e.toString());     // Catch: Throwable -> L33
        if (r3 != null) goto L43;
    L31:
        com.bytedance.sdk.component.NB.vG.vG.icD.pvs(0);
        return false;
    L43:
        r3.icD();     // Catch: IOException -> L38 Throwable -> L33
    L33:
        th = th;
        r4 = r3;
    L35:
        com.bytedance.sdk.component.NB.vG.vG.icD.pvs(r4);
        throw th;
    L24:
        th = th;
    L26:
        e = e;
    L37:
        return false;
    }

    public boolean vG(String r4) {
        boolean r0 = false;
        pvs.vG r5 = this.icD.pvs(r4);     // Catch: Throwable -> L8 IOException -> L10
        if (r5 == null) goto L6;
        r0 = true;
    L6:
        com.bytedance.sdk.component.NB.vG.vG.icD.pvs(r5);
        return r0;
    L10:
        e = move-exception;
        Log.w("LruCountDiskCache", e.getMessage());     // Catch: Throwable -> L8
        com.bytedance.sdk.component.NB.vG.vG.icD.pvs(null);
        return false;
    L8:
        th = move-exception;
        com.bytedance.sdk.component.NB.vG.vG.icD.pvs(null);
        throw th;
    }
}
