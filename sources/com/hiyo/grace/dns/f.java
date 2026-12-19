package com.hiyo.grace.dns;

import com.hiyo.grace.c0;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public interface f extends com.hago.kmmbase.g {
    boolean a();

    @Nullable
    Object appContext();

    @NotNull
    e config();

    void f(@NotNull String r1, @NotNull Map<String, String> r2);

    @NotNull
    c0 pool();

    @NotNull
    c0 queue();

    boolean w(@NotNull String r1);
}
