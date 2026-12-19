package com.bytedance.sdk.component.pvs;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.WebView;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class Wyp {
    boolean IP;
    so Jd;
    final Set<String> Ju;
    Ju Mxy;
    Context NB;
    IP Wyp;
    boolean bNS;
    pvs icD;
    final Set<String> kj;
    qh.pvs mnm;
    WebView pvs;
    String qh;
    boolean sUS;
    boolean so;
    String vG;
    boolean yiw;

    Wyp() {
        this.vG = "IESJSBridge";
        this.qh = "host";
        this.kj = new LinkedHashSet();
        this.Ju = new LinkedHashSet();
    }

    Wyp(WebView r2) {
        this.vG = "IESJSBridge";
        this.qh = "host";
        this.kj = new LinkedHashSet();
        this.Ju = new LinkedHashSet();
        this.pvs = r2;
    }

    private void vG() {
        if (this.pvs != null) goto L9;
        if (this.IP == true) goto L9;
        if (this.icD != null) goto L9;
    L16:
        throw new IllegalArgumentException("Requested arguments aren't set properly when building JsBridge.");
    L9:
        if (TextUtils.isEmpty(this.vG) == false) goto L13;
        if (this.pvs != null) goto L16;
    L13:
        if (this.Jd == null) goto L16;
    }

    public Wyp icD(boolean r1) {
        this.yiw = r1;
        return this;
    }

    public vA icD() {
        vG();
        return new vA(this);
    }

    public Wyp pvs() {
        this.bNS = true;
        return this;
    }

    public Wyp pvs(kj r1) {
        this.Jd = so.pvs(r1);
        return this;
    }

    public Wyp pvs(pvs r1) {
        this.icD = r1;
        return this;
    }

    public Wyp pvs(String r1) {
        this.vG = r1;
        return this;
    }

    public Wyp pvs(boolean r1) {
        this.sUS = r1;
        return this;
    }
}
