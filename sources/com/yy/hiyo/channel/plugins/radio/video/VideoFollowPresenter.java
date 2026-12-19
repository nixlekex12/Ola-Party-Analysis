package com.yy.hiyo.channel.plugins.radio.video;

import com.live.party.R;
import com.yy.appbase.data.relation.RelationInfo;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.utils.d1;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.cbase.tools.IRevenueToolsModulePresenter;
import com.yy.hiyo.channel.module.follow.FollowPresenter;
import java.util.Calendar;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class VideoFollowPresenter extends FollowPresenter {

    @NotNull
    public static final a v = null;

    @NotNull
    private final String r;

    @NotNull
    private final String s;
    private boolean t;

    @NotNull
    private final kotlin.j u;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        v = new a(null);
    }

    public VideoFollowPresenter() {
        this.r = "last_follow_time_millis";
        this.s = "follow_times";
        this.t = true;
        this.u = kotlin.k.b(new VideoFollowPresenter$mGiftBroadcastCallback$2(this));
    }

    public static final /* synthetic */ void Af(VideoFollowPresenter r0) {
        r0.Df();
    }

    private final com.yy.hiyo.channel.cbase.tools.f Bf() {
        return (com.yy.hiyo.channel.cbase.tools.f) this.u.getValue();
    }

    private final void Cf() {
        IRevenueToolsModulePresenter r0 = (IRevenueToolsModulePresenter) getPresenter(IRevenueToolsModulePresenter.class);
        if (r0 == null) goto L6;
        r0.H0(Bf());
        return;
    }

    private final void Df() {
        boolean r0 = false;
        this.t = false;
        c0 r1 = ServiceManagerProxy.d();
        if (r1 == null) goto L7;
        com.yy.hiyo.relation.base.a r2 = (com.yy.hiyo.relation.base.a) r1.U(com.yy.hiyo.relation.base.a.class);
        if (r2 == null) goto L7;
        RelationInfo r3 = r2.zE(this.l);
    L9:
        if (r3 != null) goto L11;
    L13:
        if (r0 == false) goto L16;
        yf(x0.k(R.string.channel_radio_video_gift_un_follow_tips), true);
        com.yy.hiyo.channel.cbase.channelhiido.f.a.I();
        return;
    L16:
        return;
    L11:
        if (r3.isFollow() == true) goto L13;
        r0 = true;
    L7:
        r3 = null;
        goto L9
    }

    public static final /* synthetic */ boolean zf(VideoFollowPresenter r0) {
        return r0.t;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(@NotNull com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super.mo751if(r2);
        Cf();
    }

    @Override // com.yy.hiyo.channel.module.follow.FollowPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        IRevenueToolsModulePresenter r0 = (IRevenueToolsModulePresenter) getPresenter(IRevenueToolsModulePresenter.class);
        if (r0 == null) goto L6;
        r0.Z0(Bf());
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }

    @Override // com.yy.hiyo.channel.module.follow.FollowPresenter
    protected long qf() {
        if (com.yy.base.utils.m.s(Calendar.getInstance(), d1.n(this.r + com.yy.appbase.account.b.n(), 0)) == true) goto L5;
        d1.x(this.r + com.yy.appbase.account.b.n(), System.currentTimeMillis());
        d1.x(this.s + com.yy.appbase.account.b.n(), 0);
    L5:
        long r0 = d1.n(this.s + com.yy.appbase.account.b.n(), 0);
        com.yy.base.logger.m.l("VideoFollowPresenter", "onFollowGuide  value:%s, followGuideTimes:%s", new Object[]{Long.valueOf(r0), Integer.valueOf(this.m)});
        return r0;
    }

    @Override // com.yy.hiyo.channel.module.follow.FollowPresenter
    protected void vf(long r4) {
        d1.x(this.s + com.yy.appbase.account.b.n(), r4);
    }
}
