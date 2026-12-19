package com.facebook.ads.redexgen.X;

import com.facebook.ads.VideoStartReason;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Lj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public /* synthetic */ class C3442Lj {
    public static final /* synthetic */ int[] A00 = null;

    static {
        int[] r2 = new int[VideoStartReason.values().length];
        A00 = r2;
        r2[VideoStartReason.AUTO_STARTED.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
    L10:
        A00[VideoStartReason.NOT_STARTED.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
    L12:
        A00[VideoStartReason.USER_STARTED.ordinal()] = 3;     // Catch: NoSuchFieldError -> L9
        return;
    }
}
