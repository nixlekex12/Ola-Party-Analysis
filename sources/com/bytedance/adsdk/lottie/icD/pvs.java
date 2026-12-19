package com.bytedance.adsdk.lottie.icD;

import android.content.res.AssetManager;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.bytedance.adsdk.lottie.vG;
import com.bytedance.adsdk.lottie.vG.yiw;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class pvs {
    private final AssetManager Jd;
    private vG NB;
    private final Map<yiw<String>, Typeface> icD;
    private final yiw<String> pvs;
    private String sUS;
    private final Map<String, Typeface> vG;

    public pvs(Drawable.Callback r2, vG r3) {
        this.pvs = new yiw();
        this.icD = new HashMap();
        this.vG = new HashMap();
        this.sUS = ".ttf";
        this.NB = r3;
        if ((r2 instanceof View) == true) goto L7;
        AssetManager r4 = null;
    L5:
        this.Jd = r4;
        return;
    L7:
        r4 = ((View) r2).getContext().getAssets();
        goto L5
    }

    private Typeface icD(com.bytedance.adsdk.lottie.vG.vG r6) {
        String r0 = r6.pvs();
        Typeface r1 = this.vG.get(r0);
        if (r1 == null) goto L5;
        return r1;
    L5:
        Typeface r2 = null;
        String r3 = r6.vG();
        String r4 = r6.icD();
        vG r5 = this.NB;
        if (r5 == null) goto L10;
        r2 = r5.pvs(r0, r3, r4);
        if (r2 != null) goto L10;
        r2 = this.NB.pvs(r0);
    L10:
        vG r7 = this.NB;
        if (r7 == null) goto L21;
        if (r2 != null) goto L21;
        String r8 = r7.icD(r0, r3, r4);
        if (r8 != null) goto L16;
        r8 = this.NB.icD(r0);
    L16:
        if (r8 == null) goto L21;
        r2 = Typeface.createFromAsset(this.Jd, r8);     // Catch: Throwable -> L19
    L19:
        r2 = Typeface.DEFAULT;
    L21:
        if (r6.Jd() != null) goto L23;
        if (r2 == null) goto L33;
    L29:
        this.vG.put(r0, r2);
        return r2;
    L33:
        r2 = Typeface.createFromAsset(this.Jd, "fonts/" + r0 + this.sUS);     // Catch: Throwable -> L28
    L28:
        r2 = Typeface.DEFAULT;
        goto L29
    L23:
        return r6.Jd();
    }

    private Typeface pvs(Typeface r3, String r4) {
        boolean r0 = r4.contains("Italic");
        boolean r5 = r4.contains("Bold");
        if (r0 == false) goto L6;
        if (r5 == false) goto L6;
        int r6 = 3;
    L12:
        if (r3.getStyle() != r6) goto L15;
        return r3;
    L15:
        return Typeface.create(r3, r6);
    L6:
        if (r0 == false) goto L8;
        r6 = 2;
        goto L12
    L8:
        if (r5 == false) goto L10;
        r6 = 1;
        goto L12
    L10:
        r6 = 0;
        goto L12
    }

    public Typeface pvs(com.bytedance.adsdk.lottie.vG.vG r4) {
        this.pvs.pvs(r4.pvs(), r4.vG());
        Typeface r0 = this.icD.get(this.pvs);
        if (r0 == null) goto L5;
        return r0;
    L5:
        Typeface r5 = pvs(icD(r4), r4.vG());
        this.icD.put(this.pvs, r5);
        return r5;
    }

    public void pvs(vG r1) {
        this.NB = r1;
    }

    public void pvs(String r1) {
        this.sUS = r1;
    }
}
