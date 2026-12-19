package com.yy.hiyo.channel.cbase.context;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.logger.m;
import com.yy.base.utils.p1;
import com.yy.framework.core.ui.t;
import com.yy.framework.service.h;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.bean.q;
import com.yy.hiyo.channel.base.service.e0;
import com.yy.hiyo.channel.cbase.c;
import com.yy.hiyo.channel.cbase.model.bean.RoomData;
import com.yy.hiyo.mvp.base.PageMvpContext;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public class ChannelPageContext<PAGE extends com.yy.hiyo.channel.cbase.c> extends PageMvpContext implements c<PAGE> {
    private static int u;
    private final ChannelPagePresenterLifeDispatcher l;
    private final e0 m;
    private final com.yy.hiyo.mvp.base.b<q> n;
    private final EnterParam o;
    private com.yy.hiyo.channel.cbase.context.pagelifecycle.c p;

    @NonNull
    private final RoomData q;

    @NonNull
    private final h r;
    private com.yy.framework.core.ui.dialog.frame.h s;
    public int t;

    static {
    }

    public ChannelPageContext(@NonNull e0 r6, @NonNull EnterParam r7) {
        super(((com.yy.appbase.service.h) ServiceManagerProxy.getService(com.yy.appbase.service.h.class)).mN().getContext(), "FTVoiceRoom ChannelPageContext");
        this.r = ((com.yy.appbase.service.h) ServiceManagerProxy.getService(com.yy.appbase.service.h.class)).mN();
        this.m = r6;
        this.t = r6.R2().yf().mode;
        this.n = (com.yy.hiyo.mvp.base.b) r6.L2();
        this.o = r7;
        ChannelPagePresenterLifeDispatcher r0 = new ChannelPagePresenterLifeDispatcher();
        this.l = r0;
        r0.h(d());
        u++;
        RoomData r1 = g(Nd());
        this.q = r1;
        if (r1 == null) goto L7;
        m.l("FTVoiceRoom ChannelPageContext", "init:%d", new Object[]{Integer.valueOf(u)});
        return;
    L7:
        throw new IllegalStateException(p1.o("roomData is null, channel %s, pluginData %s, enterParam %s, context %s", new Object[]{r6.e(), r6.R2().yf(), r7, this}));
    }

    @Override // com.yy.hiyo.channel.cbase.context.c
    public com.yy.hiyo.channel.cbase.context.pagelifecycle.c E5() {
        return this.p;
    }

    @Override // com.yy.hiyo.channel.cbase.context.c
    public EnterParam F7() {
        return this.o;
    }

    @Override // com.yy.hiyo.channel.cbase.context.c
    public com.yy.hiyo.mvp.base.b<q> L2() {
        return this.n;
    }

    @Override // com.yy.hiyo.channel.cbase.context.c
    public void MC() {
        d().k();
    }

    @Override // com.yy.hiyo.channel.cbase.context.c
    public ChannelPluginData Nd() {
        return getChannel().R2().yf();
    }

    protected RoomData g(ChannelPluginData r3) {
        return (RoomData) r3.getExt("voiceroom", new RoomData());
    }

    @Override // com.yy.hiyo.channel.cbase.context.c
    @NotNull
    public e0 getChannel() {
        return this.m;
    }

    @Override // com.yy.hiyo.mvp.base.PageMvpContext, com.yy.hiyo.mvp.base.h
    @NotNull
    public /* bridge */ /* synthetic */ Context getContext() {
        return getContext();
    }

    @Override // com.yy.hiyo.mvp.base.PageMvpContext, com.yy.hiyo.mvp.base.h
    @NotNull
    public FragmentActivity getContext() {
        return this.r.getActivity();
    }

    @Override // com.yy.hiyo.channel.cbase.context.c
    public com.yy.framework.core.ui.dialog.frame.h getDialogLinkManager() {
        if (this.s != null) goto L6;
        this.s = new com.yy.framework.core.ui.dialog.frame.h(this.r.getActivity());
    L6:
        return this.s;
    }

    @Override // com.yy.hiyo.channel.cbase.context.c
    public com.yy.framework.core.m getEnv() {
        return this.r;
    }

    @Override // com.yy.hiyo.channel.cbase.context.c
    public /* synthetic */ c0 getServiceManager() {
        return b.b(this);
    }

    @NonNull
    public RoomData h() {
        return this.q;
    }

    @Override // com.yy.hiyo.channel.cbase.context.c
    public void hA(PAGE r4) {
        m.l("FTVoiceRoom ChannelPageContext", "onViewDetach page: %s", new Object[]{r4});
        this.l.f(r4);
    }

    @Override // com.yy.hiyo.channel.cbase.context.c
    public void ky(com.yy.hiyo.channel.cbase.context.pagelifecycle.c r1) {
        this.p = r1;
    }

    @Override // com.yy.hiyo.channel.cbase.context.c
    public /* synthetic */ t n0() {
        return b.a(this);
    }

    @Override // com.yy.hiyo.mvp.base.PageMvpContext, com.yy.hiyo.mvp.base.h
    public void onDestroy() {
        super.onDestroy();
        int r0 = u - 1;
        u = r0;
        m.l("FTVoiceRoom ChannelPageContext", "onDestroy:%d", new Object[]{Integer.valueOf(r0)});
        this.l.d();
        com.yy.hiyo.mvp.base.b<q> r1 = this.n;
        if (r1 == null) goto L6;
        r1.f();
    L6:
        if (getDialogLinkManager() == null) goto L9;
        getDialogLinkManager().a();
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.c
    public void tF(PAGE r4) {
        m.l("FTVoiceRoom ChannelPageContext", "onViewAttach page: %s", new Object[]{r4});
        this.l.e(r4);
    }
}
