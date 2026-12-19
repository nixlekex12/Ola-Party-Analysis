package com.yy.hago.gamesdk.interfaces;

import android.content.Context;
import java.util.Map;
import kotlin.Metadata;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Metadata
public interface d {
    @NotNull
    String a(@NotNull String r1);

    @Nullable
    f b();

    @Nullable
    c c();

    @NotNull
    OkHttpClient d();

    @Nullable
    e e();

    void f(@NotNull String r1, int r2, @NotNull Map<String, ? extends Object> r3);

    @NotNull
    String g();

    @NotNull
    Context getContext();

    @Nullable
    String getToken();

    @Nullable
    b h();
}
