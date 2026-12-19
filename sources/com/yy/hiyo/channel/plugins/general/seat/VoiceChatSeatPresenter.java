package com.yy.hiyo.channel.plugins.general.seat;

import com.yy.hiyo.channel.base.bean.m1;
import com.yy.hiyo.channel.component.seat.SeatPresenter;
import com.yy.hiyo.channel.component.seat.bean.SeatItem;
import com.yy.hiyo.channel.plugins.general.innerpresenter.InviteVoiceCallPresenter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class VoiceChatSeatPresenter extends SeatPresenter<h> {
    private com.yy.hiyo.channel.base.service.d L;

    class a implements com.yy.hiyo.channel.base.service.d {
        final /* synthetic */ VoiceChatSeatPresenter a;

        a(VoiceChatSeatPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.d
        public void a(List<m1> r2) {
            List r0 = VoiceChatSeatPresenter.Tg(this.a, r2);
            r2.clear();
            r2.addAll(r0);
        }
    }

    class b implements Runnable {
        final /* synthetic */ VoiceChatSeatPresenter a;

        b(VoiceChatSeatPresenter r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            ((InviteVoiceCallPresenter) this.a.getPresenter(InviteVoiceCallPresenter.class)).xf();
        }
    }

    class c implements Runnable {
        final /* synthetic */ VoiceChatSeatPresenter a;

        c(VoiceChatSeatPresenter r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
        }
    }

    public VoiceChatSeatPresenter() {
        this.L = new a(this);
    }

    static /* synthetic */ List Tg(VoiceChatSeatPresenter r0, List r1) {
        return r0.Wg(r1);
    }

    private List<m1> Wg(List<m1> r8) {
        ArrayList r0 = new ArrayList();
        Iterator<m1> r9 = r8.iterator();
    L4:
        if (r9.hasNext() == false) goto L9;
        m1 r1 = r9.next();
        if (r1.b == com.yy.appbase.account.b.n()) goto L7;
        r0.add(r1);
        goto L4
    L7:
        r0.add(0, r1);
        goto L4
    L9:
        return r0;
    }

    @Override // com.yy.hiyo.channel.component.seat.SeatPresenter
    protected List<SeatItem> Hf(List<m1> r8) {
        ArrayList r0 = new ArrayList();
        Iterator<m1> r9 = r8.iterator();
    L4:
        if (r9.hasNext() == false) goto L11;
        m1 r1 = r9.next();
        if (r1.b <= 0) goto L4;
        SeatItem r2 = new SeatItem();
        dg(r2, r1);
        if (r1.b == com.yy.appbase.account.b.n()) goto L9;
        r0.add(r2);
        goto L4
    L9:
        r0.add(0, r2);
        goto L4
    L11:
        return r0;
    }

    @Override // com.yy.hiyo.channel.component.seat.SeatPresenter
    protected /* bridge */ /* synthetic */ com.yy.hiyo.channel.component.seat.b If() {
        return Vg();
    }

    public void Ug() {
        if (getChannel().D3().M7() == null) goto L5;
        getChannel().D3().M7().f(true, getChannel(), new b(this), new c(this));
        return;
    L5:
        ((InviteVoiceCallPresenter) getPresenter(InviteVoiceCallPresenter.class)).xf();
    }

    protected h Vg() {
        h r0 = new h((com.yy.hiyo.channel.cbase.context.c) getMvpContext(), this);
        r0.L(this);
        return r0;
    }

    public h Xg() {
        return (h) this.w;
    }

    public void Yg(int r2, int r3) {
        if (Xg() == null) goto L6;
        Xg().R(r2, r3);
        return;
    }

    public void Zg() {
        getPresenter(InviteVoiceCallPresenter.class);
    }

    @Override // com.yy.hiyo.channel.component.seat.SeatPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(com.yy.hiyo.channel.cbase.context.c r3) {
        super.mo751if(r3);
        List<m1> r4 = getChannel().T2().E();
        getChannel().T2().z(Wg(r4), true);
    }

    @Override // com.yy.hiyo.channel.component.seat.SeatPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        getChannel().T2().F7(this.L);
        if (Xg() == null) goto L6;
        Xg().destroy();
        return;
    }

    @Override // com.yy.hiyo.channel.component.seat.SeatPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }

    @Override // com.yy.hiyo.channel.component.seat.SeatPresenter, com.yy.hiyo.channel.base.service.j1
    public void onSeatUpdate(List<m1> r1) {
        super.onSeatUpdate(r1);
        if (getChannel().T2().T9() == false) goto L5;
        boolean r2 = true;
    L6:
        Gg(r2);
        return;
    L5:
        r2 = false;
        goto L6
    }

    @Override // com.yy.hiyo.channel.component.seat.SeatPresenter
    protected void zg(boolean r2) {
        super.zg(r2);
        Xg().H(r2);
    }
}
