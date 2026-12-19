package com.applovin.impl;

import android.net.Uri;
import com.applovin.impl.sdk.utils.StringUtils;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class eq {
    private int a;
    private int b;
    private Uri c;
    private jq d;
    private final Set e;
    private final Map f;

    private eq() {
        this.e = new HashSet();
        this.f = new HashMap();
    }

    public static eq a(fs r3, eq r4, fq r5, com.applovin.impl.sdk.k r6) {
        if (r3 == null) goto L33;
        if (r6 == null) goto L31;
        if (r4 != null) goto L8;
        r4 = new eq();     // Catch: Throwable -> L24
    L24:
        th = move-exception;
        r6.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L28;
        r6.L().a("VastCompanionAd", "Error occurred while initializing", th);
    L28:
        r6.B().a("VastCompanionAd", th);
        return null;
    L8:
        if (r4.a == 0) goto L10;
    L15:
        r4.d = jq.a(r3, r4.d, r6);     // Catch: Throwable -> L24
        if (r4.c != null) goto L22;
        fs r0 = r3.c("CompanionClickThrough");     // Catch: Throwable -> L24
        if (r0 == null) goto L22;
        String r1 = r0.d();     // Catch: Throwable -> L24
        if (StringUtils.isValidString(r1) == false) goto L22;
        r4.c = Uri.parse(r1);     // Catch: Throwable -> L24
    L22:
        nq.a(r3.a("CompanionClickTracking"), r4.e, r5, r6);     // Catch: Throwable -> L24
        nq.a(r3, r4.f, r5, r6);     // Catch: Throwable -> L24
        return r4;
    L10:
        if (r4.b != 0) goto L15;
        int r2 = StringUtils.parseInt((String) r3.a().get("width"));     // Catch: Throwable -> L24
        int r7 = StringUtils.parseInt((String) r3.a().get("height"));     // Catch: Throwable -> L24
        if (r2 <= 0) goto L15;
        if (r7 <= 0) goto L15;
        r4.a = r2;     // Catch: Throwable -> L24
        r4.b = r7;     // Catch: Throwable -> L24
        goto L15
    L31:
        throw new IllegalArgumentException("No sdk specified.");
    L33:
        throw new IllegalArgumentException("No node specified.");
    }

    public Set a() {
        return this.e;
    }

    public Uri b() {
        return this.c;
    }

    public Map c() {
        return this.f;
    }

    public jq d() {
        return this.d;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof eq) == true) goto L8;
        return false;
    L8:
        eq r6 = (eq) r5;
        if (this.a == r6.a) goto L12;
        return false;
    L12:
        if (this.b == r6.b) goto L14;
        return false;
    L14:
        Uri r1 = this.c;
        if (r1 == null) goto L20;
        if (r1.equals(r6.c) == false) goto L21;
    L22:
        jq r2 = this.d;
        if (r2 == null) goto L28;
        if (r2.equals(r6.d) == false) goto L29;
    L30:
        Set r3 = this.e;
        if (r3 == null) goto L36;
        if (r3.equals(r6.e) == false) goto L37;
    L38:
        Map r4 = this.f;
        Map r7 = r6.f;
        if (r4 != null) goto L45;
        if (r7 == null) goto L46;
        return false;
    L46:
        return true;
    L45:
        return r4.equals(r7);
    L37:
        return false;
    L36:
        if (r6.e == null) goto L38;
    L29:
        return false;
    L28:
        if (r6.d == null) goto L30;
    L21:
        return false;
    L20:
        if (r6.c == null) goto L22;
        goto L21
    }

    public int hashCode() {
        int r0 = ((this.a * 31) + this.b) * 31;
        Uri r1 = this.c;
        int r2 = 0;
        if (r1 == null) goto L5;
        int r3 = r1.hashCode();
    L6:
        int r4 = (r0 + r3) * 31;
        jq r5 = this.d;
        if (r5 == null) goto L9;
        int r6 = r5.hashCode();
    L10:
        int r7 = (r4 + r6) * 31;
        Set r8 = this.e;
        if (r8 == null) goto L13;
        int r9 = r8.hashCode();
    L14:
        int r10 = (r7 + r9) * 31;
        Map r11 = this.f;
        if (r11 == null) goto L18;
        r2 = r11.hashCode();
    L18:
        return r10 + r2;
    L13:
        r9 = 0;
        goto L14
    L9:
        r6 = 0;
        goto L10
    L5:
        r3 = 0;
        goto L6
    }

    public String toString() {
        return "VastCompanionAd{width=" + this.a + ", height=" + this.b + ", destinationUri=" + this.c + ", nonVideoResource=" + this.d + ", clickTrackers=" + this.e + ", eventTrackers=" + this.f + '}';
    }
}
