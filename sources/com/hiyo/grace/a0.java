package com.hiyo.grace;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public interface a0 {

    @Metadata
    public static final class a {
        @Nullable
        public static c0 a(@NotNull a0 r0) {
            return null;
        }

        @Nullable
        public static c0 b(@NotNull a0 r0) {
            return null;
        }

        @Nullable
        public static c0 c(@NotNull a0 r0) {
            return null;
        }
    }

    @Nullable
    Object appContext();

    @Nullable
    w1 getStatListener();

    boolean isDebuggable();

    @Nullable
    com.hago.kmmbase.g logger();

    @Nullable
    c0 pool();

    @Nullable
    n0 q();

    @Nullable
    c0 queue();

    @Nullable
    q0 s();

    @Nullable
    c0 v();
}
