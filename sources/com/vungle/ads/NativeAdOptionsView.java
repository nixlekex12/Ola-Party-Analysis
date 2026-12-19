package com.vungle.ads;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class NativeAdOptionsView extends FrameLayout {

    @NotNull
    public static final a Companion = null;
    private ImageView icon;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        Companion = new a(null);
    }

    public NativeAdOptionsView(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2);
        initView(r2);
    }

    public NativeAdOptionsView(@NotNull Context r2, @Nullable AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3);
        initView(r2);
    }

    public NativeAdOptionsView(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        initView(r2);
    }

    private final void initView(Context r4) {
        this.icon = new ImageView(r4);
        int r5 = com.vungle.ads.internal.util.t.INSTANCE.dpToPixels(r4, 20);
        FrameLayout.LayoutParams r0 = new FrameLayout.LayoutParams(r5, r5);
        ImageView r6 = this.icon;
        ImageView r1 = null;
        if (r6 != null) goto L5;
        Intrinsics.x(RemoteMessageConst.Notification.ICON);
        r6 = null;
    L5:
        r6.setLayoutParams(r0);
        ImageView r7 = this.icon;
        if (r7 != null) goto L8;
        Intrinsics.x(RemoteMessageConst.Notification.ICON);
    L9:
        addView(r1);
        return;
    L8:
        r1 = r7;
        goto L9
    }

    public final void destroy() {
        removeAllViews();
        if (getParent() == null) goto L6;
        ViewParent r0 = getParent();
        Intrinsics.f(r0, "null cannot be cast to non-null type android.view.ViewGroup");
        ((ViewGroup) r0).removeView(this);
        return;
    }

    @NotNull
    public final ImageView getPrivacyIcon$vungle_ads_release() {
        ImageView r0 = this.icon;
        if (r0 != null) goto L6;
        Intrinsics.x(RemoteMessageConst.Notification.ICON);
        return null;
    L6:
        return r0;
    }

    public final void renderTo(@NotNull FrameLayout r4, @NativeAd.AdOptionsPosition int r5) {
        Intrinsics.checkNotNullParameter(r4, "rootView");
        if (getParent() == null) goto L5;
        ViewParent r0 = getParent();
        Intrinsics.f(r0, "null cannot be cast to non-null type android.view.ViewGroup");
        ((ViewGroup) r0).removeView(this);
    L5:
        r4.addView(this);
        com.vungle.ads.internal.util.t r1 = com.vungle.ads.internal.util.t.INSTANCE;
        Context r2 = getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "context");
        int r3 = r1.dpToPixels(r2, 20);
        FrameLayout.LayoutParams r6 = new FrameLayout.LayoutParams(r3, r3);
        if (r5 != 0) goto L8;
        int r7 = 8388659;
    L18:
        r6.gravity = r7;
    L19:
        setLayoutParams(r6);
        r4.requestLayout();
        return;
    L8:
        if (r5 != 1) goto L10;
    L16:
        r6.gravity = 8388661;
        goto L19
    L10:
        if (r5 != 2) goto L12;
        r7 = 8388691;
        goto L18
    L12:
        if (r5 != 3) goto L16;
        r7 = 8388693;
        goto L18
    }
}
