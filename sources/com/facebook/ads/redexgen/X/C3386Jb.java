package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import com.facebook.ads.internal.protocol.AdErrorType;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Jb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3386Jb {
    public final AdErrorType A00;
    public final String A01;

    public C3386Jb(int r2, String r3) {
        this(AdErrorType.adErrorTypeFromCode(r2), r3);
    }

    public C3386Jb(AdErrorType r2, String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L5;
        r3 = r2.getDefaultErrorMessage();
    L5:
        this.A00 = r2;
        this.A01 = r3;
    }

    public static C3386Jb A00(AdErrorType r2) {
        return new C3386Jb(r2, null);
    }

    public static C3386Jb A01(AdErrorType r1, String r2) {
        return new C3386Jb(r1, r2);
    }

    public static C3386Jb A02(C3387Jc r3) {
        return new C3386Jb(r3.A00(), r3.A01());
    }

    public final AdErrorType A03() {
        return this.A00;
    }

    public final String A04() {
        return this.A01;
    }
}
