package com.bytedance.sdk.component.NB.vG.pvs;

import android.content.Context;
import android.os.Environment;
import android.os.StatFs;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class pvs implements com.bytedance.sdk.component.NB.icD, Cloneable {
    private static volatile com.bytedance.sdk.component.NB.icD sUS;
    private boolean Jd;
    private File NB;
    private int icD;
    private long pvs;
    private boolean vG;

    public pvs(int r10, long r11, File r13) {
        if (r10 == 0) goto L5;
        boolean r6 = true;
    L7:
        if (r11 == 0) goto L9;
        boolean r7 = true;
    L10:
        this(r10, r11, r6, r7, r13);
        return;
    L9:
        r7 = false;
        goto L10
    L5:
        r6 = false;
        goto L7
    }

    public pvs(int r1, long r2, boolean r4, boolean r5, File r6) {
        this.pvs = r2;
        this.icD = r1;
        this.vG = r4;
        this.Jd = r5;
        this.NB = r6;
    }

    public static com.bytedance.sdk.component.NB.icD pvs(File r7) {
        r7.mkdirs();
        if (sUS != null) goto L5;
        int r0 = Math.min(Long.valueOf(Runtime.getRuntime().maxMemory()).intValue() / 16, 31457280);
        long r3 = so();
        long r5 = 16;
    L6:
        long r1 = Math.max(Math.min(r3 / r5, 41943040), 20971520);
        return new pvs(Math.max(r0, 26214400), r1, r7);
    L5:
        r0 = Math.min(sUS.icD() / 2, 31457280);
        r3 = sUS.pvs();
        r5 = 2;
        goto L6
    }

    public static void pvs(Context r1, com.bytedance.sdk.component.NB.icD r2) {
        if (r2 == null) goto L5;
        sUS = r2;
        return;
    L5:
        sUS = pvs(new File(r1.getCacheDir(), "image"));
    }

    private static long so() {
        StatFs r1 = new StatFs(Environment.getDataDirectory().getPath());
        return ((long) r1.getAvailableBlocks()) * r1.getBlockSize();
    }

    public static com.bytedance.sdk.component.NB.icD yiw() {
        return sUS;
    }

    @Override // com.bytedance.sdk.component.NB.icD
    public boolean Jd() {
        return this.Jd;
    }

    @Override // com.bytedance.sdk.component.NB.icD
    public File NB() {
        return this.NB;
    }

    @Override // com.bytedance.sdk.component.NB.icD
    public int icD() {
        return this.icD;
    }

    @Override // com.bytedance.sdk.component.NB.icD
    public long pvs() {
        return this.pvs;
    }

    @Override // com.bytedance.sdk.component.NB.icD
    public boolean sUS() {
        return true;
    }

    @Override // com.bytedance.sdk.component.NB.icD
    public boolean vG() {
        return this.vG;
    }
}
