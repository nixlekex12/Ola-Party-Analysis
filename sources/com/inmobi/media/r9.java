package com.inmobi.media;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes4.dex */
public final class r9 extends e {

    @NotNull
    public final String a;

    @NotNull
    public final String b;

    @Nullable
    public final String c;

    @NotNull
    public final List<p9> d;

    @NotNull
    public final List<oe> e;

    /* JADX WARN: Multi-variable type inference failed */
    public r9(@NotNull e r2, @Nullable JSONArray r3, @NotNull String r4, @NotNull String r5, @Nullable String r6, @NotNull List<? extends p9> r7, @NotNull List<oe> r8) {
        Intrinsics.checkNotNullParameter(r2, "ad");
        Intrinsics.checkNotNullParameter(r4, "videoUrl");
        Intrinsics.checkNotNullParameter(r5, "videoDuration");
        Intrinsics.checkNotNullParameter(r7, "trackers");
        Intrinsics.checkNotNullParameter(r8, "companionAds");
        super(r2, r3);
        this.a = r4;
        this.b = r5;
        this.c = r6;
        this.d = r7;
        this.e = r8;
    }
}
