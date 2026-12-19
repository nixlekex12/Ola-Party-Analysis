package com.yy.hiyo.channel.component.bottombar.v2.add.share;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.plugins.family.base.n;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class ShareGroupPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> {

    @NotNull
    private final j h;

    public ShareGroupPresenter() {
        this.h = k.b(new ShareGroupPresenter$shareGroupPanel$2(this));
    }

    private final ShareGroupPanel jf() {
        return (ShareGroupPanel) this.h.getValue();
    }

    public final void kf(@NotNull com.yy.hiyo.channel.plugins.family.base.c r4) {
        Intrinsics.checkNotNullParameter(r4, "familyInfo");
        ((n) ServiceManagerProxy.getService(n.class)).Lq(getChannel(), r4, ef());
    }

    public final void lf() {
        jf().a0(ef());
    }
}
