package com.yy.hiyo.channel.module.recommend.base;

import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public interface k {

    public static final class a {
        public static /* synthetic */ void a(k r1, int r2, String r3, String r4, boolean r5, int r6, Object r7) {
            if (r7 != null) goto L15;
            if ((r6 & 2) == 0) goto L7;
            r3 = "";
        L7:
            if ((r6 & 4) == 0) goto L10;
            r4 = "";
        L10:
            if ((r6 & 8) == 0) goto L12;
            r5 = false;
        L12:
            r1.a(r2, r3, r4, r5);
            return;
        L15:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startRoom");
        }
    }

    void a(int r1, @Nullable String r2, @Nullable String r3, boolean r4);
}
