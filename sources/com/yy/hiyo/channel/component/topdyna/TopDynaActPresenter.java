package com.yy.hiyo.channel.component.topdyna;

import android.annotation.SuppressLint;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.yy.appbase.abtest.ABConfig;
import com.yy.appbase.abtest.i;
import com.yy.appbase.abtest.newab.d;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.logger.m;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelTagItem;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.context.e;
import com.yy.hiyo.wallet.base.action.ActivityActionList;
import com.yy.weight.YYPlaceHolderView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class TopDynaActPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements e {

    @NotNull
    private final String h;

    @SuppressLint({"StaticFieldLeak"})
    @Nullable
    private c i;

    public TopDynaActPresenter() {
        this.h = "TopDynaActPresenter";
    }

    public static /* synthetic */ void jf(TopDynaActPresenter r0, ActivityActionList r1) {
        mf(r0, r1);
    }

    private final c kf() {
        FragmentActivity r1 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "mvpContext.context");
        return new c(r1);
    }

    private final boolean lf() {
        ABConfig<i> r0 = d.s0;
        if (r0.matchB() == false) goto L5;
    L8:
        return true;
    L5:
        if (r0.matchC() == true) goto L8;
        return false;
    }

    private final com.yy.hiyo.wallet.base.action.c m3() {
        ChannelDetailInfo r0 = getChannel().x().a1();
        if (r0 != null) goto L5;
        r0 = new ChannelDetailInfo();
    L5:
        ChannelTagItem r1 = r0.baseInfo.tag.getFirstTag();
        com.yy.hiyo.wallet.base.action.c r2 = new com.yy.hiyo.wallet.base.action.c("" + r1.getTagId(), r1.getName(), getChannel().T2().Eb(com.yy.appbase.account.b.n()));
        r2.m(getChannel().R2().yf().getMode());
        r2.k(getChannel().R2().yf().getPluginId());
        ChannelPluginData r3 = getChannel().R2().yf();
        Intrinsics.checkNotNullExpressionValue(r3, "channel.pluginService.curPluginData");
        r2.l(com.yy.hiyo.channel.base.bean.plugins.a.a(r3));
        r2.j(getChannel().t3().d4());
        return r2;
    }

    private static final void mf(TopDynaActPresenter r1, ActivityActionList r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        c r3 = r1.i;
        if (r3 == null) goto L6;
        r3.jc(r2);
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@NotNull com.yy.hiyo.channel.cbase.c r7, boolean r8) {
        Intrinsics.checkNotNullParameter(r7, "page");
        super.Fc(r7, r8);
        if (r8 == false) goto L5;
        return;
    L5:
        if (lf() == false) goto L9;
        com.yy.hiyo.wallet.base.action.c r2 = m3();
        ((com.yy.hiyo.wallet.base.e) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.e.class)).v4(getChannel().e(), r2, 42, new a(this), true);
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.e
    public void ta(@NotNull View r4) {
        Intrinsics.checkNotNullParameter(r4, "container");
        if ((r4 instanceof YYPlaceHolderView) == false) goto L11;
        YYPlaceHolderView r0 = (YYPlaceHolderView) r4;
        if (r0.f() == true) goto L11;
        if (this.i != null) goto L9;
        this.i = kf();
    L9:
        c r5 = this.i;
        Intrinsics.e(r5);
        r0.c(r5);
        m.l(this.h, "setContainer init", new Object[0]);
        return;
    L11:
        if (ff() == true) goto L14;
        return;
    L14:
        if ((r4 instanceof c) == false) goto L16;
        c r6 = (c) r4;
    L17:
        this.i = r6;
        m.l(this.h, "setContainer reuse", new Object[0]);
        return;
    L16:
        r6 = null;
        goto L17
    }
}
