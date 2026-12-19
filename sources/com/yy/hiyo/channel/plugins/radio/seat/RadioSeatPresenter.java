package com.yy.hiyo.channel.plugins.radio.seat;

import android.view.View;
import androidx.lifecycle.u;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.base.env.l;
import com.yy.base.logger.m;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.component.profile.profilecard.base.ProfileCardPresenter;
import com.yy.hiyo.channel.component.seat.bean.SeatItem;
import com.yy.hiyo.channel.plugins.radio.RadioPresenter;
import com.yy.hiyo.channel.plugins.radio.RadioToolsHelper;
import com.yy.hiyo.channel.plugins.radio.end.RadioLiveEndPresenter;
import com.yy.hiyo.channel.plugins.radio.i;
import com.yy.hiyo.channel.plugins.radio.seat.view.RadioVideoSeatView;
import com.yy.hiyo.channel.plugins.radio.seat.warpper.g;
import com.yy.hiyo.channel.plugins.radio.video.VideoPkPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.base.AbsRoomSeatPresenter;
import com.yy.hiyo.mvp.base.h;
import com.yy.hiyo.user.base.profilecard.OpenProfileFrom;
import java.util.List;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public class RadioSeatPresenter extends AbsRoomSeatPresenter<com.yy.hiyo.channel.plugins.radio.seat.warpper.a> implements com.yy.hiyo.channel.plugins.radio.b {
    private com.yy.hiyo.channel.plugins.radio.seat.warpper.a L;
    private com.yy.hiyo.channel.plugins.radio.seat.warpper.a M;
    protected UserInfoKS N;
    private u<List<SeatItem>> O;
    protected e P;

    class a implements u<List<SeatItem>> {
        final /* synthetic */ RadioSeatPresenter a;

        a(RadioSeatPresenter r1) {
            this.a = r1;
        }

        public void a(List<SeatItem> r2) {
            this.a.bh(r2);
        }

        @Override // androidx.lifecycle.u
        public /* bridge */ /* synthetic */ void onChanged(List<SeatItem> r1) {
            a(r1);
        }
    }

    class b implements e {
        final /* synthetic */ RadioSeatPresenter a;

        b(RadioSeatPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.plugins.radio.seat.RadioSeatPresenter.e
        public void a(String r2) {
            if (this.a.isDestroyed() == false) goto L5;
            return;
        L5:
            this.a.kh(r2);
        }

        @Override // com.yy.hiyo.channel.plugins.radio.seat.RadioSeatPresenter.e
        public void b(UserInfoKS r2) {
            if (this.a.isDestroyed() == false) goto L5;
            return;
        L5:
            this.a.lh(r2);
        }

        @Override // com.yy.hiyo.channel.plugins.radio.seat.RadioSeatPresenter.e
        public void c(Long r2) {
            if (this.a.isDestroyed() == false) goto L5;
            return;
        L5:
            this.a.ih(r2);
        }
    }

    class c implements f {
        final /* synthetic */ RadioSeatPresenter a;

        c(RadioSeatPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.plugins.radio.seat.RadioSeatPresenter.f
        public void a(long r4) {
            ((ProfileCardPresenter) this.a.getPresenter(ProfileCardPresenter.class)).Bf(r4, true, OpenProfileFrom.FROM_SEAT);
        }

        @Override // com.yy.hiyo.channel.plugins.radio.seat.RadioSeatPresenter.f
        public void b(int r3) {
            this.a.a9(r3, null);
        }
    }

    class d implements com.yy.hiyo.channel.plugins.radio.seat.warpper.d.a {
        final /* synthetic */ RadioSeatPresenter a;

        d(RadioSeatPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.plugins.radio.seat.warpper.d.a
        public int[] a(boolean r3) {
            return ((VideoPkPresenter) this.a.getPresenter(VideoPkPresenter.class)).dg(r3);
        }

        @Override // com.yy.hiyo.channel.plugins.radio.seat.warpper.d.a
        public void setOnLayoutChangeListener(View.OnLayoutChangeListener r3) {
            ((VideoPkPresenter) this.a.getPresenter(VideoPkPresenter.class)).setOnLayoutChangeListener(r3);
        }
    }

    public interface e {
        void a(String r1);

        void b(UserInfoKS r1);

        void c(Long r1);
    }

    public interface f {
        void a(long r1);

        void b(int r1);
    }

    public RadioSeatPresenter() {
        this.P = new b(this);
    }

    public static /* synthetic */ List Tg(RadioSeatPresenter r0) {
        return r0.eh();
    }

    private com.yy.hiyo.channel.plugins.radio.seat.warpper.a Xg() {
        com.yy.hiyo.channel.plugins.radio.seat.warpper.a r0 = this.L;
        if (r0 != null) goto L5;
    L6:
        this.L = new com.yy.hiyo.channel.plugins.radio.seat.warpper.c(gh(), getChannel(), this.P, new com.yy.hiyo.channel.plugins.radio.seat.b(this), ff());
    L8:
        return this.L;
    L5:
        if ((r0 instanceof com.yy.hiyo.channel.plugins.radio.seat.warpper.c) == true) goto L8;
        goto L6
    }

    private com.yy.hiyo.channel.plugins.radio.seat.warpper.a Yg() {
        com.yy.hiyo.channel.plugins.radio.seat.warpper.a r0 = this.M;
        if (r0 != null) goto L5;
    L6:
        View r1 = null;
        if (Rf() == null) goto L9;
        r1 = Rf().getInnerView();
    L9:
        this.M = new com.yy.hiyo.channel.plugins.radio.seat.warpper.d(hh(), getChannel(), this.P, r1);
    L11:
        return this.M;
    L5:
        if ((r0 instanceof com.yy.hiyo.channel.plugins.radio.seat.warpper.d) == true) goto L11;
        goto L6
    }

    private boolean ch() {
        ChannelDetailInfo r0 = getChannel().x().U5(null);
        if (r0 != null) goto L5;
    L8:
        return true;
    L5:
        if (r0.baseInfo.isGroupParty() == true) goto L8;
        return false;
    }

    private boolean dh(int r2) {
        if (r2 != 3) goto L5;
    L16:
        return true;
    L5:
        if (r2 == 4) goto L16;
        if (r2 == 2) goto L16;
        if (r2 == 9) goto L16;
        if (r2 == 8) goto L16;
        if (r2 == 7) goto L16;
        return false;
    }

    private /* synthetic */ List eh() {
        if (((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).isDestroy() == false) goto L5;
        return null;
    L5:
        return ((RadioToolsHelper) getPresenter(RadioToolsHelper.class)).sf();
    }

    @Override // com.yy.hiyo.channel.plugins.radio.b
    public void Da(boolean r4, int r5, boolean r6) {
        m.l("RadioSeatPresenter", "changeVideoSeatViewMode: videoMode = %s", new Object[]{Integer.valueOf(r5)});
        if (r5 != 0) goto L8;
        Gg(true);
        if ((this.w instanceof com.yy.hiyo.channel.plugins.radio.seat.warpper.c) == true) goto L29;
        com.yy.hiyo.channel.plugins.radio.seat.warpper.a r7 = Xg();
    L7:
        Fg(r7);
        return;
    L29:
        return;
    L8:
        if (r5 != 1) goto L10;
    L21:
        Gg(true);
        m.l("RadioSeatPresenter", "mSeatViewWrapper:" + this.w, new Object[0]);
        T r8 = this.w;
        if ((r8 instanceof g) == true) goto L24;
        g r9 = (g) Zg();
        Fg(r9);
    L26:
        if (i.a.a(getChannel()) == false) goto L33;
        r9.r(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext());
        return;
    L33:
        return;
    L24:
        r9 = (g) r8;
        goto L26
    L10:
        if (r5 == 10) goto L21;
        if (r5 == 11) goto L21;
        if (i.a.a(getChannel()) == true) goto L21;
        if (dh(r5) == false) goto L31;
        Gg(false);
        if ((this.w instanceof com.yy.hiyo.channel.plugins.radio.seat.warpper.d) == true) goto L32;
        r7 = Yg();
        goto L7
    L32:
        return;
    }

    @Override // com.yy.hiyo.channel.component.seat.SeatPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(com.yy.hiyo.channel.cbase.c r1, boolean r2) {
        super.Fc(r1, r2);
        if (r2 == false) goto L5;
        return;
    L5:
        if (this.O == null) goto L7;
        U8().o(this.O);
    L7:
        this.O = new a(this);
        U8().k(this.O);
    }

    @Override // com.yy.hiyo.channel.component.seat.SeatPresenter
    protected /* bridge */ /* synthetic */ com.yy.hiyo.channel.component.seat.b If() {
        return Vg();
    }

    @Override // com.yy.hiyo.channel.plugins.radio.b
    public void Q5(boolean r1, int r2, boolean r3) {
        Da(r1, r2, r3);
    }

    public void Ug(boolean r3) {
        if (r3 == true) goto L4;
        m.l("RadioSeatPresenter", "mSeatViewWrapper:" + this.w, new Object[0]);
        if ((this.w instanceof com.yy.hiyo.channel.plugins.radio.seat.warpper.c) == true) goto L12;
        com.yy.hiyo.channel.plugins.radio.seat.warpper.a r4 = Xg();
    L9:
        Fg(r4);
        return;
    L12:
        return;
    L4:
        if ((this.w instanceof g) == true) goto L11;
        r4 = Zg();
        goto L9
    }

    protected com.yy.hiyo.channel.plugins.radio.seat.warpper.a Vg() {
        if (getChannel().R2().yf().isVideoMode() == false) goto L7;
        return Zg();
    L7:
        return Xg();
    }

    @Nullable
    public UserInfoKS Wg() {
        return this.N;
    }

    protected com.yy.hiyo.channel.plugins.radio.seat.warpper.a Zg() {
        com.yy.hiyo.channel.plugins.radio.seat.warpper.a r0 = this.M;
        if (r0 != null) goto L5;
    L6:
        this.M = new g(gh(), getChannel(), this, this.P, ff());
    L8:
        return this.M;
    L5:
        if ((r0 instanceof g) == true) goto L8;
        goto L6
    }

    public long ah() {
        com.yy.hiyo.channel.plugins.radio.seat.warpper.a r0 = this.M;
        if (r0 != null) goto L5;
        com.yy.hiyo.channel.plugins.radio.seat.warpper.a r1 = this.L;
        if (r1 != null) goto L9;
        return 0;
    L9:
        return r1.c();
    L5:
        return r0.c();
    }

    protected void bh(@Nullable List<SeatItem> r6) {
        if (r6 != null) goto L5;
    L8:
        l.k0(e(), "");
        return;
    L5:
        if (r6.isEmpty() == true) goto L8;
        l.k0(e(), "" + r6.get(0).uid);
    }

    protected f gh() {
        return new c(this);
    }

    protected com.yy.hiyo.channel.plugins.radio.seat.warpper.d.a hh() {
        return new d(this);
    }

    @Override // com.yy.hiyo.channel.component.seat.SeatPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(com.yy.hiyo.channel.cbase.context.c r2) {
        super.mo751if(r2);
        ((RadioPresenter) getPresenter(RadioPresenter.class)).l5(this, false);
    }

    protected void ih(Long r7) {
        if (ch() == false) goto L5;
        return;
    L5:
        if (ah() != com.yy.appbase.account.b.n()) goto L7;
        return;
    L7:
        if (r7.longValue() > 0) goto L11;
        View r8 = bf().m(R.id.liveEndPage);
        if (r8 == null) goto L15;
        ((RadioLiveEndPresenter) getPresenter(RadioLiveEndPresenter.class)).ta(r8);
        return;
    L15:
        return;
    L11:
        ((RadioLiveEndPresenter) getPresenter(RadioLiveEndPresenter.class)).pf();
    }

    public void jh() {
        if (Rf() != null) goto L5;
        return;
    L5:
        if ((Rf().getInnerView() instanceof RadioVideoSeatView) == false) goto L9;
        ((RadioVideoSeatView) Rf().getInnerView()).Q1();
        return;
    }

    protected void kh(String r6) {
        if (ch() == false) goto L5;
        return;
    L5:
        if (ah() == com.yy.appbase.account.b.n()) goto L9;
        ((RadioLiveEndPresenter) getPresenter(RadioLiveEndPresenter.class)).vf(r6);
        return;
    }

    protected void lh(UserInfoKS r6) {
        if (ch() == false) goto L5;
    L7:
        this.N = r6;
        return;
    L5:
        if (ah() == com.yy.appbase.account.b.n()) goto L7;
        ((RadioLiveEndPresenter) getPresenter(RadioLiveEndPresenter.class)).wf(r6);
        goto L7
    }

    @Override // com.yy.hiyo.channel.component.seat.SeatPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        if (this.O == null) goto L5;
        U8().o(this.O);
        this.O = null;
    L5:
        this.N = null;
        this.L = null;
        this.M = null;
        this.P = null;
    }

    @Override // com.yy.hiyo.channel.component.seat.SeatPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }
}
