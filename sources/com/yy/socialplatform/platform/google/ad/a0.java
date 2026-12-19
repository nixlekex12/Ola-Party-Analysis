package com.yy.socialplatform.platform.google.ad;

import com.google.android.gms.ads.nativead.NativeAd;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class a0 {

    @NotNull
    private final a a;

    @NotNull
    private final NativeAd b;

    public a0(@NotNull a r2, @NotNull NativeAd r3) {
        Intrinsics.checkNotNullParameter(r2, "adListenerWrap");
        Intrinsics.checkNotNullParameter(r3, "nativeAd");
        this.a = r2;
        this.b = r3;
    }

    @NotNull
    public final a a() {
        return this.a;
    }

    @NotNull
    public final NativeAd b() {
        return this.b;
    }
}
