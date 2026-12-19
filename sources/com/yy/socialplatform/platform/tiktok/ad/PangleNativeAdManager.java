package com.yy.socialplatform.platform.tiktok.ad;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdData;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdInteractionListener;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.socialplatform.databinding.i;
import com.yy.socialplatform.databinding.j;
import com.yy.socialplatform.platform.common.ad.AdLayoutType;
import com.yy.weight.extensions.k;
import com.yy.weight.image.RoundConerImageView;
import com.yy.weight.image.RoundImageView;
import com.yy.weight.rclayout.RCRelativeLayout;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class PangleNativeAdManager {

    @NotNull
    public static final PangleNativeAdManager a = null;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[AdLayoutType.values().length];
            r0[AdLayoutType.PORTRAIT_RECTANGLE.ordinal()] = 1;     // Catch: NoSuchFieldError -> L10
        L15:
            r0[AdLayoutType.GAME_CARD.ordinal()] = 2;     // Catch: NoSuchFieldError -> L11
        L23:
            r0[AdLayoutType.SMALL_BANNER.ordinal()] = 3;     // Catch: NoSuchFieldError -> L12
        L17:
            r0[AdLayoutType.MEDIUM_BANNER.ordinal()] = 4;     // Catch: NoSuchFieldError -> L13
        L19:
            r0[AdLayoutType.GAME_LOADING_BANNER.ordinal()] = 5;     // Catch: NoSuchFieldError -> L14
        L8:
            a = r0;
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ com.yy.socialplatformbase.callback.c a;
        final /* synthetic */ com.yy.socialplatformbase.data.a b;

        public b(com.yy.socialplatformbase.callback.c r1, com.yy.socialplatformbase.data.a r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.yy.socialplatformbase.callback.c r0 = this.a;
            if (r0 == null) goto L6;
            r0.n(this.b);
            return;
        }
    }

    public static final class c implements PAGNativeAdInteractionListener {
        final /* synthetic */ String a;
        final /* synthetic */ com.yy.socialplatformbase.callback.c b;
        final /* synthetic */ ViewGroup c;

        c(String r1, com.yy.socialplatformbase.callback.c r2, ViewGroup r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
        public void onAdClicked() {
            m.l("FTAdvPangle.PangleNativeAdManager", "onAdClicked: " + this.a, new Object[0]);
            com.yy.socialplatformbase.callback.c r0 = this.b;
            if (r0 == null) goto L6;
            r0.onAdClicked();
            return;
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
        public void onAdDismissed() {
            m.l("FTAdvPangle.PangleNativeAdManager", "onAdDismissed: " + this.a, new Object[0]);
            this.c.removeAllViews();
            com.yy.socialplatformbase.callback.c r0 = this.b;
            if (r0 == null) goto L6;
            r0.a();
            return;
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
        public void onAdShowed() {
            m.l("FTAdvPangle.PangleNativeAdManager", "onAdShowed: " + this.a, new Object[0]);
        }
    }

    static {
        a = new PangleNativeAdManager();
    }

    private PangleNativeAdManager() {
    }

    private final h b(ViewGroup r20) {
        AdLayoutType r0 = AdLayoutType.Companion.a(r20);
        m.l("FTAdvPangle.PangleNativeAdManager", "createTemplateView: " + r0, new Object[0]);
        int r1 = a.a[r0.ordinal()];
        if (r1 != 1) goto L5;
        Context r13 = r20.getContext();
        Intrinsics.checkNotNullExpressionValue(r13, "container.context");
        LayoutInflater r2 = LayoutInflater.from(r13);     // Catch: Exception -> L45
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L45
        com.yy.socialplatform.databinding.g r3 = com.yy.socialplatform.databinding.g.c(r2, r20, true);     // Catch: Exception -> L45
    L47:
        Intrinsics.checkNotNullExpressionValue(r3, "bindingInflate(\n        …inflate\n                )");
        FrameLayout r11 = r3.b();
        Intrinsics.checkNotNullExpressionValue(r11, "binding.root");
        RoundConerImageView r12 = r3.h;
        Intrinsics.checkNotNullExpressionValue(r12, "binding.icon");
        ImageView r14 = r3.g;
        Intrinsics.checkNotNullExpressionValue(r14, "binding.dislike");
        AppCompatTextView r15 = r3.f;
        Intrinsics.checkNotNullExpressionValue(r15, "binding.cta");
        TextView r16 = r3.k;
        Intrinsics.checkNotNullExpressionValue(r16, "binding.primary");
        TextView r4 = r3.l;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.secondary");
        FrameLayout r5 = r3.b;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.adNotificationView");
        return new h(r11, r12, r14, r15, r16, r4, r5, r3.j);
    L45:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r13, e);
        LayoutInflater r6 = LayoutInflater.from(r13);
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");
        r3 = com.yy.socialplatform.databinding.g.c(r6, r20, true);
        goto L47
    L5:
        if (r1 != 2) goto L7;
        Context r17 = r20.getContext();
        Intrinsics.checkNotNullExpressionValue(r17, "container.context");
        LayoutInflater r7 = LayoutInflater.from(r17);     // Catch: Exception -> L38
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L38
        com.yy.socialplatform.databinding.f r8 = com.yy.socialplatform.databinding.f.c(r7, r20, true);     // Catch: Exception -> L38
    L40:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(\n        …inflate\n                )");
        FrameLayout r18 = r8.b();
        Intrinsics.checkNotNullExpressionValue(r18, "binding.root");
        RoundImageView r19 = r8.h;
        Intrinsics.checkNotNullExpressionValue(r19, "binding.icon");
        ImageView r110 = r8.g;
        Intrinsics.checkNotNullExpressionValue(r110, "binding.dislike");
        AppCompatTextView r111 = r8.f;
        Intrinsics.checkNotNullExpressionValue(r111, "binding.cta");
        TextView r112 = r8.i;
        Intrinsics.checkNotNullExpressionValue(r112, "binding.primary");
        TextView r9 = r8.j;
        Intrinsics.checkNotNullExpressionValue(r9, "binding.secondary");
        RCRelativeLayout r10 = r8.b;
        Intrinsics.checkNotNullExpressionValue(r10, "binding.adNotificationView");
        return new h(r18, r19, r110, r111, r112, r9, r10, null);
    L38:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r17, e);
        LayoutInflater r21 = LayoutInflater.from(r17);
        Intrinsics.checkNotNullExpressionValue(r21, "from(context)");
        r8 = com.yy.socialplatform.databinding.f.c(r21, r20, true);
        goto L40
    L7:
        if (r1 != 3) goto L9;
        Context r113 = r20.getContext();
        Intrinsics.checkNotNullExpressionValue(r113, "container.context");
        LayoutInflater r22 = LayoutInflater.from(r113);     // Catch: Exception -> L31
        Intrinsics.checkNotNullExpressionValue(r22, "from(context)");     // Catch: Exception -> L31
        i r23 = i.c(r22, r20, true);     // Catch: Exception -> L31
    L33:
        Intrinsics.checkNotNullExpressionValue(r23, "bindingInflate(\n        …inflate\n                )");
        FrameLayout r114 = r23.b();
        Intrinsics.checkNotNullExpressionValue(r114, "binding.root");
        ImageView r115 = r23.i;
        Intrinsics.checkNotNullExpressionValue(r115, "binding.icon");
        ImageView r116 = r23.g;
        Intrinsics.checkNotNullExpressionValue(r116, "binding.dislike");
        YYTextView r117 = r23.f;
        Intrinsics.checkNotNullExpressionValue(r117, "binding.cta");
        TextView r118 = r23.j;
        Intrinsics.checkNotNullExpressionValue(r118, "binding.primary");
        TextView r24 = r23.l;
        Intrinsics.checkNotNullExpressionValue(r24, "binding.secondary");
        FrameLayout r25 = r23.b;
        Intrinsics.checkNotNullExpressionValue(r25, "binding.adNotificationView");
        return new h(r114, r115, r116, r117, r118, r24, r25, null);
    L31:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r113, e);
        LayoutInflater r26 = LayoutInflater.from(r113);
        Intrinsics.checkNotNullExpressionValue(r26, "from(context)");
        r23 = i.c(r26, r20, true);
        goto L33
    L9:
        if (r1 != 4) goto L11;
        Context r119 = r20.getContext();
        Intrinsics.checkNotNullExpressionValue(r119, "container.context");
        LayoutInflater r27 = LayoutInflater.from(r119);     // Catch: Exception -> L24
        Intrinsics.checkNotNullExpressionValue(r27, "from(context)");     // Catch: Exception -> L24
        com.yy.socialplatform.databinding.h r28 = com.yy.socialplatform.databinding.h.c(r27, r20, true);     // Catch: Exception -> L24
    L26:
        Intrinsics.checkNotNullExpressionValue(r28, "bindingInflate(\n        …inflate\n                )");
        FrameLayout r120 = r28.b();
        Intrinsics.checkNotNullExpressionValue(r120, "binding.root");
        ImageView r121 = r28.i;
        Intrinsics.checkNotNullExpressionValue(r121, "binding.icon");
        ImageView r122 = r28.g;
        Intrinsics.checkNotNullExpressionValue(r122, "binding.dislike");
        YYTextView r123 = r28.f;
        Intrinsics.checkNotNullExpressionValue(r123, "binding.cta");
        TextView r124 = r28.j;
        Intrinsics.checkNotNullExpressionValue(r124, "binding.primary");
        TextView r29 = r28.l;
        Intrinsics.checkNotNullExpressionValue(r29, "binding.secondary");
        FrameLayout r30 = r28.b;
        Intrinsics.checkNotNullExpressionValue(r30, "binding.adNotificationView");
        return new h(r120, r121, r122, r123, r124, r29, r30, null);
    L24:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r119, e);
        LayoutInflater r31 = LayoutInflater.from(r119);
        Intrinsics.checkNotNullExpressionValue(r31, "from(context)");
        r28 = com.yy.socialplatform.databinding.h.c(r31, r20, true);
        goto L26
    L11:
        if (r1 != 5) goto L20;
        Context r125 = r20.getContext();
        Intrinsics.checkNotNullExpressionValue(r125, "container.context");
        LayoutInflater r32 = LayoutInflater.from(r125);     // Catch: Exception -> L15
        Intrinsics.checkNotNullExpressionValue(r32, "from(context)");     // Catch: Exception -> L15
        j r33 = j.c(r32, r20, true);     // Catch: Exception -> L15
    L17:
        Intrinsics.checkNotNullExpressionValue(r33, "bindingInflate(\n        …inflate\n                )");
        ConstraintLayout r126 = r33.b();
        Intrinsics.checkNotNullExpressionValue(r126, "binding.root");
        RoundImageView r127 = r33.g;
        Intrinsics.checkNotNullExpressionValue(r127, "binding.icon");
        ImageView r128 = r33.f;
        Intrinsics.checkNotNullExpressionValue(r128, "binding.dislike");
        AppCompatButton r129 = r33.d;
        Intrinsics.checkNotNullExpressionValue(r129, "binding.cta");
        TextView r130 = r33.h;
        Intrinsics.checkNotNullExpressionValue(r130, "binding.primary");
        TextView r34 = r33.i;
        Intrinsics.checkNotNullExpressionValue(r34, "binding.secondary");
        FrameLayout r35 = r33.b;
        Intrinsics.checkNotNullExpressionValue(r35, "binding.adNotificationView");
        return new h(r126, r127, r128, r129, r130, r34, r35, null);
    L15:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r125, e);
        LayoutInflater r36 = LayoutInflater.from(r125);
        Intrinsics.checkNotNullExpressionValue(r36, "from(context)");
        r33 = j.c(r36, r20, true);
        goto L17
    L20:
        throw new NoWhenBranchMatchedException();
    }

    public final void a(@NotNull final String r2, @Nullable final com.yy.socialplatformbase.callback.a r3) {
        Intrinsics.checkNotNullParameter(r2, "placementId");
        k.w(this, new PangleNativeAdManager$cacheAd$1(r2, r3));
    }

    public final void c(@NotNull String r9, @NotNull ViewGroup r10, @NotNull com.yy.socialplatformbase.data.a r11, @Nullable com.yy.socialplatformbase.callback.c r12) {
        Intrinsics.checkNotNullParameter(r9, "placementId");
        Intrinsics.checkNotNullParameter(r10, "adContainer");
        Intrinsics.checkNotNullParameter(r11, "entity");
        m.l("FTAdvPangle.PangleNativeAdManager", "showAd: " + r9 + ", entity: " + r11 + ", adContainer: " + r10, new Object[0]);
        Object r0 = r11.f();
        Intrinsics.f(r0, "null cannot be cast to non-null type com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd");
        PAGNativeAd r2 = (PAGNativeAd) r0;
        h r1 = b(r10);
        PAGNativeAdData r3 = r2.getNativeAdData();
        Intrinsics.checkNotNullExpressionValue(r3, "ad.nativeAdData");
        r1.a(r3);
        com.yy.socialplatform.platform.tiktok.ad.a r4 = r1.b();
        r2.registerViewForInteraction(r4.a(), r4.b(), r4.c(), r4.d(), new c(r9, r12, r10));
        u.X(new b(r12, r11), 0);
    }
}
