package com.yy.hiyo.channel.component.spaceroomprofile;

import com.live.party.R;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.NotifyDataDefine;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class l implements com.yy.hiyo.channel.base.callback.f {
    final /* synthetic */ SpaceRoomProfileIndicator a;

    l(SpaceRoomProfileIndicator r1) {
        this.a = r1;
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
    public void F(@Nullable String r5, long r6) {
        com.yy.base.logger.m.l("SpaceRoomProfileIndicator", "handleNotifyOnline channelId: " + r5 + ", mCid: " + SpaceRoomProfileIndicator.z(this.a) + ", onlineNum: " + r6, new Object[0]);
        if (Intrinsics.c(r5, SpaceRoomProfileIndicator.z(this.a)) == false) goto L6;
        SpaceRoomProfileIndicator.u(this.a).c.setText(x0.l(R.string.text_space_room_profile_activity, new Object[]{String.valueOf(r6)}));
        return;
    }

    @Override // com.yy.hiyo.channel.base.callback.f
    public /* synthetic */ void G(String r1, NotifyDataDefine.InviteApprove r2) {
        com.yy.hiyo.channel.base.callback.e.d(this, r1, r2);
    }

    @Override // com.yy.hiyo.channel.base.callback.f, com.yy.hiyo.channel.base.callback.h
    public /* synthetic */ void b(String r1, com.yy.hiyo.channel.base.bean.q r2) {
        com.yy.hiyo.channel.base.callback.e.f(this, r1, r2);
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
