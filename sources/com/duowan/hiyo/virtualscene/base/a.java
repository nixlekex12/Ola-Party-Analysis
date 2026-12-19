package com.duowan.hiyo.virtualscene.base;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public interface a {

    /* JADX INFO: renamed from: com.duowan.hiyo.virtualscene.base.a$a, reason: collision with other inner class name */
    public static final class C0283a {
        public static /* synthetic */ void a(a r6, int r7, String r8, String r9, com.duowan.hiyo.virtualscene.c r10, String r11, int r12, Object r13) {
            if (r13 != null) goto L12;
            if ((r12 & 4) == 0) goto L6;
            r9 = "";
        L6:
            String r3 = r9;
            if ((r12 & 8) == 0) goto L9;
            r10 = null;
        L9:
            r6.a(r7, r8, r3, r10, r11);
            return;
        L12:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onStartResult");
        }
    }

    void a(int r1, @NotNull String r2, @NotNull String r3, @Nullable com.duowan.hiyo.virtualscene.c r4, @NotNull String r5);
}
