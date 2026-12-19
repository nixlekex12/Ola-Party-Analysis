package com.yy.hiyo.channel.component.bottombar;

import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public interface e extends com.yy.hiyo.mvp.base.e {

    public static final class a {
        public static void a(@NotNull e r0, int r1, boolean r2) {
        }

        public static void b(@NotNull e r0, int r1) {
        }

        public static /* synthetic */ void c(e r0, long r1, int r3, Object r4) {
            if (r4 != null) goto L9;
            if ((r3 & 1) == 0) goto L6;
            r1 = -1;
        L6:
            r0.Y8(r1);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showExpressDialog");
        }

        public static /* synthetic */ void d(e r7, String r8, boolean r9, String r10, long r11, BaseImMsg r13, int r14, Object r15) {
            if (r15 != null) goto L9;
            if ((r14 & 16) == 0) goto L6;
            r13 = null;
        L6:
            r7.H9(r8, r9, r10, r11, r13);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showInputDialog");
        }
    }

    void H9(@Nullable String r1, boolean r2, @Nullable String r3, long r4, @Nullable BaseImMsg r6);

    void Y8(long r1);
}
