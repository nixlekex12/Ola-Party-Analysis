package com.yy.hiyo.festival.screen.room;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import com.live.party.R;
import com.yy.appbase.abtest.ABConfig;
import com.yy.appbase.abtest.i;
import com.yy.appbase.abtest.newab.d;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.cbase.c;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.context.e;
import com.yy.hiyo.channel.component.topact.PlayToolsTopPresenter;
import com.yy.hiyo.channel.plugins.festival.databinding.f;
import com.yy.hiyo.festival.base.b;
import com.yy.weight.YYPlaceHolderView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class ScreenEditPresenter extends BaseChannelPresenter<c, com.yy.hiyo.channel.cbase.context.c<c>> implements e {

    @Nullable
    private f h;

    public ScreenEditPresenter() {
    }

    public static /* synthetic */ void jf(ScreenEditPresenter r0, View r1) {
        lf(r0, r1);
    }

    private final boolean kf() {
        ABConfig<i> r0 = d.s0;
        if (r0.matchB() == false) goto L5;
    L8:
        return true;
    L5:
        if (r0.matchC() == true) goto L8;
        return false;
    }

    private static final void lf(ScreenEditPresenter r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        ((com.yy.hiyo.festival.base.a) ServiceManagerProxy.getService(com.yy.hiyo.festival.base.a.class)).Xa(new b(r1.e()));
    }

    public final void mf() {
        int r1 = 0;
        if (kf() == false) goto L5;
        boolean r0 = false;
    L6:
        f r2 = this.h;
        if (r2 == null) goto L9;
        YYLinearLayout r3 = r2.b();
    L10:
        if (r3 != null) goto L13;
        return;
    L13:
        if (getChannel().t3().O(com.yy.appbase.account.b.n()) == false) goto L16;
        if (r0 == true) goto L16;
        boolean r4 = true;
    L17:
        if (r4 == true) goto L20;
        r1 = 8;
    L20:
        r3.setVisibility(r1);
        return;
    L16:
        r4 = false;
        goto L17
    L9:
        r3 = null;
        goto L10
    L5:
        r0 = ((PlayToolsTopPresenter) getPresenter(PlayToolsTopPresenter.class)).mf();
        goto L6
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.base.service.d1.m
    public void onMyRoleChanged(@Nullable String r1, int r2) {
        mf();
    }

    @Override // com.yy.hiyo.channel.cbase.context.e
    public void ta(@NotNull View r5) {
        Intrinsics.checkNotNullParameter(r5, "container");
        if ((r5 instanceof YYPlaceHolderView) == false) goto L22;
        YYPlaceHolderView r6 = (YYPlaceHolderView) r5;
        Context r1 = r6.getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "container.context");
        LayoutInflater r2 = LayoutInflater.from(r1);     // Catch: Exception -> L7
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L7
        f r0 = f.c(r2);     // Catch: Exception -> L7
    L9:
        this.h = r0;
        if (kf() == false) goto L18;
        f r3 = this.h;
        if (r3 == null) goto L14;
        YYLinearLayout r4 = r3.b();
    L15:
        if (r4 == null) goto L18;
        r4.setBackground(x0.e(R.drawable.fes_edit_new_bg));
        goto L18
    L14:
        r4 = null;
    L18:
        f r7 = this.h;
        Intrinsics.e(r7);
        YYLinearLayout r8 = r7.b();
        Intrinsics.checkNotNullExpressionValue(r8, "binding!!.root");
        r6.c(r8);
        f r9 = this.h;
        Intrinsics.e(r9);
        r9.b().setOnClickListener(new a(this));
        mf();
        return;
    L7:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r1, e);
        LayoutInflater r10 = LayoutInflater.from(r1);
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
        r0 = f.c(r10);
        goto L9
    }
}
