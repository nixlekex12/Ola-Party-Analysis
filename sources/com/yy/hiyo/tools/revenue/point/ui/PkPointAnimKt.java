package com.yy.hiyo.tools.revenue.point.ui;

import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.opensource.svgaplayer.SVGADynamicEntity;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.z;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.utils.a1;
import com.yy.hiyo.dyres.api.DyResLoader;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class PkPointAnimKt {
    private static final Bitmap a = null;

    public static final class a implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ Bitmap a;
        final /* synthetic */ SVGAImageView b;
        final /* synthetic */ int c;
        final /* synthetic */ Function0<Unit> d;
        final /* synthetic */ com.yy.weight.span.d e;
        final /* synthetic */ String f;
        final /* synthetic */ com.yy.hiyo.dyres.inner.d g;

        a(Bitmap r1, SVGAImageView r2, int r3, Function0<Unit> r4, com.yy.weight.span.d r5, String r6, com.yy.hiyo.dyres.inner.d r7) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.e = r5;
            this.f = r6;
            this.g = r7;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@Nullable Exception r4) {
            com.yy.base.logger.m.c("PkPointAnim", "play svga " + this.g.d() + ", res " + this.g.f() + " fail", r4, new Object[0]);
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@NotNull z r7) {
            Intrinsics.checkNotNullParameter(r7, "svga");
            SVGADynamicEntity r0 = new SVGADynamicEntity();
            Bitmap r1 = this.a;
            if (r1 == null) goto L12;
            com.yy.weight.span.d r3 = this.e;
            String r4 = this.f;
            if (r3 == null) goto L11;
            int r5 = r3.a;
            if (r5 <= 0) goto L11;
            int r6 = r3.b;
            if (r6 <= 0) goto L11;
            r1 = com.yy.base.memoryrecycle.b.f(r1, r5, r6, true);
        L11:
            Intrinsics.checkNotNullExpressionValue(r1, "if (size != null && size…                        }");
            r0.n(r1, r4);
        L12:
            com.opensource.svgaplayer.h r2 = new com.opensource.svgaplayer.h(r7, r0);
            this.b.setImageDrawable(r2);
            int r8 = this.c;
            if (r8 <= 0) goto L15;
            this.b.G(r8, true);
        L16:
            Function0<Unit> r9 = this.d;
            if (r9 == null) goto L20;
            r9.invoke();
            return;
        L20:
            return;
        L15:
            this.b.A();
            goto L16
        }
    }

    @SourceDebugExtension
    public static final class b implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ List<Integer> a;
        final /* synthetic */ List<String> b;
        final /* synthetic */ SVGAImageView c;
        final /* synthetic */ int d;
        final /* synthetic */ Function0<Unit> e;
        final /* synthetic */ com.yy.hiyo.dyres.inner.d f;

        b(List<Integer> r1, List<String> r2, SVGAImageView r3, int r4, Function0<Unit> r5, com.yy.hiyo.dyres.inner.d r6) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.e = r5;
            this.f = r6;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@Nullable Exception r4) {
            com.yy.base.logger.m.c("PkPointAnim", "play svga " + this.f.d() + ", res " + this.f.f() + " fail", r4, new Object[0]);
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@NotNull z r10) {
            Intrinsics.checkNotNullParameter(r10, "svga");
            SVGADynamicEntity r0 = new SVGADynamicEntity();
            int r3 = 0;
            if ((!this.a.isEmpty()) == false) goto L11;
            List<Integer> r1 = this.a;
            SVGAImageView r4 = this.c;
            List<String> r5 = this.b;
            Iterator<T> r2 = r1.iterator();
        L6:
            if (r2.hasNext() == false) goto L18;
            Object r6 = r2.next();
            int r7 = r3 + 1;
            if (r3 >= 0) goto L10;
            kotlin.collections.r.v();
        L10:
            Bitmap r8 = com.yy.base.memoryrecycle.b.l(r4.getResources(), ((Number) r6).intValue());
            Intrinsics.checkNotNullExpressionValue(r8, "decodeResource(resources, i)");
            r0.n(r8, r5.get(r3));
            r3 = r7;
        L18:
            this.c.setImageDrawable(new com.opensource.svgaplayer.h(r10, r0));
            int r11 = this.d;
            if (r11 <= 0) goto L21;
            this.c.G(r11, true);
        L22:
            Function0<Unit> r12 = this.e;
            if (r12 == null) goto L32;
            r12.invoke();
            return;
        L32:
            return;
        L21:
            this.c.A();
            goto L22
        L11:
            Iterator<T> r9 = this.b.iterator();
        L13:
            if (r9.hasNext() == false) goto L18;
            Object r13 = r9.next();
            int r14 = r3 + 1;
            if (r3 >= 0) goto L17;
            kotlin.collections.r.v();
        L17:
            Bitmap r15 = PkPointAnimKt.b();
            Intrinsics.checkNotNullExpressionValue(r15, "emptyBitmap");
            r0.n(r15, (String) r13);
            r3 = r14;
            goto L13
        }
    }

    static {
        a = com.yy.base.memoryrecycle.b.e(new int[]{0}, 1, 1, Bitmap.Config.ARGB_8888);
    }

    public static /* synthetic */ void a(int r0, View r1, int r2, ValueAnimator r3) {
        k(r0, r1, r2, r3);
    }

    public static final /* synthetic */ Bitmap b() {
        return a;
    }

    public static final void c(@NotNull SVGAImageView r12, @NotNull com.yy.hiyo.dyres.inner.d r13, @NotNull String r14, @Nullable Bitmap r15, @Nullable com.yy.weight.span.d r16, int r17, @Nullable Function0<Unit> r18) {
        Intrinsics.checkNotNullParameter(r12, "<this>");
        Intrinsics.checkNotNullParameter(r13, "resource");
        Intrinsics.checkNotNullParameter(r14, "key");
        DyResLoader.a.l(r12, r13, new a(r15, r12, r17, r18, r16, r14, r13), false);
    }

    public static final void d(@NotNull SVGAImageView r8, @NotNull com.yy.hiyo.dyres.inner.d r9, @NotNull String r10, @Nullable Integer r11, @Nullable com.yy.weight.span.d r12, int r13, @Nullable Function0<Unit> r14) {
        Intrinsics.checkNotNullParameter(r8, "<this>");
        Intrinsics.checkNotNullParameter(r9, "resource");
        Intrinsics.checkNotNullParameter(r10, "key");
        if (CommonExtensionsKt.o(r11) <= 0) goto L5;
        Resources r0 = r8.getResources();
        Intrinsics.e(r11);
        Bitmap r4 = com.yy.base.memoryrecycle.b.l(r0, r11.intValue());
    L6:
        c(r8, r9, r10, r4, r12, r13, r14);
        return;
    L5:
        r4 = a;
        goto L6
    }

    public static final void e(@NotNull final SVGAImageView r14, @NotNull final com.yy.hiyo.dyres.inner.d r15, @NotNull final String r16, @NotNull final String r17, final boolean r18, @Nullable final com.yy.weight.span.d r19, final int r20, @Nullable final Function0<Unit> r21) {
        Intrinsics.checkNotNullParameter(r14, "<this>");
        Intrinsics.checkNotNullParameter(r15, "resource");
        Intrinsics.checkNotNullParameter(r16, "key");
        Intrinsics.checkNotNullParameter(r17, RemoteMessageConst.Notification.ICON);
        final Function2<String, Function1<? super Bitmap, ? extends Unit>, Unit> r2 = new PkPointAnimKt$play$loadIcon$1(r14, r15);
        DyResLoader.a.l(r14, r15, new PkPointAnimKt$play$2(r18, r2, r17, r16, r14, r20, r21, r19, r15), false);
    }

    public static final void f(@NotNull SVGAImageView r9, @NotNull com.yy.hiyo.dyres.inner.d r10, @NotNull List<String> r11, @NotNull List<Integer> r12, int r13, @Nullable Function0<Unit> r14) {
        Intrinsics.checkNotNullParameter(r9, "<this>");
        Intrinsics.checkNotNullParameter(r10, "resource");
        Intrinsics.checkNotNullParameter(r11, "key");
        Intrinsics.checkNotNullParameter(r12, RemoteMessageConst.Notification.ICON);
        DyResLoader.a.l(r9, r10, new b(r12, r11, r9, r13, r14, r10), false);
    }

    public static /* synthetic */ void g(SVGAImageView r9, com.yy.hiyo.dyres.inner.d r10, String r11, Integer r12, com.yy.weight.span.d r13, int r14, Function0 r15, int r16, Object r17) {
        if ((r16 & 8) == 0) goto L5;
        com.yy.weight.span.d r6 = null;
    L7:
        if ((r16 & 16) == 0) goto L9;
        int r7 = -1;
    L11:
        if ((r16 & 32) == 0) goto L13;
        Function0 r8 = null;
    L14:
        d(r9, r10, r11, r12, r6, r7, r8);
        return;
    L13:
        r8 = r15;
        goto L14
    L9:
        r7 = r14;
        goto L11
    L5:
        r6 = r13;
        goto L7
    }

    public static /* synthetic */ void h(SVGAImageView r9, com.yy.hiyo.dyres.inner.d r10, String r11, String r12, boolean r13, com.yy.weight.span.d r14, int r15, Function0 r16, int r17, Object r18) {
        if ((r17 & 8) == 0) goto L5;
        boolean r5 = true;
    L7:
        if ((r17 & 16) == 0) goto L9;
        com.yy.weight.span.d r6 = null;
    L11:
        if ((r17 & 32) == 0) goto L13;
        int r7 = -1;
    L15:
        if ((r17 & 64) == 0) goto L17;
        Function0 r8 = null;
    L18:
        e(r9, r10, r11, r12, r5, r6, r7, r8);
        return;
    L17:
        r8 = r16;
        goto L18
    L13:
        r7 = r15;
        goto L15
    L9:
        r6 = r14;
        goto L11
    L5:
        r5 = r13;
        goto L7
    }

    public static /* synthetic */ void i(SVGAImageView r6, com.yy.hiyo.dyres.inner.d r7, List r8, List r9, int r10, Function0 r11, int r12, Object r13) {
        if ((r12 & 8) == 0) goto L5;
        int r4 = -1;
    L7:
        if ((r12 & 16) == 0) goto L9;
        r11 = null;
    L9:
        f(r6, r7, r8, r9, r4, r11);
        return;
    L5:
        r4 = r10;
        goto L7
    }

    public static final void j(@NotNull final View r5, @NotNull View r6) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.FROM);
        Intrinsics.checkNotNullParameter(r6, "giftIcon");
        int[] r1 = new int[2];
        a1.f().l(r5, true, r1);
        int[] r2 = new int[2];
        a1.f().l(r6, true, r2);
        final int r4 = r2[0] - r1[0];
        final int r7 = r2[1] - r1[1];
        ValueAnimator r0 = com.yy.base.ani.h.ofFloat(new float[]{0.0f, 1.0f});
        r0.addUpdateListener(new com.yy.hiyo.tools.revenue.point.ui.b(r4, r5, r7));
        r0.setInterpolator(new AccelerateDecelerateInterpolator());
        r0.setDuration(800);
        com.yy.base.ani.a.c(r0, r5, "");
        r0.start();
    }

    private static final void k(int r3, View r4, int r5, ValueAnimator r6) {
        Intrinsics.checkNotNullParameter(r4, "$from");
        Intrinsics.checkNotNullParameter(r6, "it");
        Object r7 = r6.getAnimatedValue();
        Intrinsics.f(r7, "null cannot be cast to non-null type kotlin.Float");
        float r8 = ((Float) r7).floatValue();
        float r0 = 1;
        r4.setTranslationX(r3 * r8);
        r4.setTranslationY((((r8 + r0) * (r8 - r0)) + r0) * r5);
        if (r8 <= 0.8f) goto L6;
        float r9 = (1.0f - r8) / 0.19999999f;
        r4.setScaleX(r9);
        r4.setScaleY(r9);
        return;
    }
}
