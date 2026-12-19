package com.inmobi.media;

import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.InMobiBanner;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public abstract class n1 extends k<InMobiBanner> {
    public n1() {
    }

    public void a(@NotNull InMobiBanner r2) {
        Intrinsics.checkNotNullParameter(r2, "ad");
    }

    public void a(@NotNull InMobiBanner r2, @NotNull InMobiAdRequestStatus r3) {
        Intrinsics.checkNotNullParameter(r2, "ad");
        Intrinsics.checkNotNullParameter(r3, "status");
    }

    public void a(@NotNull InMobiBanner r2, @NotNull Map<Object, ? extends Object> r3) {
        Intrinsics.checkNotNullParameter(r2, "ad");
        Intrinsics.checkNotNullParameter(r3, "rewards");
    }

    public void b(@NotNull InMobiBanner r2) {
        Intrinsics.checkNotNullParameter(r2, "ad");
    }

    public void c(@NotNull InMobiBanner r2) {
        Intrinsics.checkNotNullParameter(r2, "ad");
    }
}
