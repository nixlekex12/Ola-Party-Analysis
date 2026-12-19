package com.hiyo.grace;

import java.io.IOException;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public interface m0<T> {

    @Metadata
    public interface a {
        void a(@NotNull IOException r1);

        void b(@NotNull com.hiyo.grace.a r1);
    }

    @NotNull
    y1 a(@NotNull Request<T> r1, @Nullable z1 r2) throws IOException;

    @NotNull
    com.hiyo.grace.a b(@NotNull Request<T> r1) throws IOException;

    void c(@NotNull Request<T> r1, @Nullable a r2);

    void cancel();

    void disconnect();
}
