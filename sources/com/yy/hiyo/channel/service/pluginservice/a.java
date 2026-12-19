package com.yy.hiyo.channel.service.pluginservice;

import biz.UserInfo;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.NotifyDataDefine;
import com.yy.hiyo.channel.base.bean.q;
import com.yy.hiyo.channel.base.bean.x;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class a {

    @NotNull
    private final j a;
    private boolean b;

    @NotNull
    private final ConcurrentHashMap<Class<? extends com.yy.hiyo.channel.base.service.pluginservice.a>, com.yy.hiyo.channel.base.service.pluginservice.b<? extends com.yy.hiyo.channel.base.service.pluginservice.a>> c;

    @NotNull
    private final ConcurrentHashMap<Class<? extends com.yy.hiyo.channel.base.service.pluginservice.a>, com.yy.hiyo.channel.base.service.pluginservice.a> d;

    public a(@NotNull j r2) {
        Intrinsics.checkNotNullParameter(r2, "channel");
        this.a = r2;
        this.c = new ConcurrentHashMap();
        this.d = new ConcurrentHashMap();
    }

    @NotNull
    public final <T extends com.yy.hiyo.channel.base.service.pluginservice.a> T a(@NotNull Class<T> r3) {
        Intrinsics.checkNotNullParameter(r3, "cls");
        if (this.d.containsKey(r3) == false) goto L6;
        com.yy.hiyo.channel.base.service.pluginservice.a r4 = this.d.get(r3);
        Intrinsics.f(r4, "null cannot be cast to non-null type T of com.yy.hiyo.channel.service.pluginservice.ChannelPluginServiceManager.getPluginService");
        return (T) r4;
    L6:
        com.yy.hiyo.channel.base.service.pluginservice.b<? extends com.yy.hiyo.channel.base.service.pluginservice.a> r0 = this.c.get(r3);
        if (r0 == null) goto L11;
        c r1 = (T) r0.a(this.a);
        if (r1 == null) goto L11;
    L14:
        this.d.put((Class<? extends com.yy.hiyo.channel.base.service.pluginservice.a>) r3, r1);
        return r1;
    L11:
        if (Intrinsics.c(r3, com.yy.hiyo.channel.service.audiopk.a.class) == false) goto L13;
        r1 = new b(this.a);
        goto L14
    L13:
        r1 = new c();
        goto L14
    }

    public void b(long r9, boolean r11, long r12) {
        Collection<com.yy.hiyo.channel.base.service.pluginservice.a> r0 = this.d.values();
        Intrinsics.checkNotNullExpressionValue(r0, "pluginServices.values");
        ArrayList r1 = new ArrayList();
        Iterator<T> r2 = r0.iterator();
    L4:
        if (r2.hasNext() == false) goto L8;
        Object r3 = r2.next();
        if ((r3 instanceof com.yy.hiyo.channel.service.a) == false) goto L4;
        r1.add(r3);
        goto L4
    L8:
        Iterator r4 = r1.iterator();
    L10:
        if (r4.hasNext() == false) goto L12;
        ((com.yy.hiyo.channel.service.a) r4.next()).Gg(r9, r11, r12);
        goto L10
    }

    public void c(@NotNull NotifyDataDefine.CreateGroup r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        Collection<com.yy.hiyo.channel.base.service.pluginservice.a> r0 = this.d.values();
        Intrinsics.checkNotNullExpressionValue(r0, "pluginServices.values");
        ArrayList r1 = new ArrayList();
        Iterator<T> r2 = r0.iterator();
    L4:
        if (r2.hasNext() == false) goto L8;
        Object r3 = r2.next();
        if ((r3 instanceof com.yy.hiyo.channel.service.a) == false) goto L4;
        r1.add(r3);
        goto L4
    L8:
        Iterator r4 = r1.iterator();
    L10:
        if (r4.hasNext() == false) goto L12;
        ((com.yy.hiyo.channel.service.a) r4.next()).Hg(r5);
        goto L10
    }

    public void d(long r5) {
        Collection<com.yy.hiyo.channel.base.service.pluginservice.a> r0 = this.d.values();
        Intrinsics.checkNotNullExpressionValue(r0, "pluginServices.values");
        ArrayList r1 = new ArrayList();
        Iterator<T> r2 = r0.iterator();
    L4:
        if (r2.hasNext() == false) goto L8;
        Object r3 = r2.next();
        if ((r3 instanceof com.yy.hiyo.channel.service.a) == false) goto L4;
        r1.add(r3);
        goto L4
    L8:
        Iterator r4 = r1.iterator();
    L10:
        if (r4.hasNext() == false) goto L12;
        ((com.yy.hiyo.channel.service.a) r4.next()).Og(r5);
        goto L10
    }

    public void e(@NotNull List<UserInfo> r5) {
        Intrinsics.checkNotNullParameter(r5, "list");
        Collection<com.yy.hiyo.channel.base.service.pluginservice.a> r0 = this.d.values();
        Intrinsics.checkNotNullExpressionValue(r0, "pluginServices.values");
        ArrayList r1 = new ArrayList();
        Iterator<T> r2 = r0.iterator();
    L4:
        if (r2.hasNext() == false) goto L8;
        Object r3 = r2.next();
        if ((r3 instanceof com.yy.hiyo.channel.service.a) == false) goto L4;
        r1.add(r3);
        goto L4
    L8:
        Iterator r4 = r1.iterator();
    L10:
        if (r4.hasNext() == false) goto L12;
        ((com.yy.hiyo.channel.service.a) r4.next()).Pg(r5);
        goto L10
    }

    public void f(@Nullable String r5, @NotNull BaseImMsg r6) {
        Intrinsics.checkNotNullParameter(r6, "msgItem");
        Collection<com.yy.hiyo.channel.base.service.pluginservice.a> r0 = this.d.values();
        Intrinsics.checkNotNullExpressionValue(r0, "pluginServices.values");
        ArrayList r1 = new ArrayList();
        Iterator<T> r2 = r0.iterator();
    L4:
        if (r2.hasNext() == false) goto L8;
        Object r3 = r2.next();
        if ((r3 instanceof com.yy.hiyo.channel.service.a) == false) goto L4;
        r1.add(r3);
        goto L4
    L8:
        Iterator r4 = r1.iterator();
    L10:
        if (r4.hasNext() == false) goto L12;
        ((com.yy.hiyo.channel.service.a) r4.next()).Vg(r5, r6);
        goto L10
    }

    public void g(@NotNull NotifyDataDefine.SetAnnouncement r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        Collection<com.yy.hiyo.channel.base.service.pluginservice.a> r0 = this.d.values();
        Intrinsics.checkNotNullExpressionValue(r0, "pluginServices.values");
        ArrayList r1 = new ArrayList();
        Iterator<T> r2 = r0.iterator();
    L4:
        if (r2.hasNext() == false) goto L8;
        Object r3 = r2.next();
        if ((r3 instanceof com.yy.hiyo.channel.service.a) == false) goto L4;
        r1.add(r3);
        goto L4
    L8:
        Iterator r4 = r1.iterator();
    L10:
        if (r4.hasNext() == false) goto L12;
        ((com.yy.hiyo.channel.service.a) r4.next()).Wg(r5);
        goto L10
    }

    public void h(@NotNull NotifyDataDefine.SetGuestSpeakLimit r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        Collection<com.yy.hiyo.channel.base.service.pluginservice.a> r0 = this.d.values();
        Intrinsics.checkNotNullExpressionValue(r0, "pluginServices.values");
        ArrayList r1 = new ArrayList();
        Iterator<T> r2 = r0.iterator();
    L4:
        if (r2.hasNext() == false) goto L8;
        Object r3 = r2.next();
        if ((r3 instanceof com.yy.hiyo.channel.service.a) == false) goto L4;
        r1.add(r3);
        goto L4
    L8:
        Iterator r4 = r1.iterator();
    L10:
        if (r4.hasNext() == false) goto L12;
        ((com.yy.hiyo.channel.service.a) r4.next()).Xg(r5);
        goto L10
    }

    public void i(@Nullable NotifyDataDefine.SetJoinMode r5) {
        Collection<com.yy.hiyo.channel.base.service.pluginservice.a> r0 = this.d.values();
        Intrinsics.checkNotNullExpressionValue(r0, "pluginServices.values");
        ArrayList r1 = new ArrayList();
        Iterator<T> r2 = r0.iterator();
    L4:
        if (r2.hasNext() == false) goto L8;
        Object r3 = r2.next();
        if ((r3 instanceof com.yy.hiyo.channel.service.a) == false) goto L4;
        r1.add(r3);
        goto L4
    L8:
        Iterator r4 = r1.iterator();
    L10:
        if (r4.hasNext() == false) goto L12;
        ((com.yy.hiyo.channel.service.a) r4.next()).ah(r5);
        goto L10
    }

    public void j(@NotNull NotifyDataDefine.SetName r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        Collection<com.yy.hiyo.channel.base.service.pluginservice.a> r0 = this.d.values();
        Intrinsics.checkNotNullExpressionValue(r0, "pluginServices.values");
        ArrayList r1 = new ArrayList();
        Iterator<T> r2 = r0.iterator();
    L4:
        if (r2.hasNext() == false) goto L8;
        Object r3 = r2.next();
        if ((r3 instanceof com.yy.hiyo.channel.service.a) == false) goto L4;
        r1.add(r3);
        goto L4
    L8:
        Iterator r4 = r1.iterator();
    L10:
        if (r4.hasNext() == false) goto L12;
        ((com.yy.hiyo.channel.service.a) r4.next()).dh(r5);
        goto L10
    }

    public void k(@NotNull NotifyDataDefine.SetRole r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        Collection<com.yy.hiyo.channel.base.service.pluginservice.a> r0 = this.d.values();
        Intrinsics.checkNotNullExpressionValue(r0, "pluginServices.values");
        ArrayList r1 = new ArrayList();
        Iterator<T> r2 = r0.iterator();
    L4:
        if (r2.hasNext() == false) goto L8;
        Object r3 = r2.next();
        if ((r3 instanceof com.yy.hiyo.channel.service.a) == false) goto L4;
        r1.add(r3);
        goto L4
    L8:
        Iterator r4 = r1.iterator();
    L10:
        if (r4.hasNext() == false) goto L12;
        ((com.yy.hiyo.channel.service.a) r4.next()).fh(r5);
        goto L10
    }

    public void l(@NotNull NotifyDataDefine.SetSpeakMode r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        Collection<com.yy.hiyo.channel.base.service.pluginservice.a> r0 = this.d.values();
        Intrinsics.checkNotNullExpressionValue(r0, "pluginServices.values");
        ArrayList r1 = new ArrayList();
        Iterator<T> r2 = r0.iterator();
    L4:
        if (r2.hasNext() == false) goto L8;
        Object r3 = r2.next();
        if ((r3 instanceof com.yy.hiyo.channel.service.a) == false) goto L4;
        r1.add(r3);
        goto L4
    L8:
        Iterator r4 = r1.iterator();
    L10:
        if (r4.hasNext() == false) goto L12;
        ((com.yy.hiyo.channel.service.a) r4.next()).hh(r5);
        goto L10
    }

    public void m(@NotNull NotifyDataDefine.SetVoiceEnterMode r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        Collection<com.yy.hiyo.channel.base.service.pluginservice.a> r0 = this.d.values();
        Intrinsics.checkNotNullExpressionValue(r0, "pluginServices.values");
        ArrayList r1 = new ArrayList();
        Iterator<T> r2 = r0.iterator();
    L4:
        if (r2.hasNext() == false) goto L8;
        Object r3 = r2.next();
        if ((r3 instanceof com.yy.hiyo.channel.service.a) == false) goto L4;
        r1.add(r3);
        goto L4
    L8:
        Iterator r4 = r1.iterator();
    L10:
        if (r4.hasNext() == false) goto L12;
        ((com.yy.hiyo.channel.service.a) r4.next()).ih(r5);
        goto L10
    }

    public void n() {
        this.b = false;
        Collection<com.yy.hiyo.channel.base.service.pluginservice.a> r0 = this.d.values();
        Intrinsics.checkNotNullExpressionValue(r0, "pluginServices.values");
        Iterator<T> r1 = r0.iterator();
    L4:
        if (r1.hasNext() == false) goto L6;
        ((com.yy.hiyo.channel.base.service.pluginservice.a) r1.next()).onDestroy();
        goto L4
    }

    public void o(@Nullable String r5, @Nullable NotifyDataDefine.FamilyShowNotify r6) {
        Collection<com.yy.hiyo.channel.base.service.pluginservice.a> r0 = this.d.values();
        Intrinsics.checkNotNullExpressionValue(r0, "pluginServices.values");
        ArrayList r1 = new ArrayList();
        Iterator<T> r2 = r0.iterator();
    L4:
        if (r2.hasNext() == false) goto L8;
        Object r3 = r2.next();
        if ((r3 instanceof com.yy.hiyo.channel.service.a) == false) goto L4;
        r1.add(r3);
        goto L4
    L8:
        Iterator r4 = r1.iterator();
    L10:
        if (r4.hasNext() == false) goto L12;
        ((com.yy.hiyo.channel.service.a) r4.next()).qh(r5, r6);
        goto L10
    }

    public void p(boolean r5, @NotNull ChannelDetailInfo r6, @NotNull x r7) {
        Intrinsics.checkNotNullParameter(r6, "info");
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.DATA);
        this.b = true;
        Collection<com.yy.hiyo.channel.base.service.pluginservice.a> r0 = this.d.values();
        Intrinsics.checkNotNullExpressionValue(r0, "pluginServices.values");
        ArrayList r1 = new ArrayList();
        Iterator<T> r2 = r0.iterator();
    L4:
        if (r2.hasNext() == false) goto L8;
        Object r3 = r2.next();
        if ((r3 instanceof com.yy.hiyo.channel.service.a) == false) goto L4;
        r1.add(r3);
        goto L4
    L8:
        Iterator r4 = r1.iterator();
    L10:
        if (r4.hasNext() == false) goto L12;
        ((com.yy.hiyo.channel.service.a) r4.next()).sh(r5, r6, r7);
        goto L10
    }

    public void q() {
        Collection<com.yy.hiyo.channel.base.service.pluginservice.a> r0 = this.d.values();
        Intrinsics.checkNotNullExpressionValue(r0, "pluginServices.values");
        ArrayList r1 = new ArrayList();
        Iterator<T> r2 = r0.iterator();
    L4:
        if (r2.hasNext() == false) goto L8;
        Object r3 = r2.next();
        if ((r3 instanceof com.yy.hiyo.channel.service.a) == false) goto L4;
        r1.add(r3);
        goto L4
    L8:
        Iterator r4 = r1.iterator();
    L10:
        if (r4.hasNext() == false) goto L12;
        ((com.yy.hiyo.channel.service.a) r4.next()).uh();
        goto L10
    }

    public void r() {
        this.b = false;
        Collection<com.yy.hiyo.channel.base.service.pluginservice.a> r0 = this.d.values();
        Intrinsics.checkNotNullExpressionValue(r0, "pluginServices.values");
        ArrayList r1 = new ArrayList();
        Iterator<T> r2 = r0.iterator();
    L4:
        if (r2.hasNext() == false) goto L8;
        Object r3 = r2.next();
        if ((r3 instanceof com.yy.hiyo.channel.service.a) == false) goto L4;
        r1.add(r3);
        goto L4
    L8:
        Iterator r4 = r1.iterator();
    L10:
        if (r4.hasNext() == false) goto L12;
        ((com.yy.hiyo.channel.service.a) r4.next()).xh();
        goto L10
    }

    public void s(@NotNull q r5) {
        Intrinsics.checkNotNullParameter(r5, "notify");
        Collection<com.yy.hiyo.channel.base.service.pluginservice.a> r0 = this.d.values();
        Intrinsics.checkNotNullExpressionValue(r0, "pluginServices.values");
        ArrayList r1 = new ArrayList();
        Iterator<T> r2 = r0.iterator();
    L4:
        if (r2.hasNext() == false) goto L8;
        Object r3 = r2.next();
        if ((r3 instanceof com.yy.hiyo.channel.service.a) == false) goto L4;
        r1.add(r3);
        goto L4
    L8:
        Iterator r4 = r1.iterator();
    L10:
        if (r4.hasNext() == false) goto L12;
        ((com.yy.hiyo.channel.service.a) r4.next()).yh(r5);
        goto L10
    }

    public void t(@NotNull EnterParam r5) {
        Intrinsics.checkNotNullParameter(r5, "enterParam");
        Collection<com.yy.hiyo.channel.base.service.pluginservice.a> r0 = this.d.values();
        Intrinsics.checkNotNullExpressionValue(r0, "pluginServices.values");
        ArrayList r1 = new ArrayList();
        Iterator<T> r2 = r0.iterator();
    L4:
        if (r2.hasNext() == false) goto L8;
        Object r3 = r2.next();
        if ((r3 instanceof com.yy.hiyo.channel.service.a) == false) goto L4;
        r1.add(r3);
        goto L4
    L8:
        Iterator r4 = r1.iterator();
    L10:
        if (r4.hasNext() == false) goto L12;
        ((com.yy.hiyo.channel.service.a) r4.next()).zh(r5);
        goto L10
    }

    public void u(@NotNull String r5, long r6) {
        Intrinsics.checkNotNullParameter(r5, "groupId");
        Collection<com.yy.hiyo.channel.base.service.pluginservice.a> r0 = this.d.values();
        Intrinsics.checkNotNullExpressionValue(r0, "pluginServices.values");
        ArrayList r1 = new ArrayList();
        Iterator<T> r2 = r0.iterator();
    L4:
        if (r2.hasNext() == false) goto L8;
        Object r3 = r2.next();
        if ((r3 instanceof com.yy.hiyo.channel.service.a) == false) goto L4;
        r1.add(r3);
        goto L4
    L8:
        Iterator r4 = r1.iterator();
    L10:
        if (r4.hasNext() == false) goto L12;
        ((com.yy.hiyo.channel.service.a) r4.next()).Bh(r5, r6);
        goto L10
    }

    public void v(boolean r5) {
        Collection<com.yy.hiyo.channel.base.service.pluginservice.a> r0 = this.d.values();
        Intrinsics.checkNotNullExpressionValue(r0, "pluginServices.values");
        ArrayList r1 = new ArrayList();
        Iterator<T> r2 = r0.iterator();
    L4:
        if (r2.hasNext() == false) goto L8;
        Object r3 = r2.next();
        if ((r3 instanceof com.yy.hiyo.channel.service.a) == false) goto L4;
        r1.add(r3);
        goto L4
    L8:
        Iterator r4 = r1.iterator();
    L10:
        if (r4.hasNext() == false) goto L12;
        ((com.yy.hiyo.channel.service.a) r4.next()).Lh(r5);
        goto L10
    }

    public final <T extends com.yy.hiyo.channel.base.service.pluginservice.a> void w(@NotNull Class<T> r2, @NotNull com.yy.hiyo.channel.base.service.pluginservice.b<T> r3) {
        Intrinsics.checkNotNullParameter(r2, "cls");
        Intrinsics.checkNotNullParameter(r3, "creator");
        this.c.put(r2, r3);
    }
}
