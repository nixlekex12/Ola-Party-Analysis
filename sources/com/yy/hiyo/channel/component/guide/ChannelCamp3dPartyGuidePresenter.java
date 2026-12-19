package com.yy.hiyo.channel.component.guide;

import com.yy.hiyo.channel.guide.manager.LineQueueManager;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class ChannelCamp3dPartyGuidePresenter extends Channel3dPartyGuidePresenter {

    @NotNull
    private final j j;

    public ChannelCamp3dPartyGuidePresenter() {
        this.j = k.b(ChannelCamp3dPartyGuidePresenter$service$2.INSTANCE);
    }

    private final com.yy.hiyo.channel.guide.manager.b lf() {
        return (com.yy.hiyo.channel.guide.manager.b) this.j.getValue();
    }

    @Override // com.yy.hiyo.channel.component.guide.Channel3dPartyGuidePresenter
    public void jf(@NotNull com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        mf(lf().hs());
        if ((kf() instanceof LineQueueManager) == false) goto L6;
        com.yy.hiyo.channel.guide.callback.a r3 = kf();
        Intrinsics.f(r3, "null cannot be cast to non-null type com.yy.hiyo.channel.guide.manager.LineQueueManager");
        ((LineQueueManager) r3).i(com.yy.hiyo.channel.guide.manager.c.a.c());
        return;
    }
}
