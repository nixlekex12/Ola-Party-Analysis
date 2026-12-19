package com.yy.hiyo.wallet.prop.gift.ui.mood;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import com.inmobi.commons.core.configs.CrashConfig;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.z;
import com.yy.appbase.resource.file.ResPersistUtils;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.e0;
import com.yy.base.utils.w0;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class MoodEffectViewContainer extends YYRelativeLayout {

    @NotNull
    public static final a b = null;
    private static final int c = 0;
    private static final int d = 0;
    private static final int f = 0;

    @NotNull
    private final YYSvgaImageView a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ MoodEffectViewContainer a;
        final /* synthetic */ k b;
        final /* synthetic */ YYSvgaImageView c;
        final /* synthetic */ com.yy.hiyo.wallet.prop.gift.ui.mood.a d;

        b(MoodEffectViewContainer r1, k r2, YYSvgaImageView r3, com.yy.hiyo.wallet.prop.gift.ui.mood.a r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        public static /* synthetic */ void a(com.yy.hiyo.wallet.prop.gift.ui.mood.a r0, k r1) {
            d(r0, r1);
        }

        public static /* synthetic */ void b(MoodEffectViewContainer r0, k r1, YYSvgaImageView r2, com.yy.hiyo.wallet.prop.gift.ui.mood.a r3) {
            c(r0, r1, r2, r3);
        }

        private static final void c(MoodEffectViewContainer r1, final k r2, YYSvgaImageView r3, final com.yy.hiyo.wallet.prop.gift.ui.mood.a r4) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            Intrinsics.checkNotNullParameter(r2, "$info");
            Intrinsics.checkNotNullParameter(r3, "$svgaView");
            Intrinsics.checkNotNullParameter(r4, "$iview");
            MoodEffectViewContainer.T(r1, r2, r3);
            u.W(new h(r4, r2));
        }

        private static final void d(com.yy.hiyo.wallet.prop.gift.ui.mood.a r1, k r2) {
            Intrinsics.checkNotNullParameter(r1, "$iview");
            Intrinsics.checkNotNullParameter(r2, "$info");
            r1.a(r2, true);
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@Nullable Exception r5) {
            m.c("FTGiftMoodView", "load svga fail", r5, new Object[0]);
            final MoodEffectViewContainer r6 = this.a;
            final k r0 = this.b;
            final YYSvgaImageView r1 = this.c;
            final com.yy.hiyo.wallet.prop.gift.ui.mood.a r2 = this.d;
            u.W(new g(r6, r0, r1, r2));
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@Nullable z r1) {
            this.c.A();
        }
    }

    public static final class c implements com.opensource.svgaplayer.e {
        final /* synthetic */ MoodEffectViewContainer a;
        final /* synthetic */ k b;
        final /* synthetic */ YYSvgaImageView c;
        final /* synthetic */ com.yy.hiyo.wallet.prop.gift.ui.mood.a d;

        c(MoodEffectViewContainer r1, k r2, YYSvgaImageView r3, com.yy.hiyo.wallet.prop.gift.ui.mood.a r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        public static /* synthetic */ void a(com.yy.hiyo.wallet.prop.gift.ui.mood.a r0, k r1) {
            f(r0, r1);
        }

        public static /* synthetic */ void c(MoodEffectViewContainer r0, k r1, YYSvgaImageView r2, com.yy.hiyo.wallet.prop.gift.ui.mood.a r3) {
            e(r0, r1, r2, r3);
        }

        private static final void e(MoodEffectViewContainer r1, final k r2, YYSvgaImageView r3, final com.yy.hiyo.wallet.prop.gift.ui.mood.a r4) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            Intrinsics.checkNotNullParameter(r2, "$info");
            Intrinsics.checkNotNullParameter(r3, "$svgaView");
            Intrinsics.checkNotNullParameter(r4, "$iview");
            MoodEffectViewContainer.T(r1, r2, r3);
            u.W(new j(r4, r2));
        }

        private static final void f(com.yy.hiyo.wallet.prop.gift.ui.mood.a r3, k r4) {
            Intrinsics.checkNotNullParameter(r3, "$iview");
            Intrinsics.checkNotNullParameter(r4, "$info");
            com.yy.hiyo.wallet.prop.gift.ui.mood.a.C2534a.a(r3, r4, false, 2, null);
        }

        @Override // com.opensource.svgaplayer.e
        public void b(int r1, double r2) {
        }

        @Override // com.opensource.svgaplayer.e
        public void d() {
        }

        @Override // com.opensource.svgaplayer.e
        public void onFinished() {
            final MoodEffectViewContainer r0 = this.a;
            final k r1 = this.b;
            final YYSvgaImageView r2 = this.c;
            final com.yy.hiyo.wallet.prop.gift.ui.mood.a r3 = this.d;
            u.W(new i(r0, r1, r2, r3));
        }

        @Override // com.opensource.svgaplayer.e
        public void onPause() {
        }
    }

    public static final class d implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ MoodEffectViewContainer a;

        d(MoodEffectViewContainer r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@Nullable Exception r4) {
            m.c("FTGiftMoodView", "load bgSvgaView fail", r4, new Object[0]);
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@Nullable z r1) {
            MoodEffectViewContainer.S(this.a).A();
        }
    }

    static {
        b = new a(null);
        c = w0.d(CrashConfig.DEFAULT_MAX_NO_OF_LINES);
        d = w0.d(300);
        f = w0.d(455);
    }

    @JvmOverloads
    public MoodEffectViewContainer(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public MoodEffectViewContainer(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        RelativeLayout.LayoutParams r5 = new RelativeLayout.LayoutParams(w0.i(), w0.i());
        r5.addRule(12);
        YYSvgaImageView r6 = new YYSvgaImageView(r2);
        this.a = r6;
        r6.setLoops(-1);
        addView(r6, r5);
    }

    public /* synthetic */ MoodEffectViewContainer(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    public static final /* synthetic */ YYSvgaImageView S(MoodEffectViewContainer r0) {
        return r0.a;
    }

    public static final /* synthetic */ void T(MoodEffectViewContainer r0, k r1, SVGAImageView r2) {
        r0.X(r1, r2);
    }

    private final YYSvgaImageView V(k r6) {
        int r0 = w0.d(r6.b().f());
        int r1 = w0.d(r6.b().b());
        RelativeLayout.LayoutParams r2 = new RelativeLayout.LayoutParams(c, d);
        r2.addRule(20);
        r2.addRule(12);
        r2.setMarginStart(r0);
        r2.bottomMargin = f - r1;
        YYSvgaImageView r3 = new YYSvgaImageView(getContext());
        r3.setLoops(1);
        if (r6.b().c() == true) goto L5;
    L7:
        addView(r3, r2);
        Y(r3, r6);
    L8:
        return r3;
    L5:
        if (e0.i() == true) goto L7;
        YYFrameLayout r4 = new YYFrameLayout(getContext());
        r4.addView(r3, new ViewGroup.LayoutParams(-1, -1));
        r3.setRotationY(180.0f);
        addView(r4, r2);
        Y(r4, r6);
        goto L8
    }

    private final void W(k r13) {
        if (this.a.m() == false) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(r13.a()) == true) goto L9;
        ResPersistUtils.l(this.a, ResPersistUtils.Dir.GIFT_SVGA, new com.yy.appbase.resource.file.e(r13.a(), "", null, -1, null, 16, null), new d(this));
        return;
    }

    private final void X(k r1, SVGAImageView r2) {
        if (r1.b().c() == false) goto L9;
        ViewParent r3 = r2.getParent();
        if ((r3 instanceof YYFrameLayout) == false) goto L7;
        YYFrameLayout r4 = (YYFrameLayout) r3;
    L8:
        removeView(r4);
        return;
    L7:
        r4 = null;
        goto L8
    L9:
        removeView(r2);
    }

    private final void Y(View r5, k r6) {
        float r0 = r6.b().d();
        if (e0.i() == false) goto L5;
        float r1 = c * r6.b().e();
    L6:
        r5.setPivotX(r1);
        r5.setPivotY(0.0f);
        if (e0.i() == false) goto L9;
        r0 = -r0;
    L9:
        r5.setRotation(r0);
        r5.setScaleX(r6.b().e());
        r5.setScaleY(r6.b().e());
        return;
    L5:
        r1 = 0.0f;
        goto L6
    }

    public final void U(@NotNull k r13, @NotNull com.yy.hiyo.wallet.prop.gift.ui.mood.a r14) {
        Intrinsics.checkNotNullParameter(r13, "info");
        Intrinsics.checkNotNullParameter(r14, "iview");
        YYSvgaImageView r0 = V(r13);
        if (com.yy.base.g.e == 1) goto L5;
        W(r13);
    L5:
        ResPersistUtils.m(r0, ResPersistUtils.Dir.GIFT_SVGA, new com.yy.appbase.resource.file.e(r13.c(), "", null, -1, null, 16, null), new b(this, r13, r0, r14), r13.d());
        r0.setCallback(new c(this, r13, r0, r14));
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.I();
    }
}
