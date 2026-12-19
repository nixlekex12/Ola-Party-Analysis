package com.yy.hiyo.bbs.bussiness.post;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public interface b {

    public static final class a {
        public static void a(@NotNull b r0, @NotNull String r1) {
            Intrinsics.checkNotNullParameter(r1, "postId");
        }

        public static void b(@NotNull b r0, boolean r1, int r2, @Nullable Integer r3) {
        }
    }

    void a(@NotNull String r1);

    void b(boolean r1, @Nullable Integer r2);

    void c(boolean r1, int r2, @Nullable Integer r3);
}
