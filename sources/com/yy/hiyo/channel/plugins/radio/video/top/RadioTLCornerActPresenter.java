package com.yy.hiyo.channel.plugins.radio.video.top;

import android.view.View;
import com.yy.hiyo.channel.component.topact.ChannelTLCornerActPresenter;
import com.yy.hiyo.channel.plugins.radio.paidlive.OnPaidLiveChangedListener;
import com.yy.hiyo.channel.plugins.radio.w;
import com.yy.weight.YYPlaceHolderView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class RadioTLCornerActPresenter extends ChannelTLCornerActPresenter {
    public RadioTLCornerActPresenter() {
    }

    public static final /* synthetic */ com.yy.hiyo.channel.component.topact.f Gf(RadioTLCornerActPresenter r0) {
        return r0.vf();
    }

    public void Hf(boolean r2) {
        com.yy.hiyo.channel.component.topact.f r0 = vf();
        if (r0 == null) goto L6;
        r0.g0(r2);
        return;
    }

    @Override // com.yy.hiyo.channel.component.topact.ChannelTLCornerActPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        com.yy.hiyo.channel.component.topact.f r0 = vf();
        if (r0 == null) goto L6;
        r0.setViewVisibility(8);
        return;
    }

    @Override // com.yy.hiyo.channel.component.topact.ChannelTLCornerActPresenter, com.yy.hiyo.channel.cbase.context.e
    public void ta(@NotNull View r4) {
        Intrinsics.checkNotNullParameter(r4, "container");
        if ((r4 instanceof YYPlaceHolderView) == false) goto L8;
        YYPlaceHolderView r0 = (YYPlaceHolderView) r4;
        if (r0.f() == true) goto L8;
        Cf(new com.yy.hiyo.channel.component.topact.f(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext(), false));
        com.yy.hiyo.channel.component.topact.f r5 = vf();
        Intrinsics.e(r5);
        r0.c(r5);
    L14:
        Ff();
        Hf(com.yy.hiyo.channel.plugins.radio.i.a.a(getChannel()));
        new OnPaidLiveChangedListener((com.yy.hiyo.channel.cbase.context.c) getMvpContext(), new RadioTLCornerActPresenter$setContainer$1(this));
        return;
    L8:
        if (vf() != null) goto L14;
        if ((r4 instanceof com.yy.hiyo.channel.component.topact.f) == false) goto L14;
        if (ff() == false) goto L14;
        Cf(new com.yy.hiyo.channel.component.topact.f(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext(), false));
        w r1 = w.a;
        com.yy.hiyo.channel.component.topact.f r2 = vf();
        Intrinsics.e(r2);
        r1.b(r4, r2);
        goto L14
    }
}
