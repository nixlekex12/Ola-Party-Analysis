package com.yy.hiyo.channel.base.callback;

import androidx.annotation.Nullable;
import biz.UserInfo;
import com.yy.hiyo.channel.base.bean.NotifyDataDefine;
import com.yy.hiyo.channel.base.bean.q;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public interface f extends h {
    void A(String r1, @Nullable List<String> r2);

    void C(String r1, NotifyDataDefine.SetHiddenChannelNick r2);

    void D(String r1, NotifyDataDefine.DisbandGroup r2);

    void E(String r1, NotifyDataDefine.SetAnnouncement r2);

    void F(String r1, long r2);

    void G(String r1, NotifyDataDefine.InviteApprove r2);

    @Override // com.yy.hiyo.channel.base.callback.h
    void b(String r1, q r2);

    void c(String r1, NotifyDataDefine.SetGuestSpeakLimit r2);

    void f(String r1, NotifyDataDefine.ChannelNewPost r2);

    void g(String r1, NotifyDataDefine.CreateGroup r2);

    void h(String r1, NotifyDataDefine.FamilyShowNotify r2);

    void i(String r1, NotifyDataDefine.SetName r2);

    void j(String r1, NotifyDataDefine.SetPicSendMode r2);

    void k(String r1, NotifyDataDefine.SetJoinMode r2);

    void m(String r1, NotifyDataDefine.InviteApproveStatus r2);

    void n(String r1, NotifyDataDefine.SetSpeakMode r2);

    void o(String r1, NotifyDataDefine.SetVoiceEnterMode r2);

    void p(String r1, NotifyDataDefine.SetRole r2);

    void r(String r1, NotifyDataDefine.SetHiddenChannelTitle r2);

    void s(String r1, List<UserInfo> r2);

    void w(String r1, NotifyDataDefine.ChannelNewPost r2);

    void z(String r1, long r2, boolean r4, long r5);
}
