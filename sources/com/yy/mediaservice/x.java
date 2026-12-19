package com.yy.mediaservice;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public interface x extends com.hgrouter.service.b {

    public static final class a {
        public static /* synthetic */ com.yy.mediaservice.room.a a(x r0, String r1, boolean r2, int r3, Object r4) {
            if (r4 != null) goto L9;
            if ((r3 & 2) == 0) goto L7;
            r2 = false;
        L7:
            return r0.SE(r1, r2);
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getMediaRoom");
        }

        public static /* synthetic */ c0 b(x r0, String r1, boolean r2, int r3, Object r4) {
            if (r4 != null) goto L9;
            if ((r3 & 2) == 0) goto L7;
            r2 = true;
        L7:
            return r0.Y8(r1, r2);
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getPreLoader");
        }
    }

    @Nullable
    com.yy.mediaservice.room.a Ji();

    @Nullable
    com.yy.mediaservice.room.a SE(@NotNull String r1, boolean r2);

    @NotNull
    g Vw(@NotNull String r1);

    @Nullable
    c0 Y8(@NotNull String r1, boolean r2);

    @NotNull
    u cv();
}
