package com.inmobi.media;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.inmobi.ads.AdMetaInfo;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.InMobiBanner;
import com.inmobi.ads.listeners.BannerAdEventListener;
import java.lang.reflect.Method;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class o1 extends n1 {

    @NotNull
    public final BannerAdEventListener a;

    public o1(@NotNull BannerAdEventListener r2) {
        Intrinsics.checkNotNullParameter(r2, "adEventListener");
        this.a = r2;
    }

    @Override // com.inmobi.media.n1
    public void a(@NotNull InMobiBanner r2) {
        Intrinsics.checkNotNullParameter(r2, "ad");
        this.a.onAdDismissed(r2);
    }

    @Override // com.inmobi.media.n1
    public void a(@NotNull InMobiBanner r2, @NotNull InMobiAdRequestStatus r3) {
        Intrinsics.checkNotNullParameter(r2, "ad");
        Intrinsics.checkNotNullParameter(r3, "status");
        this.a.onAdFetchFailed(r2, r3);
    }

    @Override // com.inmobi.media.n1
    public void a(@NotNull InMobiBanner r2, @NotNull Map<Object, ? extends Object> r3) {
        Intrinsics.checkNotNullParameter(r2, "ad");
        Intrinsics.checkNotNullParameter(r3, "rewards");
        this.a.onRewardsUnlocked(r2, r3);
    }

    @Override // com.inmobi.media.n1
    public void b(@NotNull InMobiBanner r2) {
        Intrinsics.checkNotNullParameter(r2, "ad");
        this.a.onAdDisplayed(r2);
    }

    @Override // com.inmobi.media.n1
    public void c(@NotNull InMobiBanner r2) {
        Intrinsics.checkNotNullParameter(r2, "ad");
        this.a.onUserLeftApplication(r2);
    }

    @Override // com.inmobi.media.k
    public void onAdClicked(InMobiBanner r2, Map r3) {
        InMobiBanner r4 = r2;
        Intrinsics.checkNotNullParameter(r4, "ad");
        Intrinsics.checkNotNullParameter(r3, "params");
        this.a.onAdClicked(r4, r3);
    }

    @Override // com.inmobi.media.k
    public void onAdFetchSuccessful(InMobiBanner r2, AdMetaInfo r3) {
        InMobiBanner r4 = r2;
        Intrinsics.checkNotNullParameter(r4, "ad");
        Intrinsics.checkNotNullParameter(r3, "info");
        this.a.onAdFetchSuccessful(r4, r3);
    }

    @Override // com.inmobi.media.k
    public void onAdImpression(InMobiBanner r2) {
        InMobiBanner r3 = r2;
        Intrinsics.checkNotNullParameter(r3, "ad");
        this.a.onAdImpression(r3);
    }

    @Override // com.inmobi.media.k
    public void onAdLoadFailed(InMobiBanner r3, InMobiAdRequestStatus r4) {
        InMobiBanner r5 = r3;
        Intrinsics.checkNotNullParameter(r5, "ad");
        Intrinsics.checkNotNullParameter(r4, "status");
        Intrinsics.checkNotNullExpressionValue(n1.class.getSimpleName(), "BannerAdEventListener::class.java.simpleName");
        this.a.onAdLoadFailed(r5, r4);
    }

    @Override // com.inmobi.media.k
    public void onAdLoadSucceeded(InMobiBanner r2, AdMetaInfo r3) {
        InMobiBanner r4 = r2;
        Intrinsics.checkNotNullParameter(r4, "ad");
        Intrinsics.checkNotNullParameter(r3, "info");
        this.a.onAdLoadSucceeded(r4, r3);
    }

    @Override // com.inmobi.media.k
    public void onImraidLog(InMobiBanner r9, String r10) {
        InMobiBanner r11 = r9;
        Intrinsics.checkNotNullParameter(r11, "ad");
        Intrinsics.checkNotNullParameter(r10, RemoteMessageConst.DATA);
        Class<?> r0 = Class.forName("IMraidLog");     // Catch: Exception -> L5
        Method r1 = r0.getDeclaredMethod("imraidLog", new Class[]{BannerAdEventListener.class, InMobiBanner.class, String.class});     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "clazz.getDeclaredMethod(…:class.java\n            )");     // Catch: Exception -> L5
        r1.invoke(r0.newInstance(), new Object[]{this.a, r11, r10});     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        e.printStackTrace();
    }

    @Override // com.inmobi.media.k
    public void onRequestPayloadCreated(@Nullable byte[] r2) {
        this.a.onRequestPayloadCreated(r2);
    }

    @Override // com.inmobi.media.k
    public void onRequestPayloadCreationFailed(@NotNull InMobiAdRequestStatus r2) {
        Intrinsics.checkNotNullParameter(r2, "status");
        this.a.onRequestPayloadCreationFailed(r2);
    }
}
