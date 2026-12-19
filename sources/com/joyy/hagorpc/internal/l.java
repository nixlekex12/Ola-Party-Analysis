package com.joyy.hagorpc.internal;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public interface l {

    @Metadata
    public static final class a {
        public static /* synthetic */ void a(l r0, long r1, int r3, Object r4) {
            if (r4 != null) goto L9;
            if ((r3 & 1) == 0) goto L6;
            r1 = 0;
        L6:
            r0.a(r1);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: execute");
        }
    }

    void a(long r1);

    void cancel();
}
