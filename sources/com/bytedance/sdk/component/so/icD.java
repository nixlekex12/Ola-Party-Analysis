package com.bytedance.sdk.component.so;

import android.os.SystemClock;
import com.bytedance.sdk.component.utils.Ju;

/* JADX INFO: loaded from: classes.dex */
class icD implements Comparable, Runnable {
    private Thread Jd;
    private pvs icD;
    private so pvs;
    private long vG;

    public icD(so r1, pvs r2) {
        this.pvs = r1;
        this.icD = r2;
        this.vG = SystemClock.uptimeMillis();
    }

    private void pvs(String r3, String r4, long r5) {
        Ju.pvs("DelegateRunnable", "pool is " + r3 + "  name is " + r4 + "is timeout,cost " + r5);
    }

    @Override // java.lang.Comparable
    public int compareTo(Object r2) {
        if ((r2 instanceof icD) == true) goto L5;
        return 0;
    L5:
        return this.pvs.compareTo2(((icD) r2).pvs());
    }

    public boolean equals(Object r2) {
        if ((r2 instanceof icD) == false) goto L10;
        so r0 = this.pvs;
        if (r0 != null) goto L7;
        return false;
    L7:
        if (r0.equals(((icD) r2).pvs()) == false) goto L13;
        return true;
    L13:
        return false;
    L10:
        return false;
    }

    public int hashCode() {
        return this.pvs.hashCode();
    }

    public so pvs() {
        return this.pvs;
    }

    @Override // java.lang.Runnable
    public void run() {
        long r0 = SystemClock.uptimeMillis();
        this.Jd = Thread.currentThread();
        so r2 = this.pvs;
        if (r2 == null) goto L5;
        r2.run();
    L5:
        long r3 = SystemClock.uptimeMillis() - r0;
        if (this.icD == null) goto L9;
        Jd.pvs();
    L9:
        if (Ju.pvs() == false) goto L85;
        pvs r1 = this.icD;
        if (r1 == null) goto L13;
        r1.pvs();
    L13:
        so r4 = this.pvs;
        if (r4 == null) goto L16;
        r4.getName();
    L16:
        String r5 = this.icD.pvs();
        r5.hashCode();
        byte r6 = -1;
        switch(r5.hashCode()) {
            case 3107: goto L36;
            case 3366: goto L32;
            case 107332: goto L28;
            case 3237136: goto L24;
            case 212371911: goto L20;
            default: goto L39;
        };
    L39:
        String r7 = "null";
        switch(r6) {
            case 0: goto L75;
            case 1: goto L64;
            case 2: goto L53;
            case 3: goto L75;
            case 4: goto L43;
            default: goto L91;
        };
    L91:
        return;
    L43:
        if (r3 <= 1000) goto L86;
        pvs r8 = this.icD;
        if (r8 == null) goto L47;
        String r9 = r8.pvs();
    L48:
        so r10 = this.pvs;
        if (r10 == null) goto L51;
        r7 = r10.getName();
    L51:
        pvs(r9, r7, r3);
        return;
    L47:
        r9 = "null";
        goto L48
    L86:
        return;
    L53:
        if (r3 <= 3000) goto L88;
        pvs r11 = this.icD;
        if (r11 == null) goto L57;
        String r12 = r11.pvs();
    L58:
        so r13 = this.pvs;
        if (r13 == null) goto L61;
        r7 = r13.getName();
    L61:
        pvs(r12, r7, r3);
        return;
    L57:
        r12 = "null";
        goto L58
    L88:
        return;
    L64:
        if (r3 <= 5000) goto L89;
        pvs r14 = this.icD;
        if (r14 == null) goto L68;
        String r15 = r14.pvs();
    L69:
        so r16 = this.pvs;
        if (r16 == null) goto L72;
        r7 = r16.getName();
    L72:
        pvs(r15, r7, r3);
        return;
    L68:
        r15 = "null";
        goto L69
    L89:
        return;
    L75:
        if (r3 <= 2000) goto L90;
        pvs r17 = this.icD;
        if (r17 == null) goto L79;
        String r18 = r17.pvs();
    L80:
        so r19 = this.pvs;
        if (r19 == null) goto L83;
        r7 = r19.getName();
    L83:
        pvs(r18, r7, r3);
        return;
    L79:
        r18 = "null";
        goto L80
    L90:
        return;
    L20:
        if (r5.equals("computation") == false) goto L39;
        r6 = 4;
        goto L39
    L24:
        if (r5.equals("init") == false) goto L39;
        r6 = 3;
        goto L39
    L28:
        if (r5.equals("log") == false) goto L39;
        r6 = 2;
        goto L39
    L32:
        if (r5.equals("io") == false) goto L39;
        r6 = 1;
        goto L39
    L36:
        if (r5.equals("ad") == false) goto L39;
        r6 = 0;
        goto L39
    }
}
