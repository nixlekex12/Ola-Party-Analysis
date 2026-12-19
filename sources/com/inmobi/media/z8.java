package com.inmobi.media;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.inmobi.commons.core.configs.AdConfig;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class z8 extends ye.a implements a9.b {

    @NotNull
    public final i8 b;

    @Nullable
    public final l5 c;
    public final String d;

    @NotNull
    public final a9 e;

    public static final class a implements a9.a {
        public final /* synthetic */ z8 a;

        public a(z8 r1) {
            this.a = r1;
        }

        @Override // com.inmobi.media.a9.a
        public void a(@NotNull View r3, @NotNull o8 r4) {
            Intrinsics.checkNotNullParameter(r3, "view");
            Intrinsics.checkNotNullParameter(r4, "asset");
            z8 r0 = this.a;
            if (r0.a == false) goto L5;
            return;
        L5:
            r0.b.a(r3, r4);
            this.a.b.a(r4, false);
        }
    }

    public static final class b implements a9.c {
        public final /* synthetic */ z8 a;

        public b(z8 r1) {
            this.a = r1;
        }

        @Override // com.inmobi.media.a9.c
        public void a(int r4, @NotNull o8 r5) {
            Intrinsics.checkNotNullParameter(r5, "asset");
            z8 r1 = this.a;
            if (r1.a == false) goto L5;
            return;
        L5:
            i8 r2 = r1.b;
            r2.getClass();
            Intrinsics.checkNotNullParameter(r5, "asset");
            if (r2.m.contains(Integer.valueOf(r4)) == false) goto L8;
            return;
        L8:
            if (r2.s == true) goto L13;
            r2.t();
            r2.a(r4, (r8) r5);
            return;
        }
    }

    public z8(@NotNull Context r11, @NotNull AdConfig r12, @NotNull i8 r13, @NotNull u8 r14, @Nullable l5 r15) {
        Intrinsics.checkNotNullParameter(r11, "context");
        Intrinsics.checkNotNullParameter(r12, "adConfig");
        Intrinsics.checkNotNullParameter(r13, "mNativeAdContainer");
        Intrinsics.checkNotNullParameter(r14, "dataModel");
        this.b = r13;
        this.c = r15;
        this.d = z8.class.getSimpleName();
        a9 r0 = new a9(r11, r12, r13, r14, new b(this), new a(this), this, r15);
        this.e = r0;
        r0.d().a(r13.l());
    }

    @Override // com.inmobi.media.ye.a
    @Nullable
    public View a(@Nullable View r5, @NotNull ViewGroup r6, boolean r7, @Nullable ub r8) {
        Intrinsics.checkNotNullParameter(r6, "parent");
        i9 r1 = null;
        if (r5 != null) goto L5;
        View r9 = null;
    L7:
        if ((r9 instanceof i9) == false) goto L9;
        r1 = (i9) r9;
    L9:
        a9 r10 = this.e;
        if (r7 == false) goto L12;
        i9 r11 = r10.a(r1, r6, r8);
    L19:
        if (r1 != null) goto L24;
        l5 r12 = this.c;
        if (r12 == null) goto L24;
        String r13 = this.d;
        Intrinsics.checkNotNullExpressionValue(r13, "TAG");
        r12.b(r13, "InMobiNative.getPrimaryView called with Non Native View.");
    L24:
        if (r11 == null) goto L27;
        r11.setNativeStrandAd(this.b);
    L27:
        if (r11 == null) goto L30;
        r11.setTag("InMobiAdView");
    L30:
        return r11;
    L12:
        r10.getClass();
        Intrinsics.checkNotNullParameter(r6, "parent");
        r10.o = r8;
        i9 r14 = r10.a(r1, r6);
        if (r10.n == true) goto L18;
        r8 r15 = r10.c.f;
        if (r14 == null) goto L18;
        if (r15 == null) goto L18;
        r10.a(r14, r6, r15);
    L18:
        r11 = r14;
        goto L19
    L5:
        r9 = r5.findViewWithTag("InMobiAdView");
        goto L7
    }

    @Override // com.inmobi.media.ye.a
    public void a() {
        this.e.b();
        super.a();
    }

    @Override // com.inmobi.media.a9.b
    public void a(@NotNull n9 r2) {
        Intrinsics.checkNotNullParameter(r2, "timerAsset");
        if (r2.j != 1) goto L6;
        this.b.a();
        return;
    }
}
