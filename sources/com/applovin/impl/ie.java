package com.applovin.impl;

import com.applovin.mediation.MaxAdFormat;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class ie extends be {
    protected ie(int r1, Map r2, JSONObject r3, JSONObject r4, com.applovin.impl.mediation.g r5, com.applovin.impl.sdk.k r6) {
        super(r1, r2, r3, r4, r5, r6);
    }

    public float c0() {
        return b("viewability_min_alpha", ((Float) this.a.a(oj.Q1)).floatValue() / 100.0f);
    }

    public int d0() {
        return a("viewability_min_pixels", -1);
    }

    public int e0() {
        MaxAdFormat r0 = getFormat();
        if (r0 != MaxAdFormat.BANNER) goto L6;
        oj r1 = oj.J1;
    L15:
        if (r1 != null) goto L17;
        return 0;
    L17:
        return a("viewability_min_height", ((Integer) this.a.a(r1)).intValue());
    L6:
        if (r0 != MaxAdFormat.MREC) goto L9;
        r1 = oj.L1;
        goto L15
    L9:
        if (r0 != MaxAdFormat.LEADER) goto L12;
        r1 = oj.N1;
        goto L15
    L12:
        if (r0 != MaxAdFormat.NATIVE) goto L14;
        r1 = oj.P1;
        goto L15
    L14:
        r1 = null;
        goto L15
    }

    public float f0() {
        return b("viewability_min_percentage_dp", -1.0f);
    }

    public float g0() {
        return b("viewability_min_percentage_pixels", -1.0f);
    }

    public long h0() {
        return a("viewability_timer_min_visible_ms", ((Long) this.a.a(oj.R1)).longValue());
    }

    public int i0() {
        MaxAdFormat r0 = getFormat();
        if (r0 != MaxAdFormat.BANNER) goto L6;
        oj r1 = oj.I1;
    L15:
        if (r1 != null) goto L17;
        return 0;
    L17:
        return a("viewability_min_width", ((Integer) this.a.a(r1)).intValue());
    L6:
        if (r0 != MaxAdFormat.MREC) goto L9;
        r1 = oj.K1;
        goto L15
    L9:
        if (r0 != MaxAdFormat.LEADER) goto L12;
        r1 = oj.M1;
        goto L15
    L12:
        if (r0 != MaxAdFormat.NATIVE) goto L14;
        r1 = oj.O1;
        goto L15
    L14:
        r1 = null;
        goto L15
    }

    public boolean j0() {
        if (d0() < 0) goto L5;
    L10:
        return true;
    L5:
        if (f0() >= 0.0f) goto L10;
        if (g0() >= 0.0f) goto L10;
        return false;
    }
}
