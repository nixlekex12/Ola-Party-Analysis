package com.yy.hiyo.wallet.ad.test;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.ViewGroup;
import android.widget.TextView;
import com.yy.base.utils.w0;
import com.yy.socialplatformbase.data.AdPlatform;
import com.yy.socialplatformbase.data.AdvertiseType;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class e {

    @NotNull
    private static final List<g> a = null;
    private static int b;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[AdvertiseType.values().length];
            r0[AdvertiseType.none.ordinal()] = 1;     // Catch: NoSuchFieldError -> L12
        L21:
            r0[AdvertiseType.smallBanner.ordinal()] = 2;     // Catch: NoSuchFieldError -> L13
        L31:
            r0[AdvertiseType.nativeBanner.ordinal()] = 3;     // Catch: NoSuchFieldError -> L14
        L23:
            r0[AdvertiseType.nativeAd.ordinal()] = 4;     // Catch: NoSuchFieldError -> L15
        L25:
            r0[AdvertiseType.interstitial.ordinal()] = 5;     // Catch: NoSuchFieldError -> L16
        L19:
            r0[AdvertiseType.motivation.ordinal()] = 6;     // Catch: NoSuchFieldError -> L17
        L27:
            r0[AdvertiseType.AppOpen.ordinal()] = 7;     // Catch: NoSuchFieldError -> L18
        L10:
            a = r0;
        }
    }

    static {
        a = r.p(new g[]{new g(j("#F7F7F7"), j("#444444")), new g(j("#C9E4CA"), j("#555555")), new g(j("#E5E5E5"), j("#666666"))});
    }

    private static final TextView a(Context r4) {
        List<g> r0 = a;
        int r1 = b;
        b = r1 + 1;
        g r2 = r0.get(r1 % r0.size());
        TextView r3 = new TextView(r4);
        float r5 = 8;
        int r6 = w0.d(r5);
        r3.setPadding(r6, r6, r6, r6);
        r3.setTextColor(r2.b());
        GradientDrawable r7 = new GradientDrawable();
        r7.setCornerRadius(w0.d(r5));
        r7.setColor(r2.a());
        r3.setBackground(r7);
        ViewGroup.MarginLayoutParams r8 = new ViewGroup.MarginLayoutParams(-1, -2);
        r8.topMargin = w0.d(r5);
        r8.setMarginStart(w0.d(r5));
        r8.setMarginEnd(w0.d(r5));
        r3.setLayoutParams(r8);
        return r3;
    }

    public static final /* synthetic */ TextView b(Context r0) {
        return a(r0);
    }

    public static final /* synthetic */ int c(com.yy.hiyo.wallet.ad.config.e r0) {
        return h(r0);
    }

    public static final /* synthetic */ AdvertiseType d(com.yy.hiyo.wallet.ad.config.e r0) {
        return i(r0);
    }

    public static final /* synthetic */ String e(com.yy.hiyo.wallet.ad.config.e r0) {
        return k(r0);
    }

    public static final /* synthetic */ String f(Pair r0) {
        return l(r0);
    }

    public static final /* synthetic */ com.yy.hiyo.wallet.ad.config.e g(AdvertiseType r0, String r1, int r2) {
        return n(r0, r1, r2);
    }

    private static final int h(com.yy.hiyo.wallet.ad.config.e r0) {
        return r0.j();
    }

    private static final AdvertiseType i(com.yy.hiyo.wallet.ad.config.e r1) {
        List<com.yy.hiyo.wallet.ad.config.f> r2 = r1.b();
        Intrinsics.e(r2);
        AdvertiseType r3 = r2.get(0).c();
        Intrinsics.checkNotNullExpressionValue(r3, "<get-adType>");
        return r3;
    }

    private static final int j(String r0) {
        return Color.parseColor(r0);
    }

    private static final String k(com.yy.hiyo.wallet.ad.config.e r4) {
        List<com.yy.hiyo.wallet.ad.config.f> r0 = r4.b();
        Intrinsics.e(r0);
        com.yy.hiyo.wallet.ad.config.f r1 = r0.get(0);
        StringBuilder r2 = new StringBuilder();
        r2.append("\n        类型：");
        AdvertiseType r3 = r1.c();
        Intrinsics.checkNotNullExpressionValue(r3, "detail.adType");
        r2.append(m(r3));
        r2.append("\n        ad id (location id): ");
        r2.append(r4.j());
        r2.append("\n        sdk: ");
        r2.append(r1.d());
        r2.append("\n        sdk ad id: ");
        r2.append(r1.b());
        r2.append("\n    ");
        return h.f(r2.toString());
    }

    private static final String l(Pair<? extends AdvertiseType, Integer> r2) {
        return h.f("\n        类型：" + m(r2.getFirst()) + "\n        ad id (location id): " + r2.getSecond().intValue() + "\n    ");
    }

    private static final String m(AdvertiseType r1) {
        switch(a.a[r1.ordinal()]) {
            case 1: goto L11;
            case 2: goto L10;
            case 3: goto L9;
            case 4: goto L8;
            case 5: goto L7;
            case 6: goto L6;
            case 7: goto L5;
            default: goto L4;
        };
    L4:
        return "unknown";
    L5:
        return "开屏广告";
    L6:
        return "激励广告";
    L7:
        return "插屏广告";
    L8:
        return "原生广告";
    L9:
        return "原生Banner";
    L10:
        return "smallBanner";
    L11:
        return "none";
    }

    private static final com.yy.hiyo.wallet.ad.config.e n(AdvertiseType r1, String r2, int r3) {
        com.yy.hiyo.wallet.ad.config.f r0 = new com.yy.hiyo.wallet.ad.config.f();
        r0.f(r2);
        r0.g(r1);
        r0.h(AdPlatform.google);
        com.yy.hiyo.wallet.ad.config.e r4 = com.yy.hiyo.wallet.ad.config.e.q().w(r3).r(r.e(r0)).t();
        Intrinsics.checkNotNullExpressionValue(r4, "newBuilder()\n        .lo…detail))\n        .build()");
        return r4;
    }
}
