package com.yy.appbase.service;

import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public interface f0 extends com.hgrouter.service.b {

    public static final class a {
        public static /* synthetic */ void a(f0 r0, long r1, com.yy.appbase.service.callback.j r3, int r4, Object r5) {
            if (r5 != null) goto L9;
            if ((r4 & 2) == 0) goto L6;
            r3 = null;
        L6:
            r0.DN(r1, r3);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: requestAgeLevel");
        }
    }

    void DN(long r1, @Nullable com.yy.appbase.service.callback.j r3);

    void GJ(@Nullable com.yy.appbase.service.callback.j r1);

    int aC(long r1);
}
