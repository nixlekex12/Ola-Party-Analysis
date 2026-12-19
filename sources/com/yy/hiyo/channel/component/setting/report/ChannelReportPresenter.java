package com.yy.hiyo.channel.component.setting.report;

import android.content.Context;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.publicscreen.callback.IPublicScreenModulePresenter;
import com.yy.hiyo.channel.cbase.publicscreen.msg.SysTextMsg;
import com.yy.hiyo.channel.component.invite.PlatFormInvitePresenter;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes6.dex */
public class ChannelReportPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements com.yy.appbase.screenshot.b.c {
    private com.yy.appbase.screenshot.b h;
    private ChannelReportManager i;
    private boolean j;
    private final Runnable k;
    private final com.yy.hiyo.channel.cbase.context.pagelifecycle.b l;

    class a implements Runnable {
        final /* synthetic */ ChannelReportPresenter a;

        a(ChannelReportPresenter r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a.Ze() != null) goto L5;
        L16:
            com.yy.base.logger.m.l("ChannelReportPresenter", "officialTipsRunnable roomData null or destory:%d", new Object[]{Boolean.valueOf(this.a.isDestroyed())});
            return;
        L5:
            if (this.a.isDestroyed() == true) goto L16;
            ChannelReportPresenter.jf(this.a, true);
            com.yy.hiyo.channel.cbase.publicscreen.callback.j r0 = ((IPublicScreenModulePresenter) this.a.getPresenter(IPublicScreenModulePresenter.class)).pf();
            com.yy.hiyo.channel.cbase.publicscreen.c r4 = (com.yy.hiyo.channel.cbase.publicscreen.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class);
            if (r0 == null) goto L14;
            if (r4 == null) goto L14;
            String r1 = x0.k(R.string.tips_channel_official_report_tips);
            if (this.a.getChannel().R2().yf().mode == 1) goto L13;
            r1 = x0.k(R.string.tips_room_official_report_tips);
        L13:
            SysTextMsg r2 = r4.i8().e(this.a.getChannel().e(), r1);
            r2.setMsgState(1);
            r0.b8(r2);
            return;
        L14:
            com.yy.base.logger.m.l("ChannelReportPresenter", "officialTipsRunnable publicScreenPresenter null", new Object[0]);
        }
    }

    class b implements com.yy.hiyo.channel.cbase.context.pagelifecycle.b {
        final /* synthetic */ ChannelReportPresenter a;

        b(ChannelReportPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public /* synthetic */ void I4() {
            com.yy.hiyo.channel.cbase.context.pagelifecycle.a.b(this);
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public /* synthetic */ void T7() {
            com.yy.hiyo.channel.cbase.context.pagelifecycle.a.g(this);
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public /* synthetic */ void g6() {
            com.yy.hiyo.channel.cbase.context.pagelifecycle.a.a(this);
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public /* synthetic */ void i3() {
            com.yy.hiyo.channel.cbase.context.pagelifecycle.a.f(this);
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public /* synthetic */ void l() {
            com.yy.hiyo.channel.cbase.context.pagelifecycle.a.c(this);
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public /* synthetic */ void onDetach() {
            com.yy.hiyo.channel.cbase.context.pagelifecycle.a.d(this);
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public void onHidden() {
            this.a.pf();
            if (ChannelReportPresenter.lf(this.a) == null) goto L6;
            ChannelReportPresenter.lf(this.a).C();
            return;
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public void onShown() {
            ChannelReportPresenter r0 = this.a;
            ChannelReportPresenter.kf(r0, r0.e());
        }
    }

    public static class c implements com.yy.appbase.screenshot.b.c {
        private final WeakReference<com.yy.appbase.screenshot.b.c> a;

        public c(com.yy.appbase.screenshot.b.c r2) {
            this.a = new WeakReference(r2);
        }

        @Override // com.yy.appbase.screenshot.b.c
        public void S8(int r2, String r3) {
            WeakReference<com.yy.appbase.screenshot.b.c> r0 = this.a;
            if (r0 == null) goto L8;
            com.yy.appbase.screenshot.b.c r1 = r0.get();
            if (r1 == null) goto L9;
            r1.S8(r2, r3);
            return;
        L9:
            return;
        }

        @Override // com.yy.appbase.screenshot.b.c
        public void yd(int r2) {
            WeakReference<com.yy.appbase.screenshot.b.c> r0 = this.a;
            if (r0 == null) goto L8;
            com.yy.appbase.screenshot.b.c r1 = r0.get();
            if (r1 == null) goto L9;
            r1.yd(r2);
            return;
        L9:
            return;
        }
    }

    public ChannelReportPresenter() {
        this.k = new a(this);
        this.l = new b(this);
    }

    static /* synthetic */ boolean jf(ChannelReportPresenter r0, boolean r1) {
        r0.j = r1;
        return r1;
    }

    static /* synthetic */ void kf(ChannelReportPresenter r0, String r1) {
        r0.nf(r1);
    }

    static /* synthetic */ com.yy.appbase.screenshot.b lf(ChannelReportPresenter r0) {
        return r0.h;
    }

    private void nf(String r5) {
        if (this.h != null) goto L6;
        com.yy.appbase.screenshot.b r0 = new com.yy.appbase.screenshot.b(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext(), 2, r5);
        this.h = r0;
        r0.v(false);
    L6:
        if (Ze() != null) goto L10;
        com.yy.base.logger.m.l("ChannelReportPresenter", "initScreenShot roomData null", new Object[0]);
        return;
    L10:
        if (Ze().baseInfo != null) goto L12;
        return;
    L12:
        if (Ze().baseInfo.ownerUid == com.yy.appbase.account.b.n()) goto L16;
        this.h.z(new c(this));
        this.h.B(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getEnv().k2());
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(com.yy.hiyo.channel.cbase.c r5, boolean r6) {
        super.Fc(r5, r6);
        boolean r7 = false;
        if (Ze() != null) goto L6;
        com.yy.base.logger.m.l("ChannelReportPresenter", "roomData null", new Object[0]);
        return;
    L6:
        nf(getChannel().e());
        ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).E5().G4(this.l);
        if (this.j == false) goto L9;
        return;
    L9:
        if (Ze().baseInfo.ownerUid != com.yy.appbase.account.b.n()) goto L11;
        r7 = true;
    L11:
        yf(r7);
    }

    @Override // com.yy.appbase.screenshot.b.c
    public void S8(int r3, String r4) {
        if (Ze() != null) goto L7;
        com.yy.base.logger.m.l("ChannelReportPresenter", "onScreenShotImage roomData null", new Object[0]);
        return;
    L7:
        if (Ze().baseInfo != null) goto L10;
        com.yy.base.logger.m.l("ChannelReportPresenter", "onScreenShotImage roomInfo null", new Object[0]);
        return;
    L10:
        ((PlatFormInvitePresenter) getPresenter(PlatFormInvitePresenter.class)).xf(r4);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(com.yy.hiyo.channel.cbase.context.c r1) {
        super.mo751if(r1);
        this.j = false;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void la(com.yy.hiyo.channel.cbase.c r1) {
        super.la(r1);
        com.yy.appbase.screenshot.b r2 = this.h;
        if (r2 == null) goto L6;
        r2.C();
        return;
    }

    ChannelReportManager mf() {
        if (this.i != null) goto L6;
        this.i = new ChannelReportManager(getChannel());
    L6:
        return this.i;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        com.yy.appbase.screenshot.b r0 = this.h;
        if (r0 == null) goto L5;
        r0.C();
        this.h.z(null);
    L5:
        ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).E5().t6(this.l);
        pf();
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }

    public void pf() {
        com.yy.base.logger.m.l("ChannelReportPresenter", "removeOfficialRunnable", new Object[0]);
        u.Y(this.k);
    }

    public void qf(Context r11, long r12, String r14, String r15, long r16) {
        if (getChannel().x() != null) goto L5;
        return;
    L5:
        mf().H(r11, getChannel().x().U5(null).baseInfo, r12, r14, r15, r16);
    }

    public void rf(Context r12, long r13, String r15, String r16, int r17, long r18) {
        if (getChannel().x() != null) goto L5;
        return;
    L5:
        mf().I(r12, getChannel().x().U5(null).baseInfo, r13, r15, r16, r17, r18);
    }

    public void sf(Context r11, long r12, String r14, CharSequence r15, long r16) {
        if (getChannel().x() != null) goto L5;
        return;
    L5:
        mf().K(r11, getChannel().x().U5(null).baseInfo, r12, r14, r15, r16);
    }

    public void tf(Context r13, long r14, String r16, CharSequence r17, long r18, long r20) {
        if (getChannel().x() != null) goto L5;
        return;
    L5:
        mf().O(r13, getChannel().x().U5(null).baseInfo, r14, r16, r17, r18, r20);
    }

    public void uf(Context r11, long r12, String r14, String r15, long r16) {
        if (getChannel().x() != null) goto L5;
        return;
    L5:
        mf().J(r11, getChannel().x().U5(null).baseInfo, r12, r14, r15, r16);
    }

    public void vf(Context r13, long r14, String r16, String r17, int r18, CharSequence r19, long r20) {
        if (getChannel().x() != null) goto L5;
        return;
    L5:
        mf().L(r13, getChannel().x().U5(null).baseInfo, r14, r16, r17, r18, r19, r20);
    }

    public void wf(Context r11, long r12, String r14, String r15, long r16) {
        if (getChannel().x() != null) goto L5;
        return;
    L5:
        mf().M(r11, getChannel().x().U5(null).baseInfo, r12, r14, r15, r16);
    }

    public void xf(Context r10, long r11, String r13, long r14) {
        if (Ze() == null) goto L6;
        mf().c0(r10, r11, Ze().baseInfo, r13, r14);
        return;
    }

    @Override // com.yy.appbase.screenshot.b.c
    public void yd(int r1) {
    }

    public void yf(boolean r6) {
        if (Ze() != null) goto L6;
        com.yy.base.logger.m.l("ChannelReportPresenter", "startOfficialRunnable roomData null", new Object[0]);
        return;
    L6:
        if (r6 == true) goto L8;
        pf();
        u.X(this.k, 60000);
        com.yy.base.logger.m.l("ChannelReportPresenter", "startOfficialRunnable", new Object[0]);
        return;
    L8:
        com.yy.base.logger.m.l("ChannelReportPresenter", "startOfficialRunnable self", new Object[0]);
    }
}
