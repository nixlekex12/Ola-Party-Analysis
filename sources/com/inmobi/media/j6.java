package com.inmobi.media;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.inmobi.ads.AdMetaInfo;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.InMobiInterstitial;
import com.inmobi.ads.listeners.InterstitialAdEventListener;
import java.lang.reflect.Method;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class j6 extends i6 {

    @NotNull
    public final InterstitialAdEventListener a;

    public j6(@NotNull InterstitialAdEventListener r2) {
        Intrinsics.checkNotNullParameter(r2, "adEventListener");
        this.a = r2;
    }

    @Override // com.inmobi.media.i6
    public void a(@NotNull InMobiInterstitial r2) {
        Intrinsics.checkNotNullParameter(r2, "ad");
        this.a.onAdDismissed(r2);
    }

    @Override // com.inmobi.media.i6
    public void a(@NotNull InMobiInterstitial r2, @NotNull AdMetaInfo r3) {
        Intrinsics.checkNotNullParameter(r2, "ad");
        Intrinsics.checkNotNullParameter(r3, "info");
        this.a.onAdDisplayed(r2, r3);
    }

    @Override // com.inmobi.media.i6
    public void a(@NotNull InMobiInterstitial r2, @NotNull InMobiAdRequestStatus r3) {
        Intrinsics.checkNotNullParameter(r2, "ad");
        Intrinsics.checkNotNullParameter(r3, "status");
        this.a.onAdFetchFailed(r2, r3);
    }

    @Override // com.inmobi.media.i6
    public void a(@NotNull InMobiInterstitial r2, @NotNull Map<Object, ? extends Object> r3) {
        Intrinsics.checkNotNullParameter(r2, "ad");
        Intrinsics.checkNotNullParameter(r3, "rewards");
        this.a.onRewardsUnlocked(r2, r3);
    }

    @Override // com.inmobi.media.i6
    public void b(@NotNull InMobiInterstitial r2) {
        Intrinsics.checkNotNullParameter(r2, "ad");
        this.a.onAdDisplayFailed(r2);
    }

    @Override // com.inmobi.media.i6
    public void c(@NotNull InMobiInterstitial r2) {
        Intrinsics.checkNotNullParameter(r2, "ad");
        this.a.onAdWillDisplay(r2);
    }

    @Override // com.inmobi.media.i6
    public void d(@NotNull InMobiInterstitial r2) {
        Intrinsics.checkNotNullParameter(r2, "ad");
        this.a.onUserLeftApplication(r2);
    }

    @Override // com.inmobi.media.k
    public void onAdClicked(InMobiInterstitial r2, Map r3) {
        InMobiInterstitial r4 = r2;
        Intrinsics.checkNotNullParameter(r4, "ad");
        Intrinsics.checkNotNullParameter(r3, "params");
        this.a.onAdClicked(r4, r3);
    }

    @Override // com.inmobi.media.k
    public void onAdFetchSuccessful(InMobiInterstitial r2, AdMetaInfo r3) {
        InMobiInterstitial r4 = r2;
        Intrinsics.checkNotNullParameter(r4, "ad");
        Intrinsics.checkNotNullParameter(r3, "info");
        this.a.onAdFetchSuccessful(r4, r3);
    }

    @Override // com.inmobi.media.k
    public void onAdImpression(InMobiInterstitial r2) {
        InMobiInterstitial r3 = r2;
        Intrinsics.checkNotNullParameter(r3, "ad");
        this.a.onAdImpression(r3);
    }

    @Override // com.inmobi.media.k
    public void onAdLoadFailed(InMobiInterstitial r2, InMobiAdRequestStatus r3) {
        InMobiInterstitial r4 = r2;
        Intrinsics.checkNotNullParameter(r4, "ad");
        Intrinsics.checkNotNullParameter(r3, "status");
        this.a.onAdLoadFailed(r4, r3);
    }

    @Override // com.inmobi.media.k
    public void onAdLoadSucceeded(InMobiInterstitial r2, AdMetaInfo r3) {
        InMobiInterstitial r4 = r2;
        Intrinsics.checkNotNullParameter(r4, "ad");
        Intrinsics.checkNotNullParameter(r3, "info");
        this.a.onAdLoadSucceeded(r4, r3);
    }

    @Override // com.inmobi.media.k
    public void onImraidLog(InMobiInterstitial r9, String r10) {
        InMobiInterstitial r11 = r9;
        Intrinsics.checkNotNullParameter(r11, "ad");
        Intrinsics.checkNotNullParameter(r10, RemoteMessageConst.DATA);
        Class<?> r0 = Class.forName("IMraidLog");     // Catch: Exception -> L5
        Method r1 = r0.getDeclaredMethod("imraidLog", new Class[]{InterstitialAdEventListener.class, InMobiInterstitial.class, String.class});     // Catch: Exception -> L5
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
