package com.yy.hiyo.linkmic.business.invitepanel;

import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public interface b {

    public static final class a {
        public static /* synthetic */ void a(b r0, long r1, boolean r3, int r4, Object r5) {
            if (r5 != null) goto L9;
            if ((r4 & 2) == 0) goto L6;
            r3 = true;
        L6:
            r0.d(r1, r3);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onDelClick");
        }
    }

    void a(@Nullable com.yy.hiyo.linkmic.data.entity.f r1);

    void b(@Nullable com.yy.hiyo.linkmic.data.entity.f r1);

    void d(long r1, boolean r3);

    void e(@Nullable com.yy.hiyo.linkmic.data.entity.f r1);
}
