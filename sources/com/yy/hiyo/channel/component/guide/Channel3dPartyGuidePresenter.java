package com.yy.hiyo.channel.component.guide;

import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.guide.manager.LineQueueManager;
import com.yy.hiyo.mvp.base.h;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public class Channel3dPartyGuidePresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> {

    @NotNull
    private final j h;

    @Nullable
    private com.yy.hiyo.channel.guide.callback.a i;

    public Channel3dPartyGuidePresenter() {
        this.h = k.b(Channel3dPartyGuidePresenter$service$2.INSTANCE);
    }

    private final com.yy.hiyo.channel.guide.manager.b lf() {
        return (com.yy.hiyo.channel.guide.manager.b) this.h.getValue();
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(@NotNull com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        jf(r2);
        super.mo751if(r2);
    }

    public void jf(@NotNull com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        com.yy.hiyo.channel.guide.callback.a r3 = lf().hs();
        this.i = r3;
        if ((r3 instanceof LineQueueManager) == false) goto L6;
        Intrinsics.f(r3, "null cannot be cast to non-null type com.yy.hiyo.channel.guide.manager.LineQueueManager");
        ((LineQueueManager) r3).i(com.yy.hiyo.channel.guide.manager.c.a.j());
        return;
    }

    @Nullable
    protected final com.yy.hiyo.channel.guide.callback.a kf() {
        return this.i;
    }

    protected final void mf(@Nullable com.yy.hiyo.channel.guide.callback.a r1) {
        this.i = r1;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        com.yy.hiyo.channel.guide.callback.a r0 = this.i;
        if (r0 == null) goto L6;
        r0.onDestroy();
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }
}
