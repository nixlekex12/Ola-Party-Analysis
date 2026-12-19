package com.yy.hiyo.channel.plugins.audiopk.invite.data;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public interface e {

    public static final class a {
        public static void a(@NotNull e r0, @NotNull String r1, long r2, int r4) {
            Intrinsics.checkNotNullParameter(r1, "cid");
        }
    }

    void Cb(@NotNull String r1, long r2, int r4);

    void Jc(@NotNull String r1);

    void W9(@NotNull String r1, long r2, int r4);

    boolean ua(int r1);

    void ub(@NotNull String r1);

    void v8(@NotNull String r1);
}
