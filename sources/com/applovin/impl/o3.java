package com.applovin.impl;

import com.applovin.exoplayer2.common.base.Preconditions;
import java.util.Collection;

/* JADX INFO: loaded from: classes.dex */
public abstract class o3 {
    static StringBuilder a(int r5) {
        n3.a(r5, "size");
        return new StringBuilder((int) Math.min(((long) r5) * 8, 1073741824));
    }

    static boolean a(Collection r0, Object r1) {
        Preconditions.checkNotNull(r0);
        return r0.contains(r1);
    L5:
        return false;
    }
}
