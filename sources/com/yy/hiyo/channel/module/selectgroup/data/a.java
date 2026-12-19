package com.yy.hiyo.channel.module.selectgroup.data;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.config.GroupChatClassificationData;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.l;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    @NotNull
    private String a;

    @NotNull
    private String b;
    private int c;
    private int d;
    private int e;
    private boolean f;
    private int g;

    @NotNull
    private String h;

    @NotNull
    private String i;

    @Nullable
    private GroupChatClassificationData j;
    private boolean k;

    @NotNull
    private String l;

    @NotNull
    private String m;

    public a() {
        this.a = "";
        this.b = "";
        this.h = "";
        this.i = "";
        this.k = true;
        this.l = "";
        this.m = "";
    }

    public final void a(@NotNull ChannelDetailInfo r3) {
        Intrinsics.checkNotNullParameter(r3, "channelDetailInfo");
        ChannelInfo r0 = r3.baseInfo;
        int r1 = r0.firstType;
        if (r1 == 0) goto L5;
        this.e = r1;
    L8:
        this.j = ((l) ServiceManagerProxy.getService(l.class)).Lg(this.e);
        String r2 = r3.baseInfo.name;
        Intrinsics.checkNotNullExpressionValue(r2, "channelDetailInfo.baseInfo.name");
        this.b = r2;
        String r4 = r3.baseInfo.avatar;
        Intrinsics.checkNotNullExpressionValue(r4, "channelDetailInfo.baseInfo.avatar");
        this.a = r4;
        String r5 = r3.baseInfo.getChannelId();
        Intrinsics.checkNotNullExpressionValue(r5, "channelDetailInfo.baseInfo.channelId");
        this.i = r5;
        String r6 = r3.baseInfo.password;
        Intrinsics.checkNotNullExpressionValue(r6, "channelDetailInfo.baseInfo.password");
        this.l = r6;
        this.k = false;
        ChannelInfo r7 = r3.baseInfo;
        this.g = r7.version;
        String r8 = r7.pid;
        Intrinsics.checkNotNullExpressionValue(r8, "channelDetailInfo.baseInfo.pid");
        this.m = r8;
        return;
    L5:
        int r9 = r0.secondType;
        if (r9 == 0) goto L8;
        this.e = r9;
        goto L8
    }

    @NotNull
    public final String b() {
        return this.a;
    }

    @NotNull
    public final String c() {
        return this.i;
    }

    public final int d() {
        return this.d;
    }

    @NotNull
    public final String e() {
        return this.b;
    }

    @NotNull
    public final String f() {
        return this.l;
    }

    @Nullable
    public final GroupChatClassificationData g() {
        return this.j;
    }

    public final int h() {
        return this.e;
    }

    public final int i() {
        return this.c;
    }

    public final boolean j() {
        return this.f;
    }

    public final void k(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.a = r2;
    }

    public final void l(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.i = r2;
    }

    public final void m(int r1) {
        this.d = r1;
    }

    public final void n(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.b = r2;
    }

    public final void o(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.l = r2;
    }

    public final void p(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.m = r2;
    }

    public final void q(boolean r1) {
        this.f = r1;
    }

    public final void r(boolean r1) {
        this.k = r1;
    }

    public final void s(@Nullable GroupChatClassificationData r1) {
        this.j = r1;
    }

    public final void t(int r1) {
        this.e = r1;
    }

    @NotNull
    public String toString() {
        return "SelectChannelInfo(avatar='" + this.a + "', name='" + this.b + "', totalNum=" + this.c + ", limitNum=" + this.d + ", tagId=" + this.e + ", isSelect=" + this.f + ", version=" + this.g + ", ownerAvatar='" + this.h + "', cid='" + this.i + "', tagData=" + this.j + ", showDivider=" + this.k + ", password='" + this.l + "', pid='" + this.m + "')";
    }

    public final void u(int r1) {
        this.c = r1;
    }

    public final void v(int r1) {
        this.g = r1;
    }
}
