package com.inmobi.media;

import com.inmobi.ads.AdMetaInfo;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.InMobiInterstitial;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public abstract class i6 extends k<InMobiInterstitial> {
    public i6() {
    }

    public abstract void a(@NotNull InMobiInterstitial r1);

    public abstract void a(@NotNull InMobiInterstitial r1, @NotNull AdMetaInfo r2);

    public abstract void a(@NotNull InMobiInterstitial r1, @NotNull InMobiAdRequestStatus r2);

    public abstract void a(@NotNull InMobiInterstitial r1, @NotNull Map<Object, ? extends Object> r2);

    public abstract void b(@NotNull InMobiInterstitial r1);

    public abstract void c(@NotNull InMobiInterstitial r1);

    public abstract void d(@NotNull InMobiInterstitial r1);
}
