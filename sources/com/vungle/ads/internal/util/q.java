package com.vungle.ads.internal.util;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class q {

    @NotNull
    public static final q INSTANCE = null;

    static {
        INSTANCE = new q();
    }

    private q() {
    }

    public static /* synthetic */ boolean isInRange$default(q r0, float r1, float r2, float r3, int r4, Object r5) {
        if ((r4 & 4) == 0) goto L6;
        r3 = Float.MAX_VALUE;
    L6:
        return r0.isInRange(r1, r2, r3);
    }

    public static /* synthetic */ boolean isInRange$default(q r0, int r1, int r2, int r3, int r4, Object r5) {
        if ((r4 & 4) == 0) goto L6;
        r3 = Integer.MAX_VALUE;
    L6:
        return r0.isInRange(r1, r2, r3);
    }

    public final boolean isInRange(float r2, float r3, float r4) {
        if (r3 <= r2) goto L5;
        return false;
    L5:
        if (r2 > r4) goto L9;
        return true;
    L9:
        return false;
    }

    public final boolean isInRange(int r2, int r3, int r4) {
        if (r3 > r2) goto L7;
        if (r2 > r4) goto L8;
        return true;
    L8:
        return false;
    L7:
        return false;
    }
}
