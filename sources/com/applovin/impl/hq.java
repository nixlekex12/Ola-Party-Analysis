package com.applovin.impl;

import android.content.Context;
import android.net.Uri;
import android.webkit.URLUtil;
import android.widget.ImageView;
import com.applovin.impl.sdk.utils.ImageViewUtils;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class hq {
    public final Set a;
    public final Set b;
    private Uri c;
    private Uri d;
    private int e;
    private int f;

    public hq() {
        this.a = new HashSet();
        this.b = new HashSet();
    }

    public static ImageView a(Uri r1, Context r2, com.applovin.impl.sdk.k r3) {
        ImageView r0 = new ImageView(r2);
        r0.setScaleType(ImageView.ScaleType.FIT_XY);
        r0.setClickable(true);
        r0.setVisibility(8);
        ImageViewUtils.setImageUri(r0, r1, r3);
        return r0;
    }

    public static hq a(fs r5, com.applovin.impl.sdk.k r6) {
        if (r5 == null) goto L43;
        if (r6 == null) goto L41;
        fs r0 = r5.c("StaticResource");
        if (r0 != null) goto L7;
    L35:
        r6.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L44;
        r6.L().b("VastIndustryIcon", "Unable to create industry icon.  No valid image URL found.");
        return null;
    L44:
        return null;
    L7:
        if (URLUtil.isValidUrl(r0.d()) == false) goto L35;
        hq r1 = new hq();
        r1.c = Uri.parse(r0.d());
        fs r2 = r5.b("IconClickThrough");
        if (r2 != null) goto L12;
    L14:
        String r3 = (String) r5.a().get("width");
        int r4 = 0;
        if (r3 != null) goto L17;
    L19:
        int r7 = 0;
    L20:
        String r8 = (String) r5.a().get("height");
        if (r8 != null) goto L23;
    L25:
        int r9 = ((Integer) r6.a(oj.W4)).intValue();
        if (r7 <= 0) goto L32;
        if (r4 <= 0) goto L32;
        double r10 = r7 / r4;
        int r11 = Math.min(Math.max(r7, r4), r9);
        if (r7 < r4) goto L31;
        r1.e = r11;
        r1.f = (int) (((double) r11) / r10);
    L34:
        return r1;
    L31:
        r1.f = r11;
        r9 = (int) (((double) r11) * r10);
    L33:
        r1.e = r9;
    L32:
        r1.f = r9;
        goto L33
    L23:
        if (Integer.parseInt(r8) <= 0) goto L25;
        r4 = Integer.parseInt(r8);
        goto L25
    L17:
        if (Integer.parseInt(r3) <= 0) goto L19;
        r7 = Integer.parseInt(r3);
        goto L20
    L12:
        if (URLUtil.isValidUrl(r2.d()) == false) goto L14;
        r1.d = Uri.parse(r2.d());
        goto L14
    L41:
        throw new IllegalArgumentException("No sdk specified.");
    L43:
        throw new IllegalArgumentException("No node specified.");
    }

    public Set a() {
        return this.a;
    }

    public Uri b() {
        return this.d;
    }

    public int c() {
        return this.f;
    }

    public Uri d() {
        return this.c;
    }

    public Set e() {
        return this.b;
    }

    public int f() {
        return this.e;
    }

    public String toString() {
        return "VastIndustryIcon{imageUri='" + d() + "', clickUri='" + b() + "', width=" + f() + ", height=" + c() + "}";
    }
}
