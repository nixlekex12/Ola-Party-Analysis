package com.yy.hiyo.newhome.v5.dialog;

import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public interface c extends com.hgrouter.service.b {

    public static final class a {
        public static /* synthetic */ void a(c r0, b r1, boolean r2, int r3, Object r4) {
            if (r4 != null) goto L9;
            if ((r3 & 2) == 0) goto L6;
            r2 = true;
        L6:
            r0.eb(r1, r2);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: close");
        }
    }

    void eb(@Nullable b r1, boolean r2);

    void xA(@Nullable b r1);
}
