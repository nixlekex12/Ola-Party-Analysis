package com.bytedance.sdk.component.adexpress.dynamic.animation.pvs;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public class vG {
    private static volatile vG pvs;

    private vG() {
    }

    public static vG pvs() {
        if (pvs != null) goto L15;
        monitor-enter(vG.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (pvs != null) goto L9;
        pvs = new vG();     // Catch: Throwable -> L11
    L9:
        monitor-exit(vG.class);     // Catch: Throwable -> L11
    L15:
        return pvs;
    }

    public Jd pvs(View r4, com.bytedance.sdk.component.adexpress.dynamic.vG.pvs r5) {
        if (r5 != null) goto L6;
        return null;
    L6:
        if (r4.getParent() == null) goto L9;
        ((ViewGroup) r4.getParent()).setClipChildren(false);
    L9:
        if (r4.getParent().getParent() == null) goto L12;
        ((ViewGroup) r4.getParent().getParent()).setClipChildren(false);
    L12:
        if ("scale".equals(r5.Mxy()) == false) goto L16;
        return new qh(r4, r5);
    L16:
        if ("translate".equals(r5.Mxy()) == false) goto L20;
        return new bNS(r4, r5);
    L20:
        if ("ripple".equals(r5.Mxy()) == false) goto L24;
        return new so(r4, r5);
    L24:
        if ("marquee".equals(r5.Mxy()) == false) goto L28;
        return new yiw(r4, r5);
    L28:
        if ("waggle".equals(r5.Mxy()) == false) goto L32;
        return new mnm(r4, r5);
    L32:
        if ("shine".equals(r5.Mxy()) == false) goto L36;
        return new kj(r4, r5);
    L36:
        if ("swing".equals(r5.Mxy()) == false) goto L40;
        return new IP(r4, r5);
    L40:
        if ("fade".equals(r5.Mxy()) == false) goto L44;
        return new pvs(r4, r5);
    L44:
        if ("rubIn".equals(r5.Mxy()) == false) goto L48;
        return new Wyp(r4, r5);
    L48:
        if ("rotate".equals(r5.Mxy()) == false) goto L52;
        return new Mxy(r4, r5);
    L52:
        if ("cutIn".equals(r5.Mxy()) == false) goto L56;
        return new sUS(r4, r5);
    L56:
        if ("stretch".equals(r5.Mxy()) == false) goto L60;
        return new Ju(r4, r5);
    L60:
        if ("bounce".equals(r5.Mxy()) == true) goto L62;
        return null;
    L62:
        return new NB(r4, r5);
    }
}
