package com.yy.hiyo.pk.video.business.invite.ui;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public interface c {

    public static final class a {
        public static void a(@NotNull c r0) {
        }

        public static void b(@NotNull c r0, boolean r1) {
        }

        public static /* synthetic */ void c(c r0, boolean r1, int r2, Object r3) {
            if (r3 != null) goto L9;
            if ((r2 & 1) == 0) goto L6;
            r1 = false;
        L6:
            r0.M(r1);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onClickPkAwardInfo");
        }

        public static void d(@NotNull c r0) {
        }
    }

    void M(boolean r1);

    void g();

    void x();
}
