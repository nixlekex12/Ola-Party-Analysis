package com.yy.hiyo.channel.service.notify;

import androidx.annotation.Nullable;
import biz.UserInfo;
import com.yy.hiyo.channel.base.bean.NotifyDataDefine;
import com.yy.hiyo.channel.base.bean.q;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class j implements com.yy.hiyo.channel.base.callback.f {
    private final a a;

    public interface a {
        com.yy.hiyo.channel.base.callback.f a(String r1);
    }

    public j(a r1) {
        this.a = r1;
    }

    @Override // com.yy.hiyo.channel.base.callback.f
    public void A(String r2, @Nullable List<String> r3) {
        com.yy.hiyo.channel.base.callback.f r0 = this.a.a(r2);
        if (r0 != null) goto L5;
        return;
    L5:
        r0.A(r2, r3);
    }

    @Override // com.yy.hiyo.channel.base.callback.h
    public void B(String r2, String r3, BaseImMsg r4) {
        com.yy.hiyo.channel.base.callback.f r0 = this.a.a(r2);
        if (r0 != null) goto L5;
        return;
    L5:
        r0.B(r2, r3, r4);
    }

    @Override // com.yy.hiyo.channel.base.callback.f
    public void C(String r2, NotifyDataDefine.SetHiddenChannelNick r3) {
        com.yy.hiyo.channel.base.callback.f r0 = this.a.a(r2);
        if (r0 != null) goto L5;
        return;
    L5:
        r0.C(r2, r3);
    }

    @Override // com.yy.hiyo.channel.base.callback.f
    public void D(String r2, NotifyDataDefine.DisbandGroup r3) {
        com.yy.hiyo.channel.base.callback.f r0 = this.a.a(r2);
        if (r0 != null) goto L5;
        return;
    L5:
        r0.D(r2, r3);
    }

    @Override // com.yy.hiyo.channel.base.callback.f
    public void E(String r2, NotifyDataDefine.SetAnnouncement r3) {
        com.yy.hiyo.channel.base.callback.f r0 = this.a.a(r2);
        if (r0 != null) goto L5;
        return;
    L5:
        r0.E(r2, r3);
    }

    @Override // com.yy.hiyo.channel.base.callback.f
    public void F(String r2, long r3) {
        com.yy.hiyo.channel.base.callback.f r0 = this.a.a(r2);
        if (r0 != null) goto L5;
        return;
    L5:
        r0.F(r2, r3);
    }

    @Override // com.yy.hiyo.channel.base.callback.f
    public void G(String r2, NotifyDataDefine.InviteApprove r3) {
        com.yy.hiyo.channel.base.callback.f r0 = this.a.a(r2);
        if (r0 != null) goto L5;
        return;
    L5:
        r0.G(r2, r3);
    }

    @Override // com.yy.hiyo.channel.base.callback.f, com.yy.hiyo.channel.base.callback.h
    public void b(String r2, q r3) {
        com.yy.hiyo.channel.base.callback.f r0 = this.a.a(r2);
        if (r0 != null) goto L5;
        return;
    L5:
        r0.b(r2, r3);
    }

    @Override // com.yy.hiyo.channel.base.callback.f
    public void c(String r2, NotifyDataDefine.SetGuestSpeakLimit r3) {
        com.yy.hiyo.channel.base.callback.f r0 = this.a.a(r2);
        if (r0 != null) goto L5;
        return;
    L5:
        r0.c(r2, r3);
    }

    @Override // com.yy.hiyo.channel.base.callback.f
    public /* synthetic */ void f(String r1, NotifyDataDefine.ChannelNewPost r2) {
        com.yy.hiyo.channel.base.callback.e.b(this, r1, r2);
    }

    @Override // com.yy.hiyo.channel.base.callback.f
    public void g(String r2, NotifyDataDefine.CreateGroup r3) {
        com.yy.hiyo.channel.base.callback.f r0 = this.a.a(r2);
        if (r0 != null) goto L5;
        return;
    L5:
        r0.g(r2, r3);
    }

    @Override // com.yy.hiyo.channel.base.callback.f
    public void h(String r2, NotifyDataDefine.FamilyShowNotify r3) {
        com.yy.hiyo.channel.base.callback.f r0 = this.a.a(r2);
        if (r0 != null) goto L5;
        return;
    L5:
        r0.h(r2, r3);
    }

    @Override // com.yy.hiyo.channel.base.callback.f
    public void i(String r2, NotifyDataDefine.SetName r3) {
        com.yy.hiyo.channel.base.callback.f r0 = this.a.a(r2);
        if (r0 != null) goto L5;
        return;
    L5:
        r0.i(r2, r3);
    }

    @Override // com.yy.hiyo.channel.base.callback.f
    public void j(String r2, NotifyDataDefine.SetPicSendMode r3) {
        com.yy.hiyo.channel.base.callback.f r0 = this.a.a(r2);
        if (r0 != null) goto L5;
        return;
    L5:
        r0.j(r2, r3);
    }

    @Override // com.yy.hiyo.channel.base.callback.f
    public void k(String r2, NotifyDataDefine.SetJoinMode r3) {
        com.yy.hiyo.channel.base.callback.f r0 = this.a.a(r2);
        if (r0 != null) goto L5;
        return;
    L5:
        r0.k(r2, r3);
    }

    @Override // com.yy.hiyo.channel.base.callback.f
    public void m(String r2, NotifyDataDefine.InviteApproveStatus r3) {
        com.yy.hiyo.channel.base.callback.f r0 = this.a.a(r2);
        if (r0 != null) goto L5;
        return;
    L5:
        r0.m(r2, r3);
    }

    @Override // com.yy.hiyo.channel.base.callback.f
    public void n(String r2, NotifyDataDefine.SetSpeakMode r3) {
        com.yy.hiyo.channel.base.callback.f r0 = this.a.a(r2);
        if (r0 != null) goto L5;
        return;
    L5:
        r0.n(r2, r3);
    }

    @Override // com.yy.hiyo.channel.base.callback.f
    public void o(String r2, NotifyDataDefine.SetVoiceEnterMode r3) {
        com.yy.hiyo.channel.base.callback.f r0 = this.a.a(r2);
        if (r0 != null) goto L5;
        return;
    L5:
        r0.o(r2, r3);
    }

    @Override // com.yy.hiyo.channel.base.callback.f
    public void p(String r2, NotifyDataDefine.SetRole r3) {
        com.yy.hiyo.channel.base.callback.f r0 = this.a.a(r2);
        if (r0 != null) goto L5;
        return;
    L5:
        r0.p(r2, r3);
    }

    @Override // com.yy.hiyo.channel.base.callback.f
    public void r(String r2, NotifyDataDefine.SetHiddenChannelTitle r3) {
        com.yy.hiyo.channel.base.callback.f r0 = this.a.a(r2);
        if (r0 != null) goto L5;
        return;
    L5:
        r0.r(r2, r3);
    }

    @Override // com.yy.hiyo.channel.base.callback.f
    public void s(String r2, List<UserInfo> r3) {
        com.yy.hiyo.channel.base.callback.f r0 = this.a.a(r2);
        if (r0 != null) goto L5;
        return;
    L5:
        r0.s(r2, r3);
    }

    @Override // com.yy.hiyo.channel.base.callback.f
    public /* synthetic */ void w(String r1, NotifyDataDefine.ChannelNewPost r2) {
        com.yy.hiyo.channel.base.callback.e.a(this, r1, r2);
    }

    @Override // com.yy.hiyo.channel.base.callback.f
    public void z(String r9, long r10, boolean r12, long r13) {
        com.yy.hiyo.channel.base.callback.f r1 = this.a.a(r9);
        if (r1 != null) goto L5;
        return;
    L5:
        r1.z(r9, r10, r12, r13);
    }
}
