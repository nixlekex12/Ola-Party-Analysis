package com.yy.hiyo.ktvtool.panel.view;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.yy.appbase.extensions.ViewExtensionsKt;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.channel.x2;
import com.yy.hiyo.dyres.api.DyResLoader;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class KTVSingerVideoPanelView extends YYConstraintLayout implements com.yy.hiyo.channel.cbase.module.ktv.live.d {
    public com.yy.hiyo.ktvtool.panel.j d;

    @Nullable
    private com.yy.hiyo.channel.cbase.module.ktv.live.c f;

    @Nullable
    private ViewGroup g;

    @Nullable
    private a h;

    @NotNull
    private final com.yy.hiyo.ktvtool.databinding.l i;

    public interface a extends com.yy.hiyo.ktvtool.panel.view.b {
        void g(boolean r1);
    }

    public static final class b implements com.yy.hiyo.ktvtool.panel.a {
        final /* synthetic */ boolean a;

        b(boolean r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.ktvtool.panel.a
        public void a(@NotNull com.yy.hiyo.ktvtool.base.bean.b r2) {
            Intrinsics.checkNotNullParameter(r2, "controlInfo");
            r2.e().e(this.a);
        }
    }

    public static final class c implements com.yy.hiyo.ktvtool.panel.a {
        final /* synthetic */ boolean a;

        c(boolean r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.ktvtool.panel.a
        public void a(@NotNull com.yy.hiyo.ktvtool.base.bean.b r3) {
            Intrinsics.checkNotNullParameter(r3, "controlInfo");
            r3.e().f(this.a);
            r3.e().h(true);
        }
    }

    @JvmOverloads
    public KTVSingerVideoPanelView(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public KTVSingerVideoPanelView(@NotNull Context r3, @Nullable AttributeSet r4, int r5) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.ktvtool.databinding.l r8 = com.yy.hiyo.ktvtool.databinding.l.b(r7, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Lay…oPreviewBinding::inflate)");
        this.i = r8;
        if (com.yy.base.env.l.D() == true) goto L13;
        t3();
        return;
    L13:
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = com.yy.hiyo.ktvtool.databinding.l.b(r9, this);
        goto L7
    }

    public /* synthetic */ KTVSingerVideoPanelView(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    public static /* synthetic */ void r3(KTVSingerVideoPanelView r0) {
        u3(r0);
    }

    public static /* synthetic */ void s3(KTVSingerVideoPanelView r0) {
        v3(r0);
    }

    private final void t3() {
        if (this.g != null) goto L6;
        this.g = new YYFrameLayout(getContext());
        ViewGroup.LayoutParams r0 = new ViewGroup.LayoutParams(-1, -1);
        addView(this.g, 0, r0);
        return;
    }

    private static final void u3(KTVSingerVideoPanelView r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        ViewGroup r0 = r3.g;
        if (r0 == null) goto L5;
        ViewParent r1 = r0.getParent();
    L7:
        if (Intrinsics.c(r1, r3) == true) goto L25;
        ViewGroup r2 = r3.g;
        if (r2 != null) goto L11;
    L21:
        r3.addView(r3.g, 0);
        return;
    L11:
        if (r2.getParent() == null) goto L21;
        if ((r2.getParent() instanceof ViewGroup) == false) goto L21;
        ViewParent r4 = r2.getParent();     // Catch: Exception -> L16
        Intrinsics.f(r4, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L16
        ((ViewGroup) r4).removeView(r2);     // Catch: Exception -> L16
    L16:
        e = move-exception;
        com.yy.base.logger.m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L21;
        throw e;
    L25:
        return;
    L5:
        r1 = null;
        goto L7
    }

    private static final void v3(KTVSingerVideoPanelView r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        a r2 = r1.h;
        if (r2 == null) goto L6;
        r2.n();
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.module.ktv.live.j
    public void B0() {
        U1(false);
    }

    @Override // com.yy.hiyo.channel.cbase.module.ktv.live.j
    public void G(boolean r1, boolean r2) {
    }

    @Override // com.yy.hiyo.channel.cbase.module.ktv.live.j
    public void J() {
        ViewGroup r0 = this.g;
        if (r0 == null) goto L6;
        removeView(r0);
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.module.ktv.live.d
    public void Q2(boolean r2, boolean r3) {
        getPanelPresenter().P2(new c(r2));
    }

    @Override // com.yy.hiyo.channel.cbase.module.ktv.live.j
    public void U1(boolean r7) {
        if (getVisibility() != 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == r7) goto L8;
        boolean r1 = true;
    L9:
        if (r7 == false) goto L11;
        int r3 = 0;
    L12:
        setVisibility(r3);
        if (r7 == true) goto L15;
        J();
    L15:
        getPanelPresenter().P2(new b(r7));
        if (r1 == false) goto L20;
        a r2 = this.h;
        if (r2 == null) goto L20;
        r2.g(r7);
    L20:
        if (r7 == false) goto L27;
        if (getPanelPresenter().Z0() == null) goto L27;
        Bitmap r4 = com.yy.base.utils.e.f(getContext(), getPanelPresenter().Z0());
        if (r4 == null) goto L27;
        int r5 = r4.getPixel(r4.getWidth() / 2, r4.getHeight() / 2);
        this.i.b.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0, r5}));
    L27:
        if (ViewExtensionsKt.g(this.i.c) == true) goto L31;
        if (r7 == false) goto L30;
        DyResLoader r8 = DyResLoader.a;
        YYSvgaImageView r6 = this.i.c;
        com.yy.hiyo.dyres.inner.d r9 = x2.A;
        Intrinsics.checkNotNullExpressionValue(r9, "ktv_sound_wave");
        r8.m(r6, r9, true);
        goto L31
    L30:
        this.i.c.I();
    L31:
        post(new x(this));
        return;
    L11:
        r3 = 8;
        goto L12
    L8:
        r1 = false;
        goto L9
    L5:
        r0 = false;
        goto L6
    }

    @Override // com.yy.hiyo.channel.cbase.module.ktv.live.a
    public void Y(boolean r1, boolean r2) {
    }

    @Override // com.yy.hiyo.channel.cbase.module.ktv.live.j
    @NotNull
    public Activity getActivityContext() {
        Context r0 = getContext();
        Intrinsics.f(r0, "null cannot be cast to non-null type android.app.Activity");
        return (Activity) r0;
    }

    @NotNull
    public final Point getAvatarPoint() {
        int[] r0 = new int[2];
        com.yy.weight.f.a.a(this, false, r0);
        return new Point(r0[0], r0[1]);
    }

    @NotNull
    public final com.yy.hiyo.ktvtool.panel.j getPanelPresenter() {
        com.yy.hiyo.ktvtool.panel.j r0 = this.d;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("panelPresenter");
        return null;
    }

    @Override // com.yy.hiyo.channel.cbase.module.ktv.live.j
    @NotNull
    public ViewGroup getPreviewView() {
        t3();
        ViewGroup r0 = this.g;
        if (r0 == null) goto L10;
        if (r0 == null) goto L6;
        ViewParent r1 = r0.getParent();
    L8:
        if (Intrinsics.c(r1, this) == true) goto L10;
        post(new y(this));
        goto L10
    L6:
        r1 = null;
    L10:
        ViewGroup r2 = this.g;
        Intrinsics.e(r2);
        return r2;
    }

    @Nullable
    public final a getSingerVideoCallback() {
        return this.h;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setPanelPresenter(@NotNull com.yy.hiyo.ktvtool.panel.j r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.d = r2;
    }

    @Override // com.yy.hiyo.channel.cbase.module.ktv.live.d
    public void setPresenter(@NotNull com.yy.hiyo.channel.cbase.module.ktv.live.c r2) {
        Intrinsics.checkNotNullParameter(r2, "presenter");
        this.f = r2;
    }

    public final void setSingerVideoCallback(@Nullable a r1) {
        this.h = r1;
    }
}
