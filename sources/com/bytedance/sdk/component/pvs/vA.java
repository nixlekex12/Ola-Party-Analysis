package com.bytedance.sdk.component.pvs;

import android.webkit.WebView;
import com.bytedance.component.sdk.annotation.UiThread;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class vA {
    static OT pvs;
    private final Wyp Jd;
    private final List<IP> NB;
    private final pvs icD;
    private volatile boolean sUS;
    private final WebView vG;

    vA(Wyp r4) {
        ArrayList r0 = new ArrayList();
        this.NB = r0;
        this.sUS = false;
        this.Jd = r4;
        if (r4.so == false) goto L9;
        if (pvs == null) goto L9;
        throw null;
    L9:
        if (r4.pvs == null) goto L13;
        pvs r1 = r4.icD;
        if (r1 != null) goto L14;
        r1 = new dyT();
    L14:
        this.icD = r1;
        this.icD.pvs(r4, null);
        this.vG = r4.pvs;
        r0.add(r4.Wyp);
        ZhG.pvs(r4.yiw);
        return;
    L13:
        r1 = r4.icD;
        goto L14
    }

    private void icD() {
        if (this.sUS == false) goto L6;
        Mxy.pvs(new IllegalStateException("JsBridge2 is already released!!!"));
        return;
    }

    public static Wyp pvs(WebView r1) {
        return new Wyp(r1);
    }

    public vA pvs(String r2, Jd.icD r3) {
        return pvs(r2, null, r3);
    }

    public vA pvs(String r2, NB<?, ?> r3) {
        return pvs(r2, null, r3);
    }

    @UiThread
    public vA pvs(String r1, String r2, Jd.icD r3) {
        icD();
        this.icD.yiw.pvs(r1, r3);
        return this;
    }

    @UiThread
    public vA pvs(String r1, String r2, NB<?, ?> r3) {
        icD();
        this.icD.yiw.pvs(r1, r3);
        return this;
    }

    public void pvs() {
        if (this.sUS == false) goto L5;
        return;
    L5:
        this.icD.icD();
        this.sUS = true;
        Iterator<IP> r0 = this.NB.iterator();
    L7:
        if (r0.hasNext() == false) goto L9;
        r0.next();
        goto L7
    }
}
