package com.yy.hiyo.channel.module.follow;

import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.callback.a0;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.od;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.r;
import com.yy.base.utils.s1;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.ChannelDefine;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.cbase.channelhiido.RoomTrack;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.publicscreen.callback.IPublicScreenModulePresenter;
import com.yy.hiyo.channel.cbase.tools.IRevenueToolsModulePresenter;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class FollowPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> {
    private int h;
    private int i;
    private int j;
    private int k;
    protected long l;
    protected int m;
    protected long n;
    private List<Integer> o;
    Runnable p;
    Runnable q;

    class a implements a0 {
        final /* synthetic */ FollowPresenter a;

        a(FollowPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.a0
        public void a(int r1, String r2, String r3) {
        }

        @Override // com.yy.appbase.service.callback.a0
        public void b(int r3, List<UserInfoKS> r4) {
            if (r.f(r4) == false) goto L5;
            return;
        L5:
            if (this.a.isDestroyed() == true) goto L10;
            FollowPresenter r5 = this.a;
            FollowPresenter.mf(r5, r4, r5.n);
            return;
        }

        @Override // com.yy.appbase.service.callback.a0
        public int id() {
            return 0;
        }
    }

    class b implements Runnable {
        final /* synthetic */ FollowPresenter a;

        b(FollowPresenter r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (FollowPresenter.kf(this.a) == true) goto L17;
            int r0 = d1.l(com.yy.appbase.account.b.n() + "key_voice_room_follow_count", 0);
            com.yy.base.featurelog.d.b("FTVoiceRoomFollow", "followRunnable unFollowed:%s", new Object[]{Integer.valueOf(r0)});
            long r7 = d1.m(com.yy.appbase.account.b.n() + "key_voice_room_follow_date");
            if (r0 > FollowPresenter.lf(this.a)) goto L7;
        L10:
            FollowPresenter r4 = this.a;
            if (r4.l != r4.Ze().baseInfo.ownerUid) goto L18;
            com.yy.base.featurelog.d.b("FTVoiceRoomFollow", "request roomOwnerInfo success", new Object[0]);
            if (this.a.isDestroyed() == false) goto L15;
            return;
        L15:
            this.a.yf(x0.k(R.string.channel_radio_video_un_follow_tips), false);
            RoomTrack.INSTANCE.reportFollowGuideShow(this.a.getChannel().e(), this.a.l + "");
            d1.w(com.yy.appbase.account.b.n() + "key_voice_room_follow_count", r0 + 1);
            d1.x(com.yy.appbase.account.b.n() + "key_voice_room_follow_date", System.currentTimeMillis());
            return;
        L18:
            return;
        L7:
            if (s1.r(r7, System.currentTimeMillis()) == false) goto L10;
            com.yy.base.featurelog.d.b("FTVoiceRoomFollow", "followRunnable followCount max:%s， appearCount:%s", new Object[]{Integer.valueOf(r0), Integer.valueOf(FollowPresenter.lf(this.a))});
            return;
        }
    }

    public FollowPresenter() {
        this.h = 180000;
        this.i = 120;
        this.j = 10;
        this.k = 3;
        this.m = 3;
        this.p = new c(this);
        this.q = new b(this);
    }

    public static /* synthetic */ void jf(FollowPresenter r0) {
        r0.uf();
    }

    static /* synthetic */ boolean kf(FollowPresenter r0) {
        return r0.sf();
    }

    static /* synthetic */ int lf(FollowPresenter r0) {
        return r0.k;
    }

    static /* synthetic */ void mf(FollowPresenter r0, List r1, long r2) {
        r0.nf(r1, r2);
    }

    private void nf(List<UserInfoKS> r11, long r12) {
        Iterator<UserInfoKS> r13 = r11.iterator();
        UserInfoKS r0 = null;
        String r1 = "";
    L3:
        UserInfoKS r6 = r0;
    L5:
        if (r13.hasNext() == false) goto L12;
        r0 = r13.next();
        if (r0.uid == com.yy.appbase.account.b.n()) goto L8;
        if (r0.uid != this.l) goto L5;
    L8:
        r1 = r0.nick;
        goto L5
    L12:
        com.yy.hiyo.channel.module.follow.bean.a r14 = new com.yy.hiyo.channel.module.follow.bean.a(100, x0.l(R.string.tips_float_msg_follow_tittle, new Object[]{r1}), x0.k(R.string.tips_float_msg_follow_content_2), r6, this.j * 1000);
        if (isDestroyed() == true) goto L15;
        ((IRevenueToolsModulePresenter) getPresenter(IRevenueToolsModulePresenter.class)).kf(r14);
    L15:
        vf(r12);
        com.yy.base.featurelog.d.b("FTVoiceRoomFollow", "addFloatMsg", new Object[0]);
    }

    private Long pf() {
        l r0 = (l) ServiceManagerProxy.getService(l.class);
        if (r0 != null) goto L5;
    L15:
        long r1 = Ze().baseInfo.ownerUid;
    L14:
        return Long.valueOf(r1);
    L5:
        if (r0.T0() == null) goto L15;
        if (getChannel().x() == null) goto L15;
        if (getChannel().x().a1() == null) goto L15;
        if (getChannel().x().a1().baseInfo.isLoopMicRoom() == false) goto L15;
        r1 = r0.T0().t3().K();
        goto L14
    }

    private boolean sf() {
        this.l = pf().longValue();
        return ((com.yy.hiyo.relation.base.a) ServiceManagerProxy.d().U(com.yy.hiyo.relation.base.a.class)).zE(this.l).isFollow();
    }

    private boolean tf() {
        int r0 = getChannel().R2().yf().getMode();
        if (r.f(this.o) == false) goto L5;
        m.l("FollowPresenter", "isSupportFollowGuide config mode is empty ", new Object[0]);
        List<Integer> r1 = ChannelDefine.g;
    L6:
        boolean r2 = r1.contains(Integer.valueOf(r0));
        m.l("FollowPresenter", "isSupportFollowGuide mode = " + r0 + ", result = " + r2, new Object[0]);
        return r2;
    L5:
        r1 = this.o;
        goto L6
    }

    private /* synthetic */ void uf() {
        if (sf() == true) goto L13;
        long r0 = this.l;
        if (r0 > 0) goto L7;
        return;
    L7:
        if (r0 == com.yy.appbase.account.b.n()) goto L16;
        ArrayList r1 = new ArrayList();
        r1.add(Long.valueOf(this.l));
        r1.add(Long.valueOf(com.yy.appbase.account.b.n()));
        if (tf() == false) goto L15;
        ((com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class)).z(r1, new a(this));
        return;
    L15:
        return;
    L16:
        return;
    }

    private void wf() {
        if (tf() == false) goto L9;
        long r0 = qf();
        if (r0 < this.m) goto L7;
        return;
    L7:
        this.n = r0 + 1;
        u.X(this.p, this.i * 1000);
        return;
    }

    private void xf() {
        if (sf() == false) goto L5;
        return;
    L5:
        if (getChannel().t3().S1() == false) goto L7;
        return;
    L7:
        if (getChannel().t3().N() == false) goto L10;
        return;
    L10:
        if (getChannel().R2().yf().isVideoMode() == false) goto L13;
        return;
    L13:
        if (getChannel().R2().yf().mode != 400) goto L16;
        return;
    L16:
        if (tf() == true) goto L30;
        long r2 = d1.m(com.yy.appbase.account.b.n() + "key_voice_room_follow_date");
        int r0 = d1.k(com.yy.appbase.account.b.n() + "key_voice_room_follow_count");
        if (r0 >= this.k) goto L20;
    L23:
        d1.x(com.yy.appbase.account.b.n() + "key_voice_room_follow_date", System.currentTimeMillis());
        if (s1.r(r2, System.currentTimeMillis()) == true) goto L26;
        d1.w(com.yy.appbase.account.b.n() + "key_voice_room_follow_count", 0);
        com.yy.base.featurelog.d.b("FTVoiceRoomFollow", "onPageAttach, followCount reset", new Object[0]);
    L26:
        com.yy.base.featurelog.d.b("FTVoiceRoomFollow", "onPageAttach not cacheFollowStatus", new Object[0]);
        u.Y(this.q);
        u.X(this.q, this.h);
        return;
    L20:
        if (s1.r(r2, System.currentTimeMillis()) == false) goto L23;
        com.yy.base.featurelog.d.b("FTVoiceRoomFollow", "onPageAttach, followCount max:%s， appearCount:%s", new Object[]{Integer.valueOf(r0), Integer.valueOf(this.k)});
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(com.yy.hiyo.channel.cbase.c r4, boolean r5) {
        super.Fc(r4, r5);
        com.yy.base.featurelog.d.b("FTVoiceRoomFollow", "onPageAttach", new Object[0]);
        if (rf() == false) goto L6;
        com.yy.base.featurelog.d.b("FTVoiceRoomFollow", "onPageAttach roomOwner or anchor", new Object[0]);
        return;
    L6:
        if (r5 == true) goto L19;
        this.l = pf().longValue();
        com.yy.appbase.unifyconfig.config.a r6 = UnifyConfig.INSTANCE.getConfigData(BssCode.VOICE_ROOM_FOLLOW);
        if ((r6 instanceof od) == true) goto L10;
    L17:
        wf();
        xf();
        return;
    L10:
        if (ChannelDefine.n(getChannel().R2().yf().mode) == true) goto L12;
        int r7 = ((od) r6).f();
    L16:
        this.h = r7 * 1000;
        od r8 = (od) r6;
        this.k = r8.b();
        this.m = r8.d();
        this.i = r8.c();
        this.j = r8.a();
        this.o = r8.e();
        goto L17
    L12:
        if (getChannel().R2().yf().isVideoMode() == false) goto L14;
        r7 = ((od) r6).h();
        goto L16
    L14:
        r7 = ((od) r6).g();
        goto L16
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void la(com.yy.hiyo.channel.cbase.c r3) {
        super.la(r3);
        com.yy.base.featurelog.d.b("FTVoiceRoomFollow", "onPageDetach", new Object[0]);
        u.Y(this.q);
        u.Z(this.p);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        com.yy.base.featurelog.d.b("FTVoiceRoomFollow", "onDestroy", new Object[0]);
        u.Y(this.q);
        u.Z(this.p);
    }

    protected long qf() {
        if (com.yy.base.utils.m.s(Calendar.getInstance(), d1.n("last_common_follow_mills" + com.yy.appbase.account.b.n(), 0)) == true) goto L5;
        d1.x("last_common_follow_mills" + com.yy.appbase.account.b.n(), System.currentTimeMillis());
        d1.x("showed_follow_times" + com.yy.appbase.account.b.n(), 0);
    L5:
        long r0 = d1.n("showed_follow_times" + com.yy.appbase.account.b.n(), 0);
        com.yy.base.featurelog.d.b("FTVoiceRoomFollow", "onFollowGuide  value:%s, followGuideTimes:%s", new Object[]{Long.valueOf(r0), Integer.valueOf(this.m)});
        return r0;
    }

    protected boolean rf() {
        return false;
    }

    protected void vf(long r4) {
        d1.x("showed_follow_times" + com.yy.appbase.account.b.n(), r4);
    }

    protected void yf(String r10, boolean r11) {
        IPublicScreenModulePresenter r0 = (IPublicScreenModulePresenter) getPresenter(IPublicScreenModulePresenter.class);
        if (r0 != null) goto L5;
    L11:
        com.yy.base.featurelog.d.b("FTVoiceRoomFollow", "chatPresenter null", new Object[0]);
        return;
    L5:
        if (r0.pf() == null) goto L11;
        if (isDestroyed() == true) goto L11;
        BaseImMsg r12 = ((com.yy.hiyo.channel.cbase.publicscreen.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class)).i8().X(getChannel().e(), r10, this.l, getChannel().t3().H1(this.l), r11);
        r0.pf().b8(r12);
    }
}
