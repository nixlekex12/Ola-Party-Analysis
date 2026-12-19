package com.yy.hiyo.channel.service.notify;

import com.yy.hiyo.channel.base.bean.NotifyDataDefine;
import com.yy.hiyo.channel.base.bean.q;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import java.lang.ref.WeakReference;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class h implements com.yy.hiyo.channel.base.callback.f {
    private WeakReference<com.yy.hiyo.channel.base.callback.h> a;

    public h(com.yy.hiyo.channel.base.callback.h r2) {
        this.a = new WeakReference(r2);
    }

    @Override // com.yy.hiyo.channel.base.callback.f
    public /* synthetic */ void A(String r1, List r2) {
        com.yy.hiyo.channel.base.callback.e.v(this, r1, r2);
    }

    @Override // com.yy.hiyo.channel.base.callback.h
    public /* synthetic */ void B(String r1, String r2, BaseImMsg r3) {
        com.yy.hiyo.channel.base.callback.g.a(this, r1, r2, r3);
    }

    @Override // com.yy.hiyo.channel.base.callback.f
    public /* synthetic */ void C(String r1, NotifyDataDefine.SetHiddenChannelNick r2) {
        com.yy.hiyo.channel.base.callback.e.s(this, r1, r2);
    }

    @Override // com.yy.hiyo.channel.base.callback.f
    public /* synthetic */ void D(String r1, NotifyDataDefine.DisbandGroup r2) {
        com.yy.hiyo.channel.base.callback.e.i(this, r1, r2);
    }

    @Override // com.yy.hiyo.channel.base.callback.f
    public /* synthetic */ void E(String r1, NotifyDataDefine.SetAnnouncement r2) {
        com.yy.hiyo.channel.base.callback.e.l(this, r1, r2);
    }

    @Override // com.yy.hiyo.channel.base.callback.f
    public /* synthetic */ void F(String r1, long r2) {
        com.yy.hiyo.channel.base.callback.e.j(this, r1, r2);
    }

    @Override // com.yy.hiyo.channel.base.callback.f
    public /* synthetic */ void G(String r1, NotifyDataDefine.InviteApprove r2) {
        com.yy.hiyo.channel.base.callback.e.d(this, r1, r2);
    }

    public com.yy.hiyo.channel.base.callback.h a() {
        WeakReference<com.yy.hiyo.channel.base.callback.h> r0 = this.a;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.get();
    }

    @Override // com.yy.hiyo.channel.base.callback.f, com.yy.hiyo.channel.base.callback.h
    public void b(String r2, q r3) {
        WeakReference<com.yy.hiyo.channel.base.callback.h> r0 = this.a;
        if (r0 != null) goto L5;
        return;
    L5:
        com.yy.hiyo.channel.base.callback.h r1 = r0.get();
        if (r1 == null) goto L9;
        r1.b(r2, r3);
        return;
    }

    @Override // com.yy.hiyo.channel.base.callback.f
    public /* synthetic */ void c(String r1, NotifyDataDefine.SetGuestSpeakLimit r2) {
        com.yy.hiyo.channel.base.callback.e.m(this, r1, r2);
    }

    @Override // com.yy.hiyo.channel.base.callback.f
    public /* synthetic */ void f(String r1, NotifyDataDefine.ChannelNewPost r2) {
        com.yy.hiyo.channel.base.callback.e.b(this, r1, r2);
    }

    @Override // com.yy.hiyo.channel.base.callback.f
    public /* synthetic */ void g(String r1, NotifyDataDefine.CreateGroup r2) {
        com.yy.hiyo.channel.base.callback.e.h(this, r1, r2);
    }

    @Override // com.yy.hiyo.channel.base.callback.f
    public /* synthetic */ void h(String r1, NotifyDataDefine.FamilyShowNotify r2) {
        com.yy.hiyo.channel.base.callback.e.c(this, r1, r2);
    }

    @Override // com.yy.hiyo.channel.base.callback.f
    public /* synthetic */ void i(String r1, NotifyDataDefine.SetName r2) {
        com.yy.hiyo.channel.base.callback.e.o(this, r1, r2);
    }

    @Override // com.yy.hiyo.channel.base.callback.f
    public /* synthetic */ void j(String r1, NotifyDataDefine.SetPicSendMode r2) {
        com.yy.hiyo.channel.base.callback.e.t(this, r1, r2);
    }

    @Override // com.yy.hiyo.channel.base.callback.f
    public /* synthetic */ void k(String r1, NotifyDataDefine.SetJoinMode r2) {
        com.yy.hiyo.channel.base.callback.e.n(this, r1, r2);
    }

    @Override // com.yy.hiyo.channel.base.callback.f
    public /* synthetic */ void m(String r1, NotifyDataDefine.InviteApproveStatus r2) {
        com.yy.hiyo.channel.base.callback.e.e(this, r1, r2);
    }

    @Override // com.yy.hiyo.channel.base.callback.f
    public /* synthetic */ void n(String r1, NotifyDataDefine.SetSpeakMode r2) {
        com.yy.hiyo.channel.base.callback.e.q(this, r1, r2);
    }

    @Override // com.yy.hiyo.channel.base.callback.f
    public /* synthetic */ void o(String r1, NotifyDataDefine.SetVoiceEnterMode r2) {
        com.yy.hiyo.channel.base.callback.e.r(this, r1, r2);
    }

    @Override // com.yy.hiyo.channel.base.callback.f
    public /* synthetic */ void p(String r1, NotifyDataDefine.SetRole r2) {
        com.yy.hiyo.channel.base.callback.e.p(this, r1, r2);
    }

    @Override // com.yy.hiyo.channel.base.callback.f
    public /* synthetic */ void r(String r1, NotifyDataDefine.SetHiddenChannelTitle r2) {
        com.yy.hiyo.channel.base.callback.e.u(this, r1, r2);
    }

    @Override // com.yy.hiyo.channel.base.callback.f
    public /* synthetic */ void s(String r1, List r2) {
        com.yy.hiyo.channel.base.callback.e.k(this, r1, r2);
    }

    @Override // com.yy.hiyo.channel.base.callback.f
    public /* synthetic */ void w(String r1, NotifyDataDefine.ChannelNewPost r2) {
        com.yy.hiyo.channel.base.callback.e.a(this, r1, r2);
    }

    @Override // com.yy.hiyo.channel.base.callback.f
    public /* synthetic */ void z(String r1, long r2, boolean r4, long r5) {
        com.yy.hiyo.channel.base.callback.e.g(this, r1, r2, r4, r5);
    }
}
