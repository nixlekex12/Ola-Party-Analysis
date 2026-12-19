package com.yy.hiyo.channel.plugins.innerpk.pk.top;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.h0;
import com.yy.hiyo.channel.plugins.audiopk.pk.top.PkTopPresenter;
import com.yy.hiyo.channel.plugins.audiopk.pk.top.PkTopView;
import com.yy.hiyo.channel.plugins.audiopk.room.AudioPkContext;
import com.yy.webservice.WebEnvSettings;
import com.yy.weight.YYPlaceHolderView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class InnerPkTopPresenter extends PkTopPresenter {
    public InnerPkTopPresenter() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.channel.plugins.audiopk.pk.top.PkTopPresenter, com.yy.hiyo.channel.cbase.context.e
    public void ta(@NotNull View r4) {
        Intrinsics.checkNotNullParameter(r4, "container");
        if ((r4 instanceof YYPlaceHolderView) == true) goto L5;
        return;
    L5:
        FragmentActivity r1 = ((AudioPkContext) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "mvpContext.context");
        yf(new a(r1));
        PkTopView r0 = rf();
        Intrinsics.e(r0);
        ((YYPlaceHolderView) r4).c(r0);
        PkTopView r5 = rf();
        Intrinsics.e(r5);
        r5.O3(getMvpContext(), this);
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.pk.top.PkTopPresenter
    public void zf() {
        WebEnvSettings r0 = new WebEnvSettings();
        r0.url = UriProvider.t0();
        r0.disablePullRefresh = true;
        c0 r1 = ServiceManagerProxy.d();
        if (r1 == null) goto L8;
        h0 r2 = (h0) r1.U(h0.class);
        if (r2 == null) goto L9;
        r2.loadUrl(r0);
        return;
    L9:
        return;
    }
}
