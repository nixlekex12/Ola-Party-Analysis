package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.protocol.AdPlacementType;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.0t, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public /* synthetic */ class C29480t {
    public static final /* synthetic */ int[] A00 = null;

    static {
        int[] r2 = new int[AdPlacementType.values().length];
        A00 = r2;
        r2[AdPlacementType.BANNER.ordinal()] = 1;     // Catch: NoSuchFieldError -> L9
    L14:
        A00[AdPlacementType.INTERSTITIAL.ordinal()] = 2;     // Catch: NoSuchFieldError -> L10
    L18:
        A00[AdPlacementType.NATIVE.ordinal()] = 3;     // Catch: NoSuchFieldError -> L11
    L22:
        A00[AdPlacementType.NATIVE_BANNER.ordinal()] = 4;     // Catch: NoSuchFieldError -> L12
    L16:
        A00[AdPlacementType.REWARDED_VIDEO.ordinal()] = 5;     // Catch: NoSuchFieldError -> L13
        return;
    }
}
