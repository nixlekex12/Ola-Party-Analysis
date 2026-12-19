package com.yy.hago.cronet;

import androidx.annotation.Nullable;
import java.util.Collection;
import org.chromium.net.CronetException;
import org.chromium.net.e0;
import org.chromium.net.impl.RequestFinishedInfoImpl;
import org.chromium.net.x;

/* JADX INFO: loaded from: classes5.dex */
public class p extends RequestFinishedInfoImpl {
    private final int h;

    public p(String r1, Collection<Object> r2, x.b r3, int r4, @Nullable e0 r5, @Nullable CronetException r6, Object r7, int r8) {
        super(r1, r2, r3, r4, r5, r6, r7);
        this.h = r8;
    }

    public int h() {
        return this.h;
    }
}
