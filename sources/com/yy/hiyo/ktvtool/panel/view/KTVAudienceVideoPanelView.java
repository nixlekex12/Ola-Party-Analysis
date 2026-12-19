package com.yy.hiyo.ktvtool.panel.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.channel.x2;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.weight.LoadingView;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class KTVAudienceVideoPanelView extends YYConstraintLayout implements com.yy.hiyo.channel.cbase.module.ktv.live.f {

    @Nullable
    private com.yy.hiyo.channel.cbase.module.ktv.live.e d;

    @Nullable
    private a f;
    private boolean g;

    @Nullable
    private View h;

    @NotNull
    private final com.yy.hiyo.ktvtool.databinding.h i;

    public interface a extends com.yy.hiyo.channel.cbase.module.ktv.base.c, com.yy.hiyo.ktvtool.panel.view.b {
        void M(@NotNull com.yy.hiyo.ktvtool.panel.a r1);

        void g(boolean r1);

        @Nullable
        Drawable i();
    }

    public static final class b implements com.yy.hiyo.ktvtool.panel.a {
        final /* synthetic */ boolean a;
        final /* synthetic */ boolean b;

        b(boolean r1, boolean r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.ktvtool.panel.a
        public void a(@NotNull com.yy.hiyo.ktvtool.base.bean.b r3) {
            Intrinsics.checkNotNullParameter(r3, "controlInfo");
            com.yy.hiyo.ktvtool.base.bean.l r0 = r3.e();
            if (this.a == false) goto L5;
        L8:
            boolean r1 = true;
        L9:
            r0.g(r1);
            r3.e().e(this.a);
            return;
        L5:
            if (this.b == true) goto L8;
            r1 = false;
            goto L9
        }
    }

    @JvmOverloads
    public KTVAudienceVideoPanelView(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public KTVAudienceVideoPanelView(@NotNull Context r3, @Nullable AttributeSet r4, int r5) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.ktvtool.databinding.h r8 = com.yy.hiyo.ktvtool.databinding.h.b(r7, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Lay…deoPanelBinding::inflate)");
        this.i = r8;
        if (com.yy.base.env.l.D() == true) goto L13;
        s3();
        return;
    L13:
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = com.yy.hiyo.ktvtool.databinding.h.b(r9, this);
        goto L7
    }

    public /* synthetic */ KTVAudienceVideoPanelView(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    public static /* synthetic */ void r3(KTVAudienceVideoPanelView r0) {
        t3(r0);
    }

    private final void s3() {
        if (this.g == true) goto L6;
        this.h = this.i.d;
        this.g = true;
        return;
    }

    private static final void t3(KTVAudienceVideoPanelView r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        a r2 = r1.f;
        Intrinsics.e(r2);
        r2.n();
    }

    @Override // com.yy.hiyo.channel.cbase.module.ktv.live.h
    public void I1(boolean r4) {
        boolean r1 = true;
        int r2 = 0;
        if (getVisibility() != 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 != r4) goto L9;
        r1 = false;
    L9:
        if (r4 == true) goto L12;
        r2 = 8;
    L12:
        setVisibility(r2);
        if (r1 == false) goto L18;
        a r3 = this.f;
        if (r3 == null) goto L18;
        r3.g(r4);
    L18:
        if (this.f == null) goto L22;
        if (r4 == false) goto L23;
        post(new g(this));
        return;
    L23:
        return;
    L22:
        return;
    L5:
        r0 = false;
        goto L6
    }

    @Override // com.yy.hiyo.channel.cbase.module.ktv.live.h
    public void S1(boolean r2) {
        s3();
        LoadingView r0 = this.i.c;
        if (r2 == false) goto L5;
        int r3 = 0;
    L6:
        r0.setVisibility(r3);
        return;
    L5:
        r3 = 8;
        goto L6
    }

    @Override // com.yy.hiyo.channel.cbase.module.ktv.live.a
    public void T2() {
    }

    @Override // com.yy.hiyo.channel.cbase.module.ktv.live.a
    public void Y(boolean r6, boolean r7) {
        a r0 = this.f;
        if (r0 == null) goto L6;
        r0.M(new b(r6, r7));
    L6:
        if (r6 == false) goto L21;
        a r1 = this.f;
        Drawable r2 = null;
        if (r1 == null) goto L10;
        Drawable r3 = r1.i();
    L11:
        if (r3 == null) goto L21;
        Context r4 = getContext();
        a r5 = this.f;
        if (r5 == null) goto L15;
        r2 = r5.i();
    L15:
        Bitmap r8 = com.yy.base.utils.e.f(r4, r2);
        if (r8 == null) goto L21;
        s3();
        GradientDrawable r9 = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0, r8.getPixel(r8.getWidth() / 2, r8.getHeight() / 2)});
        YYView r10 = this.i.b;
        if (r10 == null) goto L21;
        r10.setBackground(r9);
        goto L21
    L10:
        r3 = null;
    L21:
        if (r6 == false) goto L23;
        DyResLoader r11 = DyResLoader.a;
        YYSvgaImageView r12 = this.i.f;
        com.yy.hiyo.dyres.inner.d r13 = x2.A;
        Intrinsics.checkNotNullExpressionValue(r13, "ktv_sound_wave");
        r11.m(r12, r13, true);
        return;
    L23:
        YYSvgaImageView r14 = this.i.f;
        if (r14 == null) goto L28;
        r14.I();
        return;
    }

    @NotNull
    public final Point getAvatarPoint() {
        int[] r0 = new int[2];
        com.yy.weight.f.a.a(this, false, r0);
        return new Point(r0[0], r0[1]);
    }

    @Nullable
    public final a getOperator() {
        return this.f;
    }

    @Override // com.yy.hiyo.channel.cbase.module.ktv.live.h
    @NotNull
    public View getPlayView() {
        s3();
        View r0 = this.h;
        Intrinsics.e(r0);
        return r0;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.channel.cbase.module.ktv.live.h
    public void q() {
    }

    public final void setOperator(@Nullable a r1) {
        this.f = r1;
    }

    /* JADX INFO: renamed from: setPresenter, reason: avoid collision after fix types in other method */
    public void setPresenter2(@Nullable com.yy.hiyo.channel.cbase.module.ktv.live.e r1) {
        this.d = r1;
    }

    @Override // com.yy.appbase.basecontract.b
    public /* bridge */ /* synthetic */ void setPresenter(com.yy.hiyo.channel.cbase.module.ktv.live.e r1) {
        setPresenter2(r1);
    }

    public final void u3() {
        com.yy.hiyo.channel.cbase.module.ktv.live.e r0 = this.d;
        if (r0 == null) goto L6;
        r0.X8();
        return;
    }
}
