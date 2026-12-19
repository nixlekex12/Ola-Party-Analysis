package com.hiyo.grace;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public interface n0 {

    @Metadata
    public interface a {
        void b(@NotNull a0 r1, @NotNull String r2, @NotNull String r3);

        void m(@NotNull a0 r1, @NotNull String r2, @NotNull String r3, @NotNull Throwable r4, long r5);
    }

    @Metadata
    public interface b {
        void c(@NotNull a0 r1, @NotNull String r2, @NotNull String r3, @NotNull String r4, boolean r5, @Nullable Throwable r6, long r7);

        void i(@NotNull a0 r1, @NotNull String r2, @NotNull String r3, @NotNull String r4);

        void l(@NotNull a0 r1, @NotNull String r2, @NotNull String r3, @NotNull String r4, boolean r5, long r6, @Nullable String r8);
    }

    void a(@NotNull a0 r1, @NotNull String r2, @NotNull Request<?> r3, long r4, @Nullable Throwable r6);

    void b(@NotNull a0 r1, @NotNull a r2);

    void c(@NotNull a0 r1, @NotNull String r2, @NotNull Request<?> r3);

    void d(@NotNull a0 r1, @NotNull String r2, @NotNull Request<?> r3);

    void e(@NotNull a0 r1, @NotNull String r2, boolean r3, @NotNull Request<?> r4, long r5, @Nullable String r7);

    void f(@NotNull a0 r1, @NotNull a r2);

    void g(@NotNull a0 r1, @NotNull b r2);

    void h(@NotNull a0 r1, @NotNull String r2, boolean r3, @NotNull Request<?> r4, long r5, @Nullable Throwable r7);
}
