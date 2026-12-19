package com.yy.hiyo.channel.component.channelbg;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import android.view.View;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.z;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.framework.core.ui.svga.i;
import com.yy.hiyo.channel.cbase.c;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.context.e;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.extensions.k;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class ChannelSvgaBgPresenter extends BaseChannelPresenter<c, com.yy.hiyo.channel.cbase.context.c<c>> implements e {

    @SuppressLint({"StaticFieldLeak"})
    @Nullable
    private SVGAImageView h;

    @Nullable
    private Boolean i;

    public static final class a implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ ChannelSvgaBgPresenter a;

        a(ChannelSvgaBgPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@NotNull Exception r2) {
            Intrinsics.checkNotNullParameter(r2, "e");
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@Nullable z r1) {
            if (r1 == null) goto L7;
            SVGAImageView r2 = ChannelSvgaBgPresenter.jf(this.a);
            if (r2 == null) goto L8;
            r2.A();
            return;
        L8:
            return;
        }
    }

    public ChannelSvgaBgPresenter() {
        this.i = Boolean.FALSE;
    }

    public static final /* synthetic */ SVGAImageView jf(ChannelSvgaBgPresenter r0) {
        return r0.h;
    }

    private final void kf(YYPlaceHolderView r3) {
        if (this.h != null) goto L5;
        YYSvgaImageView r0 = new YYSvgaImageView(r3.getContext());
        this.h = r0;
        r0.setLoops(0);
    L5:
        SVGAImageView r1 = this.h;
        Intrinsics.e(r1);
        r3.c(r1);
    }

    public static /* synthetic */ void mf(ChannelSvgaBgPresenter r0, String r1, Boolean r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        r0.lf(r1, r2);
    }

    public final void lf(@Nullable String r2, @Nullable Boolean r3) {
        if (TextUtils.isEmpty(r2) == false) goto L5;
        return;
    L5:
        if (this.h == null) goto L17;
        if (r3 == null) goto L9;
    L11:
        this.i = r3;
        SVGAImageView r4 = this.h;
        if (r4 == null) goto L14;
        k.Y(r4);
    L14:
        i.l(this.h, r2, new a(this));
        return;
    L9:
        if (com.yy.appbase.extension.a.a(this.i) == false) goto L11;
        return;
    }

    public final void nf() {
        SVGAImageView r0 = this.h;
        if (r0 == null) goto L5;
        r0.I();
        k.E(r0);
    L5:
        this.i = Boolean.FALSE;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        SVGAImageView r0 = this.h;
        if (r0 == null) goto L5;
        r0.I();
    L5:
        this.h = null;
    }

    @Override // com.yy.hiyo.channel.cbase.context.e
    public void ta(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "container");
        if ((r2 instanceof YYPlaceHolderView) == false) goto L6;
        kf((YYPlaceHolderView) r2);
        return;
    L6:
        if (this.h == null) goto L8;
        return;
    L8:
        if ((r2 instanceof SVGAImageView) == false) goto L13;
        this.h = (SVGAImageView) r2;
        return;
    }
}
