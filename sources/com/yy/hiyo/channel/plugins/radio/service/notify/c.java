package com.yy.hiyo.channel.plugins.radio.service.notify;

import kotlin.jvm.internal.Intrinsics;
import net.ihago.channel.srv.carousel.ShowStartNotify;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public interface c {

    public static final class a {
        public static /* synthetic */ void a(c r0, String r1, long r2, int r4, Object r5) {
            if (r5 != null) goto L9;
            if ((r4 & 2) == 0) goto L6;
            r2 = 0;
        L6:
            r0.ze(r1, r2);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: autoChangeRoom");
        }

        public static void b(@NotNull c r0, @NotNull ShowStartNotify r1, @Nullable String r2) {
            Intrinsics.checkNotNullParameter(r1, "notify");
        }
    }

    void bd(long r1);

    void ea(@NotNull ShowStartNotify r1, @Nullable String r2);

    void p4(long r1);

    void ze(@NotNull String r1, long r2);
}
