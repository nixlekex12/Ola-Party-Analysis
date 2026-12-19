package com.yy.socialplatform.platform.tiktok.ad;

import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGMediaView;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.logger.m;
import com.yy.weight.extensions.k;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class h {

    @NotNull
    private final ViewGroup a;

    @NotNull
    private final ImageView b;

    @NotNull
    private final ImageView c;

    @NotNull
    private final TextView d;

    @NotNull
    private final TextView e;

    @NotNull
    private final TextView f;

    @NotNull
    private final ViewGroup g;

    @Nullable
    private final FrameLayout h;

    public h(@NotNull ViewGroup r2, @NotNull ImageView r3, @NotNull ImageView r4, @NotNull TextView r5, @NotNull TextView r6, @NotNull TextView r7, @NotNull ViewGroup r8, @Nullable FrameLayout r9) {
        Intrinsics.checkNotNullParameter(r2, "adContainer");
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.ICON);
        Intrinsics.checkNotNullParameter(r4, "dislike");
        Intrinsics.checkNotNullParameter(r5, "creativeButton");
        Intrinsics.checkNotNullParameter(r6, "title");
        Intrinsics.checkNotNullParameter(r7, "description");
        Intrinsics.checkNotNullParameter(r8, "adLogoContainer");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.e = r6;
        this.f = r7;
        this.g = r8;
        this.h = r9;
    }

    public final void a(@NotNull PAGNativeAdData r5) {
        Intrinsics.checkNotNullParameter(r5, "ad");
        this.g.addView(r5.getAdLogoView());
        k.q(this.b, r5.getIcon().getImageUrl(), CommonExtensionsKt.q(Integer.valueOf(r5.getIcon().getWidth())).intValue(), CommonExtensionsKt.q(Integer.valueOf(r5.getIcon().getHeight())).intValue());
        this.e.setText(r5.getTitle());
        this.f.setText(r5.getDescription());
        this.d.setText(r5.getButtonText());
        PAGMediaView r6 = r5.getMediaView();
        if (r6 != null) goto L5;
        return;
    L5:
        if (r6.getParent() != null) goto L7;
    L15:
        FrameLayout r0 = this.h;
        if (r0 == null) goto L22;
        r0.addView(r6);
        return;
    L22:
        return;
    L7:
        if ((r6.getParent() instanceof ViewGroup) == false) goto L15;
        ViewParent r1 = r6.getParent();     // Catch: Exception -> L10
        Intrinsics.f(r1, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L10
        ((ViewGroup) r1).removeView(r6);     // Catch: Exception -> L10
    L10:
        e = move-exception;
        m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L15;
        throw e;
    }

    @NotNull
    public final a b() {
        ViewGroup r1 = this.a;
        return new a(r1, r.e(r1), r.e(this.d), this.c);
    }
}
