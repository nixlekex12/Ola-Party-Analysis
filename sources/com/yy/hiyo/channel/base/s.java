package com.yy.hiyo.channel.base;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public interface s {

    public static final class a {
        @Nullable
        public static String a(@NotNull s r0) {
            return "";
        }

        @Nullable
        public static com.yy.hiyo.wallet.base.action.c b(@NotNull s r1) {
            return new com.yy.hiyo.wallet.base.action.c(-1);
        }

        public static boolean c(@NotNull s r0) {
            return false;
        }
    }

    boolean C8();

    int getLocation();

    @Nullable
    String getRoomId();

    @Nullable
    com.yy.hiyo.wallet.base.action.c m3();
}
