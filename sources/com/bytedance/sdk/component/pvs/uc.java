package com.bytedance.sdk.component.pvs;

import android.net.Uri;
import com.bytedance.component.sdk.annotation.MainThread;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
class uc {
    private final rCZ Jd;
    private qh.pvs NB;
    private final Set<String> icD;
    private final Set<String> pvs;
    private final OT vG;

    uc(rCZ r2, Set<String> r3, Set<String> r4) {
        this.vG = vA.pvs;
        this.Jd = r2;
        if (r3 != null) goto L5;
    L8:
        LinkedHashSet r5 = new LinkedHashSet();
    L9:
        this.pvs = r5;
        if (r4 != null) goto L12;
    L17:
        LinkedHashSet r6 = new LinkedHashSet();
    L15:
        this.icD = r6;
        return;
    L12:
        if (r4.isEmpty() == true) goto L17;
        r6 = new LinkedHashSet(r4);
        goto L15
    L5:
        if (r3.isEmpty() == true) goto L8;
        r5 = new LinkedHashSet(r3);
        goto L9
    }

    private ny pvs(String r1, icD r2, boolean r3) {
        if (r3 == true) goto L5;
    L8:
        return null;
    L5:
        if (this.Jd == null) goto L8;
        throw null;
    }

    final synchronized ny icD(String r2, icD r3) {
        monitor-enter(this);
        ny r4 = pvs(r2, r3, false);     // Catch: Throwable -> L7
        monitor-exit(this);
        return r4;
    L7:
        th = move-exception;
        throw th;
    }

    void icD(OT.pvs r1) {
        if (this.vG != null) goto L6;
        return;
    L6:
        throw null;
    }

    @MainThread
    final synchronized ny pvs(String r2, icD r3) throws rCZ.pvs {
        monitor-enter(this);
        ny r4 = pvs(r2, r3, true);     // Catch: Throwable -> L7
        monitor-exit(this);
        return r4;
    L7:
        th = move-exception;
        throw th;
    }

    @MainThread
    final synchronized ny pvs(boolean r8, String r9, icD r10) throws rCZ.pvs {
        monitor-enter(this);
        Uri r0 = Uri.parse(r9);     // Catch: Throwable -> L37
        String r1 = r0.getHost();     // Catch: Throwable -> L37
        if (r1 != null) goto L9;
        monitor-exit(this);
        return null;
    L9:
        if (this.icD.contains(r10.pvs()) == false) goto L11;
        ny r3 = ny.pvs;     // Catch: Throwable -> L37
    L12:
        Iterator<String> r4 = this.pvs.iterator();     // Catch: Throwable -> L37
    L14:
        if (r4.hasNext() == false) goto L20;
        String r5 = r4.next();     // Catch: Throwable -> L37
        if (r0.getHost().equals(r5) == true) goto L19;
        if (r1.endsWith(".".concat(String.valueOf(r5))) == false) goto L14;
    L19:
        r3 = ny.vG;     // Catch: Throwable -> L37
    L20:
        if (r3 != null) goto L30;
        qh.pvs r2 = this.NB;     // Catch: Throwable -> L37
        if (r2 == null) goto L30;
        if (r2.pvs(r9) == false) goto L30;
        if (this.NB.pvs(r9, r10.pvs()) == false) goto L29;
        monitor-exit(this);
        return null;
    L29:
        r3 = ny.vG;     // Catch: Throwable -> L37
    L30:
        if (r8 == false) goto L32;
        ny r11 = pvs(r9, r10);     // Catch: Throwable -> L37
    L33:
        monitor-exit(this);
        if (r11 == null) goto L36;
        return r11;
    L36:
        return r3;
    L32:
        r11 = icD(r9, r10);     // Catch: Throwable -> L37
        goto L33
    L11:
        r3 = null;
    L37:
        th = move-exception;
        throw th;
    }

    void pvs(OT.pvs r1) {
        if (this.vG != null) goto L6;
        return;
    L6:
        throw null;
    }

    void pvs(qh.pvs r1) {
        this.NB = r1;
    }
}
