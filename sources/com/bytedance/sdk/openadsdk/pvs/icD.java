package com.bytedance.sdk.openadsdk.pvs;

import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes2.dex */
public class icD extends pvs {
    private int icD;
    private int pvs;
    private volatile boolean vG;

    public icD(int r2, int r3) {
        this.pvs = 15;
        this.icD = 3;
        if (r2 <= 0) goto L7;
        this.pvs = r2;
        this.icD = r3;
        return;
    L7:
        throw new IllegalArgumentException("Max count must be positive number!");
    }

    public icD(int r2, int r3, boolean r4) {
        this.pvs = 15;
        this.icD = 3;
        if (r2 <= 0) goto L7;
        this.pvs = r2;
        this.icD = r3;
        this.vG = r4;
        return;
    L7:
        throw new IllegalArgumentException("Max count must be positive number!");
    }

    private void Jd(List<File> r9) {
        if (r9 != null) goto L27;
        return;
    L27:
        if (r9.size() == 0) goto L38;
        long r0 = icD(r9);     // Catch: Throwable -> L26
        int r2 = r9.size();     // Catch: Throwable -> L26
        boolean r3 = pvs(r0, r2);     // Catch: Throwable -> L26
        if (r3 == false) goto L9;
        return;
    L9:
        TreeMap r4 = new TreeMap();     // Catch: Throwable -> L26
        Iterator<File> r10 = r9.iterator();     // Catch: Throwable -> L26
    L11:
        if (r10.hasNext() == false) goto L13;
        File r5 = r10.next();     // Catch: Throwable -> L26
        r4.put(Long.valueOf(r5.lastModified()), r5);     // Catch: Throwable -> L26
        goto L11
    L13:
        Iterator r11 = r4.entrySet().iterator();     // Catch: Throwable -> L26
    L14:
        if (r11.hasNext() == false) goto L40;
        Map.Entry r6 = (Map.Entry) r11.next();     // Catch: Throwable -> L26
        if (r6 == null) goto L14;
        if (r3 == true) goto L14;
        ((Long) r6.getKey()).longValue();     // Catch: Throwable -> L26
        File r7 = (File) r6.getValue();     // Catch: Throwable -> L26
        long r8 = r7.length();     // Catch: Throwable -> L26
        if (r7.delete() == false) goto L23;
        r2 = r2 - 1;     // Catch: Throwable -> L26
        r0 = r0 - r8;     // Catch: Throwable -> L26
    L23:
        if (pvs(r7, r0, r2) == false) goto L14;
        return;
    L40:
        return;
    L38:
        return;
    }

    private void vG(List<File> r8) {
        long r0 = icD(r8);
        int r2 = r8.size();
        if (pvs(r0, r2) == true) goto L12;
        Iterator<File> r9 = r8.iterator();
    L6:
        if (r9.hasNext() == false) goto L16;
        File r3 = r9.next();
        long r4 = r3.length();
        if (r3.delete() == false) goto L11;
        r2 = r2 - 1;
        r0 = r0 - r4;
    L11:
        if (pvs(r3, r0, r2) == false) goto L6;
        return;
    L16:
        return;
    }

    @Override // com.bytedance.sdk.openadsdk.pvs.pvs
    protected void pvs(List<File> r2) {
        if (this.vG == false) goto L6;
        Jd(r2);
        this.vG = false;
        return;
    L6:
        vG(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.pvs.pvs
    protected boolean pvs(long r1, int r3) {
        if (r3 > this.pvs) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.pvs.pvs
    protected boolean pvs(File r1, long r2, int r4) {
        if (r4 > this.icD) goto L6;
        return true;
    L6:
        return false;
    }
}
