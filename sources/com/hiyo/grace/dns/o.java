package com.hiyo.grace.dns;

import com.hiyo.grace.c0;
import com.hiyo.grace.w1;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public interface o {

    @Metadata
    public static final class a {
        public static boolean a(@NotNull o r0) {
            return false;
        }

        @Nullable
        public static c0 b(@NotNull o r0) {
            return null;
        }
    }

    @Nullable
    Object appContext();

    @Nullable
    e getDnsConfig();

    @Nullable
    w1 getStatListener();

    boolean ignoreForGSLB(@NotNull String r1);

    boolean isDebuggable();

    @NotNull
    com.hago.kmmbase.g logger();

    void onResultReport(@NotNull i r1);

    @Nullable
    c0 pool();

    @Nullable
    c0 queue();
}
