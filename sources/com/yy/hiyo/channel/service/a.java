package com.yy.hiyo.channel.service;

import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import biz.UserInfo;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.NotifyDataDefine;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class a implements com.yy.hiyo.channel.base.service.pluginservice.a {

    @NonNull
    protected final com.yy.hiyo.channel.base.service.j a;
    protected g0 b;
    private boolean c;

    public a(com.yy.hiyo.channel.base.service.j r1) {
        this.a = r1;
    }

    public a(com.yy.hiyo.channel.base.service.j r1, com.yy.hiyo.channel.service.data.l r2) {
        this.a = r1;
    }

    public void Bh(String r1, long r2) {
    }

    public String Eg() {
        return this.a.e();
    }

    public void Gg(long r1, boolean r3, long r4) {
    }

    public void Hg(NotifyDataDefine.CreateGroup r1) {
    }

    public void Lh(boolean r1) {
    }

    public void Mh(g0 r1) {
        this.b = r1;
    }

    public void Og(long r1) {
    }

    public void Pg(@NonNull List<UserInfo> r1) {
    }

    public void Vg(String r1, BaseImMsg r2) {
    }

    public void Wg(NotifyDataDefine.SetAnnouncement r1) {
    }

    public void Xg(NotifyDataDefine.SetGuestSpeakLimit r1) {
    }

    public void ah(NotifyDataDefine.SetJoinMode r1) {
    }

    public void dh(NotifyDataDefine.SetName r1) {
    }

    public void fh(NotifyDataDefine.SetRole r1) {
    }

    public void hh(NotifyDataDefine.SetSpeakMode r1) {
    }

    public void ih(NotifyDataDefine.SetVoiceEnterMode r1) {
    }

    public boolean jh() {
        return this.c;
    }

    public void kh(long r1, int r3) {
    }

    @Override // com.yy.hiyo.channel.base.service.pluginservice.a, com.yy.hiyo.channel.base.service.f
    public void onDestroy() {
        this.c = false;
    }

    public void qh(String r1, NotifyDataDefine.FamilyShowNotify r2) {
    }

    @CallSuper
    public void sh(boolean r1, ChannelDetailInfo r2, com.yy.hiyo.channel.base.bean.x r3) {
        this.c = true;
    }

    public void uh() {
    }

    @CallSuper
    public void xh() {
        this.c = false;
    }

    public void yh(@NonNull com.yy.hiyo.channel.base.bean.q r1) {
    }

    public void zh(EnterParam r1) {
    }
}
