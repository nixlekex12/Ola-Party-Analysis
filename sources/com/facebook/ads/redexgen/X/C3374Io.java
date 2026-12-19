package com.facebook.ads.redexgen.X;

import android.view.View;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Io, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3374Io {
    public final View A00;
    public final C3779Ym A01;
    public final J2 A02;
    public final String A03;
    public final HashMap<String, String> A04;
    public final boolean A05;
    public final boolean A06;

    public C3374Io(C3779Ym r2, View r3, String r4, boolean r5, boolean r6) {
        this.A03 = r4;
        this.A01 = r2;
        this.A02 = r2.A09();
        this.A00 = r3;
        this.A05 = r6;
        this.A04 = new HashMap();
        this.A06 = r5;
    }

    public final View A00() {
        return this.A00;
    }

    public final C3779Ym A01() {
        return this.A01;
    }

    public final J2 A02() {
        return this.A02;
    }

    public final String A03() {
        return this.A03;
    }

    public final Map<String, String> A04() {
        return Collections.unmodifiableMap(this.A04);
    }

    public final boolean A05() {
        return this.A05;
    }

    public final boolean A06() {
        return this.A06;
    }
}
