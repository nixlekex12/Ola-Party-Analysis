package com.inmobi.media;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class g {
    public int a;
    public int b;

    @Nullable
    public String c;

    @NotNull
    public final WeakReference<d1> d;

    @NotNull
    public Set<String> e;

    @Nullable
    public String f;

    @NotNull
    public List<f> g;

    @NotNull
    public Set<pb> h;

    public g(@NotNull String r1, @Nullable String r2, @NotNull Set<pb> r3, @NotNull d1 r4, @Nullable String r5) {
        Intrinsics.checkNotNullParameter(r1, "batchId");
        Intrinsics.checkNotNullParameter(r3, "rawAssets");
        Intrinsics.checkNotNullParameter(r4, "listener");
        this.d = new WeakReference(r4);
        this.g = new ArrayList();
        this.e = new HashSet();
        this.h = r3;
        this.f = r5;
    }

    @NotNull
    public String toString() {
        return "AdAssetBatch{rawAssets=" + this.h + ", batchDownloadSuccessCount=" + this.a + ", batchDownloadFailureCount=" + this.b + '}';
    }
}
