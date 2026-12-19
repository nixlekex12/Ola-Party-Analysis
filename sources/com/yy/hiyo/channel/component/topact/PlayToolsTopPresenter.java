package com.yy.hiyo.channel.component.topact;

import android.annotation.SuppressLint;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.component.announcement.NoticePresenter;
import com.yy.hiyo.festival.base.IFestivalModulePresenter;
import com.yy.weight.YYPlaceHolderView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class PlayToolsTopPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements com.yy.hiyo.channel.cbase.context.e {

    @NotNull
    private final String h;

    @SuppressLint({"StaticFieldLeak"})
    @Nullable
    private FrameLayout i;

    @SuppressLint({"StaticFieldLeak"})
    @Nullable
    private View j;

    public PlayToolsTopPresenter() {
        this.h = "PlayToolsTopPresenter";
    }

    private final YYFrameLayout kf() {
        return new YYFrameLayout(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext());
    }

    private final void nf() {
        if (B() != 22) goto L5;
        ((IFestivalModulePresenter) getPresenter(IFestivalModulePresenter.class)).kf();
    L5:
        ((NoticePresenter) getPresenter(NoticePresenter.class)).Ef();
    }

    public final void jf(@NotNull View r3) {
        Intrinsics.checkNotNullParameter(r3, "view");
        FrameLayout r0 = this.i;
        if (r0 != null) goto L6;
        this.j = r3;
        m.l(this.h, "addView set cache!", new Object[0]);
        return;
    L6:
        if (r0 == null) goto L8;
        r0.addView(r3);
    L8:
        FrameLayout r4 = this.i;
        if (r4 == null) goto L11;
        com.yy.weight.extensions.k.Y(r4);
    L11:
        nf();
        m.l(this.h, "addView", new Object[0]);
    }

    public final void lf(@NotNull View r3) {
        Intrinsics.checkNotNullParameter(r3, "view");
        if (r3.getParent() == null) goto L16;
        if (r3.getParent() == null) goto L16;
        if ((r3.getParent() instanceof ViewGroup) == false) goto L16;
        ViewParent r0 = r3.getParent();     // Catch: Exception -> L10
        Intrinsics.f(r0, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L10
        ((ViewGroup) r0).removeView(r3);     // Catch: Exception -> L10
    L10:
        e = move-exception;
        m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L16;
        throw e;
    L16:
        if (Intrinsics.c(this.j, r3) == false) goto L18;
        this.j = null;
    L18:
        FrameLayout r4 = this.i;
        if (r4 == null) goto L21;
        com.yy.weight.extensions.k.E(r4);
    L21:
        nf();
        m.l(this.h, "hideView", new Object[0]);
    }

    public final boolean mf() {
        FrameLayout r0 = this.i;
        if (r0 != null) goto L5;
        Boolean r1 = null;
    L11:
        return com.yy.appbase.extension.a.a(r1);
    L5:
        if (r0.getVisibility() != 0) goto L7;
        boolean r2 = true;
    L8:
        r1 = Boolean.valueOf(r2);
        goto L11
    L7:
        r2 = false;
        goto L8
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        if (ff() == false) goto L10;
        FrameLayout r0 = this.i;
        if (r0 == null) goto L7;
        r0.removeAllViews();
    L7:
        FrameLayout r1 = this.i;
        if (r1 == null) goto L10;
        com.yy.weight.extensions.k.E(r1);
    L10:
        this.j = null;
    }

    @Override // com.yy.hiyo.channel.cbase.context.e
    public void ta(@NotNull View r5) {
        Intrinsics.checkNotNullParameter(r5, "container");
        if ((r5 instanceof YYPlaceHolderView) == false) goto L13;
        YYPlaceHolderView r0 = (YYPlaceHolderView) r5;
        if (r0.f() == true) goto L13;
        if (this.i != null) goto L11;
        YYFrameLayout r6 = kf();
        this.i = r6;
        if (r6 == null) goto L11;
        com.yy.weight.extensions.k.E(r6);
    L11:
        FrameLayout r7 = this.i;
        Intrinsics.e(r7);
        r0.c(r7);
        m.l(this.h, "setContainer init", new Object[0]);
    L21:
        if (this.i == null) goto L29;
        View r8 = this.j;
        if (r8 == null) goto L30;
        Intrinsics.e(r8);
        jf(r8);
        FrameLayout r9 = this.i;
        if (r9 == null) goto L27;
        com.yy.weight.extensions.k.Y(r9);
    L27:
        this.j = null;
        m.l(this.h, "setContainer addView", new Object[0]);
        return;
    L30:
        return;
    L29:
        return;
    L13:
        if (ff() == true) goto L16;
        return;
    L16:
        if ((r5 instanceof FrameLayout) == false) goto L18;
        FrameLayout r10 = (FrameLayout) r5;
    L19:
        this.i = r10;
        m.l(this.h, "setContainer reuse", new Object[0]);
        goto L21
    L18:
        r10 = null;
        goto L19
    }
}
