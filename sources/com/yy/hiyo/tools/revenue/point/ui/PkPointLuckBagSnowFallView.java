package com.yy.hiyo.tools.revenue.point.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.opensource.svgaplayer.SVGAImageView;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.extensions.ViewExtensionsKt;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.utils.w0;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.tools.revenue.point.GrabResult;
import java.util.Stack;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class PkPointLuckBagSnowFallView extends YYFrameLayout {

    @NotNull
    private final Stack<PkSnowFallItemView> a;
    private boolean b;

    @Nullable
    private SVGAImageView c;

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ Function0 a;
        final /* synthetic */ PkPointLuckBagSnowFallView b;
        final /* synthetic */ int c;

        public a(Function0 r1, PkPointLuckBagSnowFallView r2, int r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.invoke();
            PkPointLuckBagSnowFallView.hc(this.b, this.c, this.a);
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ PkPointLuckBagSnowFallView a;

        public b(PkPointLuckBagSnowFallView r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.yy.base.logger.m.l("PkPointLuckBagSnowFallView", "time out stop", new Object[0]);
            PkPointLuckBagSnowFallView.jc(this.a, true);
        }
    }

    @JvmOverloads
    public PkPointLuckBagSnowFallView(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public PkPointLuckBagSnowFallView(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        this.a = new Stack();
    }

    public /* synthetic */ PkPointLuckBagSnowFallView(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    public static final /* synthetic */ Stack gc(PkPointLuckBagSnowFallView r0) {
        return r0.a;
    }

    public static final /* synthetic */ void hc(PkPointLuckBagSnowFallView r0, int r1, Function0 r2) {
        r0.pc(r1, r2);
    }

    public static final /* synthetic */ void jc(PkPointLuckBagSnowFallView r0, boolean r1) {
        r0.b = r1;
    }

    public static final /* synthetic */ void lc(PkPointLuckBagSnowFallView r0, int[] r1) {
        r0.uc(r1);
    }

    public static final /* synthetic */ void mc(PkPointLuckBagSnowFallView r0, int[] r1, GrabResult r2) {
        r0.wc(r1, r2);
    }

    private final void pc(int r4, Function0<Unit> r5) {
        if (this.b == false) goto L6;
        com.yy.base.logger.m.l("PkPointLuckBagSnowFallView", "stop interval", new Object[0]);
        return;
    L6:
        com.yy.base.taskexecutor.u.X(new a(r5, this, r4), r4);
    }

    private final void uc(int[] r7) {
        com.yy.base.logger.m.l("PkPointLuckBagSnowFallView", "startGrabMissAnim " + r7[0] + ", " + r7[1], new Object[0]);
        YYSvgaImageView r0 = new YYSvgaImageView(getContext());
        float r3 = (float) 92;
        int r4 = w0.d(r3);
        addView(r0, w0.d(r3), w0.d(r3));
        r0.setLoops(1);
        r0.setTranslationX(r7[0] - (r4 / 2));
        r0.setTranslationY(r7[1]);
        com.yy.hiyo.dyres.inner.d r8 = com.yy.hiyo.tools.revenue.a.v;
        Intrinsics.checkNotNullExpressionValue(r8, "pk_point_miss");
        ViewExtensionsKt.k(r0, r8);
    }

    private final void wc(int[] r17, GrabResult r18) {
        com.yy.base.logger.m.l("PkPointLuckBagSnowFallView", "startGrabSuccessAnim " + r17[0] + ", " + r17[1] + ", " + r18, new Object[0]);
        YYSvgaImageView r6 = new YYSvgaImageView(getContext());
        int r0 = w0.d((float) 92);
        r6.setLoops(1);
        r6.setAutoPlay(false);
        r6.setTranslationX(((float) r17[0]) - ((float) (r0 / 2)));
        r6.setTranslationY((float) r17[1]);
        addView(r6, r0, r0);
        com.yy.hiyo.dyres.inner.d r7 = com.yy.hiyo.tools.revenue.a.u;
        Intrinsics.checkNotNullExpressionValue(r7, "pk_point_grab_sucess");
        PkPointAnimKt.h(r6, r7, "img_145", CommonExtensionsKt.C(r18.getRewards().get(0).getIcon(), 75, 75, false, 4, null), false, null, 0, null, 120, null);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void qc(int r3, @NotNull Function2<? super View, ? super Function1<? super GrabResult, Unit>, Unit> r4) {
        Intrinsics.checkNotNullParameter(r4, "onGrab");
        pc(600, new PkPointLuckBagSnowFallView$start$1(this, r4));
        YYSvgaImageView r5 = new YYSvgaImageView(getContext());
        com.yy.hiyo.dyres.inner.d r0 = com.yy.hiyo.tools.revenue.a.n;
        Intrinsics.checkNotNullExpressionValue(r0, "pk_point_box_bg");
        ViewExtensionsKt.k(r5, r0);
        addView(r5, -1, -1);
        this.c = r5;
        com.yy.base.taskexecutor.u.X(new b(this), r3);
    }

    public final void stop() {
        com.yy.base.logger.m.l("PkPointLuckBagSnowFallView", "stop", new Object[0]);
        this.b = true;
        this.a.clear();
        SVGAImageView r0 = this.c;
        if (r0 == null) goto L6;
        r0.I();
        return;
    }
}
