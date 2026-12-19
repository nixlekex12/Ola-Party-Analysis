package com.yy.hiyo.channel.module.follow;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.cb;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.s1;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.channel.cbase.channelhiido.RoomTrack;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.publicscreen.callback.IPublicScreenModulePresenter;
import com.yy.hiyo.channel.cbase.publicscreen.callback.g;
import com.yy.hiyo.channel.cbase.publicscreen.callback.j;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.channel.v2;
import com.yy.hiyo.mvp.base.h;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class FollowStayPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements t {

    @NotNull
    public static final a n = null;
    private long h;
    private long i;
    private int j;
    private int k;

    @NotNull
    private Runnable l;

    @NotNull
    private Runnable m;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        n = new a(null);
    }

    public FollowStayPresenter() {
        this.h = 60000;
        this.i = 60000;
        this.j = 3;
        this.k = 3;
        this.l = new d(this);
        this.m = new e(this);
    }

    public static /* synthetic */ void jf(FollowStayPresenter r0) {
        nf(r0);
    }

    public static /* synthetic */ void kf(FollowStayPresenter r0) {
        pf(r0);
    }

    private final String lf() {
        if (getChannel().t3().I8(com.yy.appbase.account.b.n()) == false) goto L6;
        return "1";
    L6:
        if (getChannel().T2().Fa(com.yy.appbase.account.b.n()) == false) goto L8;
        return "2";
    L8:
        return "3";
    }

    private final boolean mf() {
        return Ze().baseInfo.isAmongUs();
    }

    private static final void nf(FollowStayPresenter r8) {
        Intrinsics.checkNotNullParameter(r8, "this$0");
        boolean r0 = d1.g("key_share_guide", false);
        if (r0 == false) goto L6;
        m.l("FollowStayPresenter_TAG", "masterRunnable hasShare:%s", new Object[]{Boolean.valueOf(r0)});
    L6:
        if (r8.getChannel().t3().I8(com.yy.appbase.account.b.n()) == true) goto L8;
    L21:
        m.l("FollowStayPresenter_TAG", "主播引导 no isOwner:%s", new Object[]{Long.valueOf(com.yy.appbase.account.b.n())});
        return;
    L8:
        if (r8.isDestroyed() == true) goto L21;
        if (s1.r(d1.m("key_last_master_share_guide_time"), System.currentTimeMillis()) == true) goto L13;
        d1.w("key_master_share_guide_times", 0);
    L13:
        int r4 = d1.l("key_master_share_guide_times", 0);
        if (r4 < r8.k) goto L18;
        m.l("FollowStayPresenter_TAG", "主播超出当天展示次数: showedTimes = " + r4 + ", limit = " + r8.k, new Object[0]);
        return;
    L18:
        if (r8.qf() == false) goto L23;
        d1.w("key_master_share_guide_times", r4 + 1);
        d1.x("key_last_master_share_guide_time", System.currentTimeMillis());
        return;
    }

    private static final void pf(FollowStayPresenter r8) {
        Intrinsics.checkNotNullParameter(r8, "this$0");
        if (r8.getChannel().t3().I8(com.yy.appbase.account.b.n()) == false) goto L5;
    L18:
        m.l("FollowStayPresenter_TAG", "观众引导 isOwner:%s", new Object[]{Long.valueOf(com.yy.appbase.account.b.n())});
        return;
    L5:
        if (r8.isDestroyed() == true) goto L18;
        if (s1.r(d1.m("key_last_audience_share_guide_time"), System.currentTimeMillis()) == true) goto L10;
        d1.w("key_audience_share_guide_times", 0);
    L10:
        int r4 = d1.l("key_audience_share_guide_times", 0);
        if (r4 < r8.j) goto L15;
        m.l("FollowStayPresenter_TAG", "观众超出当天展示次数: showedTimes = " + r4 + ", limit = " + r8.j, new Object[0]);
        return;
    L15:
        if (r8.qf() == false) goto L20;
        d1.w("key_audience_share_guide_times", r4 + 1);
        d1.x("key_last_audience_share_guide_time", System.currentTimeMillis());
        return;
    }

    private final boolean qf() {
        if (d1.g("key_share_guide_show", false) == false) goto L5;
    L18:
        m.l("FollowStayPresenter_TAG", "showGuideMsg hasShare is amongUs == " + mf(), new Object[0]);
        return false;
    L5:
        if (mf() == true) goto L18;
        if (B() == 400) goto L18;
        m.l("FollowStayPresenter_TAG", "showGuideMsg", new Object[0]);
        g r1 = ((com.yy.hiyo.channel.cbase.publicscreen.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class)).i8();
        if (r1 == null) goto L16;
        BaseImMsg r2 = r1.S(e(), 1, com.yy.appbase.account.b.n());
        if (r2 == null) goto L16;
        j r3 = ((IPublicScreenModulePresenter) getPresenter(IPublicScreenModulePresenter.class)).pf();
        if (r3 == null) goto L16;
        r3.b8(r2);
    L16:
        d1.u("key_share_guide_show", true);
        RoomTrack.INSTANCE.onShareGuideMsgShow(lf());
        return true;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@NotNull com.yy.hiyo.channel.cbase.c r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r3, "page");
        super.Fc(r3, r4);
        u.X(this.l, this.h);
        u.X(this.m, this.i);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(@NotNull com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r4) {
        Intrinsics.checkNotNullParameter(r4, "mvpContext");
        super.mo751if(r4);
        z.i().p(v2.h, this);
        com.yy.appbase.unifyconfig.config.a r5 = UnifyConfig.INSTANCE.getConfigData(BssCode.SHARE_GUIDE_TIME);
        if ((r5 instanceof cb) == false) goto L5;
        cb r6 = (cb) r5;
    L6:
        if (r6 == null) goto L11;
        cb.a r7 = r6.a();
        if (r7 == null) goto L12;
        this.h = s1.f.c(r7.d());
        this.i = s1.f.c(r7.c());
        this.j = r7.a();
        this.k = r7.b();
        m.l("FollowStayPresenter_TAG", "onInit stayTime:%s, masterTime:%s, audienceLimit:%s, masterLimit:%s", new Object[]{Long.valueOf(this.h), Long.valueOf(this.i), Integer.valueOf(this.j), Integer.valueOf(this.k)});
        return;
    L12:
        return;
    L11:
        return;
    L5:
        r6 = null;
        goto L6
    }

    @Override // com.yy.framework.core.t
    public void notify(@Nullable y r8) {
        if (r8 != null) goto L5;
    L7:
        boolean r9 = false;
    L8:
        if (r9 == true) goto L10;
        return;
    L10:
        if (getChannel().t3().I8(com.yy.appbase.account.b.n()) == false) goto L14;
        m.l("FollowStayPresenter_TAG", "me is owner", new Object[0]);
        return;
    L14:
        if (s1.r(d1.m("key_last_audience_share_guide_time"), System.currentTimeMillis()) == true) goto L16;
        d1.w("key_audience_share_guide_times", 0);
    L16:
        int r3 = d1.l("key_audience_share_guide_times", 0);
        if (r3 < this.j) goto L21;
        m.l("FollowStayPresenter_TAG", "观众超出当天展示次数: showedTimes = " + r3 + ", limit = " + this.j, new Object[0]);
        return;
    L21:
        if (qf() == false) goto L25;
        d1.w("key_audience_share_guide_times", r3 + 1);
        d1.x("key_last_audience_share_guide_time", System.currentTimeMillis());
        return;
    L25:
        return;
    L5:
        if (r8.a != v2.h) goto L7;
        r9 = true;
        goto L8
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        z.i().t(v2.h, this);
        u.Y(this.l);
        u.Y(this.m);
        d1.u("key_share_guide", false);
        d1.u("key_share_guide_show", false);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }
}
