package com.yy.hiyo.channel.module.recommend.v2.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.x1;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.channel.module.recommend.databinding.m2;
import com.yy.hiyo.channel.module.recommend.v;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.weight.extensions.k;
import com.yy.weight.image.CircleImageView;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class BigCardView extends AbstractCardView {

    @NotNull
    private final m2 i;
    private boolean j;

    @NotNull
    private final Runnable k;

    public static final class a extends com.yy.appbase.callback.g {
        final /* synthetic */ BigCardView a;

        a(BigCardView r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.g, com.opensource.svgaplayer.e
        public void onFinished() {
            if (BigCardView.t3(this.a) == true) goto L6;
            u.X(BigCardView.u3(this.a), 2000);
            return;
        }
    }

    @JvmOverloads
    public BigCardView(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public BigCardView(@NotNull Context r3, @Nullable AttributeSet r4, int r5) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        m2 r8 = m2.b(r7, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Vie…dBigCardBinding::inflate)");
        this.i = r8;
        v3();
        this.k = new com.yy.hiyo.channel.module.recommend.v2.widget.a(this);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = m2.b(r9, this);
        goto L7
    }

    public /* synthetic */ BigCardView(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    public static /* synthetic */ void s3(BigCardView r0) {
        y3(r0);
    }

    public static final /* synthetic */ boolean t3(BigCardView r0) {
        return r0.j;
    }

    public static final /* synthetic */ Runnable u3(BigCardView r0) {
        return r0.k;
    }

    private static final void y3(BigCardView r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        DyResLoader r0 = DyResLoader.a;
        YYSvgaImageView r4 = r3.i.g;
        com.yy.hiyo.dyres.inner.d r1 = v.f;
        Intrinsics.checkNotNullExpressionValue(r1, "bg_official_recommend");
        r0.m(r4, r1, true);
    }

    public void B3() {
        this.j = true;
        u.Y(this.k);
        if (this.i.g.m() == false) goto L6;
        this.i.g.I();
        return;
    }

    @Override // com.yy.hiyo.channel.module.recommend.v2.widget.AbstractCardView, com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.channel.module.recommend.v2.widget.AbstractCardView
    public void r3(@NotNull com.yy.appbase.recommend.bean.f r4) {
        Intrinsics.checkNotNullParameter(r4, "channel");
        super.r3(r4);
        String r5 = getParseChannelTypeUseCase().a(r4.getPluginType(), r4.getGid());
        if (CommonExtensionsKt.k(r5) == false) goto L5;
        YYTextView r0 = this.i.m;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.tvChannelTypeView");
        k.Y(r0);
        this.i.m.setText(" · " + r5);
    L6:
        this.i.g.setCallback(new a(this));
        return;
    L5:
        YYTextView r6 = this.i.m;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.tvChannelTypeView");
        k.E(r6);
        goto L6
    }

    public void v3() {
        CircleImageView r0 = this.i.f;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.ivAnchorAvatar");
        setOwnerAvatarView(r0);
        YYTextView r1 = this.i.o;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.tvNum");
        setNumView(r1);
        setChannelNameView(this.i.l);
        k.H(getNumView());
    }

    public void w3() {
        this.j = false;
        u.W(this.k);
    }

    public final void z3(@Nullable String r5, @Nullable String r6) {
        boolean r0 = false;
        if (r5 != null) goto L5;
    L8:
        boolean r2 = true;
    L10:
        if (r2 == false) goto L17;
        if (r6 != null) goto L13;
    L14:
        r0 = true;
    L15:
        if (r0 == false) goto L17;
        View r7 = this.i.k;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.topRightLabelContainer");
    L25:
        k.E(r7);
        return;
    L13:
        if (r6.length() != 0) goto L15;
    L17:
        YYLinearLayout r1 = this.i.k;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.topRightLabelContainer");
        k.Y(r1);
        if (CommonExtensionsKt.k(r5) == false) goto L20;
        RecycleImageView r3 = this.i.i;
        Intrinsics.checkNotNullExpressionValue(r3, "renderTopLeftLabel$lambda$1");
        k.Y(r3);
        com.yy.base.imageloader.g.Q(r3, r5 + x1.s(14));
    L22:
        if (CommonExtensionsKt.k(r6) == false) goto L24;
        YYTextView r8 = this.i.n;
        Intrinsics.checkNotNullExpressionValue(r8, "renderTopLeftLabel$lambda$2");
        k.Y(r8);
        r8.setText(r6);
        return;
    L24:
        r7 = this.i.n;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.tvLabel");
        goto L25
    L20:
        RecycleImageView r9 = this.i.i;
        Intrinsics.checkNotNullExpressionValue(r9, "binding.ivLabel");
        k.E(r9);
        goto L22
    L5:
        if (r5.length() == 0) goto L8;
        r2 = false;
        goto L10
    }
}
