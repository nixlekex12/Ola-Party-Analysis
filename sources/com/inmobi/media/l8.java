package com.inmobi.media;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.inmobi.ads.AdMetaInfo;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.InMobiNative;
import com.inmobi.ads.listeners.NativeAdEventListener;
import java.lang.reflect.Method;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class l8 extends k8 {

    @NotNull
    public final NativeAdEventListener a;

    public l8(@NotNull NativeAdEventListener r2) {
        Intrinsics.checkNotNullParameter(r2, "adEventListener");
        this.a = r2;
    }

    @Override // com.inmobi.media.k8
    public void a(@NotNull InMobiNative r2) {
        Intrinsics.checkNotNullParameter(r2, "ad");
        this.a.onAdClicked(r2);
    }

    @Override // com.inmobi.media.k8
    public void b(@NotNull InMobiNative r2) {
        Intrinsics.checkNotNullParameter(r2, "ad");
        this.a.onAdFullScreenDismissed(r2);
    }

    @Override // com.inmobi.media.k8
    public void c(@NotNull InMobiNative r2) {
        Intrinsics.checkNotNullParameter(r2, "ad");
        this.a.onAdFullScreenDisplayed(r2);
    }

    @Override // com.inmobi.media.k8
    public void d(@NotNull InMobiNative r2) {
        Intrinsics.checkNotNullParameter(r2, "ad");
        this.a.onAdFullScreenWillDisplay(r2);
    }

    @Override // com.inmobi.media.k8
    public void e(@NotNull InMobiNative r2) {
        Intrinsics.checkNotNullParameter(r2, "ad");
        this.a.onAdImpressed(r2);
    }

    @Override // com.inmobi.media.k8
    public void f(@NotNull InMobiNative r2) {
        Intrinsics.checkNotNullParameter(r2, "ad");
        this.a.onUserWillLeaveApplication(r2);
    }

    @Override // com.inmobi.media.k
    public void onAdClicked(InMobiNative r2, Map r3) {
        InMobiNative r4 = r2;
        Intrinsics.checkNotNullParameter(r4, "ad");
        Intrinsics.checkNotNullParameter(r3, "params");
        this.a.onAdClicked(r4, r3);
    }

    @Override // com.inmobi.media.k
    public void onAdFetchSuccessful(InMobiNative r2, AdMetaInfo r3) {
        InMobiNative r4 = r2;
        Intrinsics.checkNotNullParameter(r4, "ad");
        Intrinsics.checkNotNullParameter(r3, "info");
        this.a.onAdFetchSuccessful(r4, r3);
    }

    @Override // com.inmobi.media.k
    public void onAdImpression(InMobiNative r2) {
        InMobiNative r3 = r2;
        Intrinsics.checkNotNullParameter(r3, "ad");
        this.a.onAdImpression(r3);
    }

    @Override // com.inmobi.media.k
    public void onAdLoadFailed(InMobiNative r2, InMobiAdRequestStatus r3) {
        InMobiNative r4 = r2;
        Intrinsics.checkNotNullParameter(r4, "ad");
        Intrinsics.checkNotNullParameter(r3, "status");
        this.a.onAdLoadFailed(r4, r3);
    }

    @Override // com.inmobi.media.k
    public void onAdLoadSucceeded(InMobiNative r2, AdMetaInfo r3) {
        InMobiNative r4 = r2;
        Intrinsics.checkNotNullParameter(r4, "ad");
        Intrinsics.checkNotNullParameter(r3, "info");
        this.a.onAdLoadSucceeded(r4, r3);
    }

    @Override // com.inmobi.media.k
    public void onImraidLog(InMobiNative r9, String r10) {
        InMobiNative r11 = r9;
        Intrinsics.checkNotNullParameter(r11, "ad");
        Intrinsics.checkNotNullParameter(r10, RemoteMessageConst.DATA);
        Class<?> r0 = Class.forName("IMraidLog");     // Catch: Exception -> L5
        Method r1 = r0.getDeclaredMethod("imraidLog", new Class[]{NativeAdEventListener.class, InMobiNative.class, String.class});     // Catch: Exception -> L5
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
