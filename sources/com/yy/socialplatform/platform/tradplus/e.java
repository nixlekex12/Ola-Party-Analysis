package com.yy.socialplatform.platform.tradplus;

import android.content.Context;
import android.view.ViewGroup;
import com.live.party.R;
import com.tradplus.ads.open.TradPlusSdk;
import com.yy.base.logger.m;
import com.yy.base.utils.x0;
import com.yy.socialplatformbase.callback.i;
import com.yy.socialplatformbase.data.AdvertiseType;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class e extends com.yy.socialplatformbase.a {

    @NotNull
    private final String d;

    public e(@NotNull Context r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3);
        this.d = "TradplusAdPlatformAdapter";
    }

    public static /* synthetic */ void B(e r0) {
        C(r0);
    }

    private static final void C(e r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        m.l(r2.d, "TRADPlus SDK init", new Object[0]);
    }

    private final boolean D(int r2) {
        if (r2 != AdvertiseType.nativeAd.getValue()) goto L5;
    L8:
        return true;
    L5:
        if (r2 == AdvertiseType.AppOpen.getValue()) goto L8;
        return false;
    }

    @Override // com.yy.socialplatformbase.a
    public void a(@Nullable String r5, int r6, @Nullable com.yy.socialplatformbase.a.b r7, @Nullable com.yy.socialplatformbase.callback.a r8) {
        if (D(r6) == true) goto L7;
        if (r8 == null) goto L19;
        r8.onError(99999993, "");
        return;
    L19:
        return;
    L7:
        l();
        if (r6 != AdvertiseType.AppOpen.getValue()) goto L11;
        Context r1 = this.b;
        Intrinsics.checkNotNullExpressionValue(r1, "mContext");
        new b(r1).b(r5, r6, r7, r8);
        return;
    L11:
        if (r6 != AdvertiseType.nativeAd.getValue()) goto L13;
    L17:
        Context r2 = this.b;
        Intrinsics.checkNotNullExpressionValue(r2, "mContext");
        new a(r2).b(r5, r6, r7, r8);
        return;
    L13:
        if (r6 == AdvertiseType.nativeBanner.getValue()) goto L17;
        if (r8 == null) goto L21;
        r8.onError(99999993, "");
        return;
    }

    @Override // com.yy.socialplatformbase.a
    public void c(@Nullable String r1) {
        super.c(r1);
    }

    @Override // com.yy.socialplatformbase.a
    @NotNull
    public String g() {
        return "";
    }

    @Override // com.yy.socialplatformbase.a
    public void l() {
        if (TradPlusSdk.getIsInit() == true) goto L6;
        TradPlusSdk.setTradPlusInitListener(new d(this));
        TradPlusSdk.initSdk(this.b, x0.k(R.string.tradplus_appid));
        return;
    }

    @Override // com.yy.socialplatformbase.a
    public void o(@Nullable String r10, @Nullable com.yy.socialplatformbase.data.a r11, int r12, @Nullable ViewGroup r13, @Nullable com.yy.socialplatformbase.callback.c r14, int r15, @Nullable com.yy.socialplatformbase.a.b r16) {
        if (D(r12) == true) goto L7;
        if (r14 == null) goto L19;
        r14.onError(99999993, "");
        return;
    L19:
        return;
    L7:
        l();
        if (r12 != AdvertiseType.AppOpen.getValue()) goto L11;
        Context r2 = this.b;
        Intrinsics.checkNotNullExpressionValue(r2, "mContext");
        new b(r2).c(r10, r11, r12, r13, r14, r15, r16);
        return;
    L11:
        if (r12 != AdvertiseType.nativeAd.getValue()) goto L13;
    L17:
        Context r3 = this.b;
        Intrinsics.checkNotNullExpressionValue(r3, "mContext");
        new a(r3).c(r10, r11, r12, r13, r14, r15, r16);
        return;
    L13:
        if (r12 == AdvertiseType.nativeBanner.getValue()) goto L17;
        if (r14 == null) goto L21;
        r14.onError(99999993, "");
        return;
    }

    @Override // com.yy.socialplatformbase.a
    public void p(@Nullable i r1) {
    }

    @Override // com.yy.socialplatformbase.a
    public void q() {
    }
}
