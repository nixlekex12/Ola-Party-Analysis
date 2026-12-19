package com.applovin.impl;

import com.applovin.mediation.MaxAdFormat;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ce extends ie {
    public ce(int r8, Map r9, JSONObject r10, JSONObject r11, com.applovin.impl.sdk.k r12) {
        super(r8, r9, r10, r11, null, r12);
    }

    private ce(ce r8, com.applovin.impl.mediation.g r9) {
        super(r8.I(), r8.i(), r8.a(), r8.g(), r9, r8.a);
    }

    @Override // com.applovin.impl.be
    public be a(com.applovin.impl.mediation.g r2) {
        return new ce(this, r2);
    }

    public long k0() {
        long r1 = a("ad_refresh_ms", -1);
        if (r1 < 0) goto L6;
        return r1;
    L6:
        return b("ad_refresh_ms", ((Long) this.a.a(qe.S6)).longValue());
    }

    public long l0() {
        return zp.d(a("bg_color", null));
    }

    public int m0() {
        int r0 = a("ad_view_height", -2);
        if (r0 != (-2)) goto L10;
        MaxAdFormat r1 = getFormat();
        if (r1.isAdViewAd() == false) goto L9;
        return r1.getSize().getHeight();
    L9:
        throw new IllegalStateException("Invalid ad format");
    L10:
        return r0;
    }

    public long n0() {
        return a("viewability_imp_delay_ms", ((Long) this.a.a(oj.H1)).longValue());
    }

    public int o0() {
        int r0 = a("ad_view_width", -2);
        if (r0 != (-2)) goto L10;
        MaxAdFormat r1 = getFormat();
        if (r1.isAdViewAd() == false) goto L9;
        return r1.getSize().getWidth();
    L9:
        throw new IllegalStateException("Invalid ad format");
    L10:
        return r0;
    }

    public boolean p0() {
        if (k0() < 0) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean q0() {
        return a("proe", (Boolean) this.a.a(qe.t7)).booleanValue();
    }
}
