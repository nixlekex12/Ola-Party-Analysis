package com.yy.hiyo.channel.component.invite.friendV2;

import android.content.Context;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.s1;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.channel.component.invite.InvitePanelFrom;
import com.yy.hiyo.channel.component.invite.friend.behavior.g;
import com.yy.hiyo.channel.component.invite.friendV2.channel.ChannelItemHolder;
import com.yy.hiyo.channel.component.invite.friendV2.recommend.RecommendPageHolder;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class d implements com.yy.hiyo.channel.component.invite.friendV2.b {

    @NotNull
    private final FriendPageData a;

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ d a;
        final /* synthetic */ Context b;
        final /* synthetic */ j c;
        final /* synthetic */ g d;
        final /* synthetic */ com.yy.hiyo.channel.component.invite.friend.b f;
        final /* synthetic */ com.yy.hiyo.channel.component.invite.friend.data.j g;
        final /* synthetic */ InvitePanelFrom h;

        public a(d r1, Context r2, j r3, g r4, com.yy.hiyo.channel.component.invite.friend.b r5, com.yy.hiyo.channel.component.invite.friend.data.j r6, InvitePanelFrom r7) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.f = r5;
            this.g = r6;
            this.h = r7;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.getData().getHolderList().d(r.p(new com.yy.hiyo.channel.component.invite.friendV2.c[]{new com.yy.hiyo.channel.component.invite.friendV2.friend.d(this.b, this.c, this.d, this.f, this.g, this.h), new RecommendPageHolder(this.b, this.c, this.d, this.f), new ChannelItemHolder(this.b, this.c, this.d)}));
            if (s1.r(d1.n("key_time_to_open_share_panel", 0), System.currentTimeMillis()) == false) goto L9;
            int r1 = d1.l("key_share_panel_position", 0);
            if (r1 >= this.a.getData().getHolderList().size()) goto L8;
            if (r1 < 0) goto L8;
            this.a.getData().setCurrentHolderPosition(new CurrentHolderPosition(r1, CurrentHolderPosition.From.DEFAULT));
        L8:
            d1.w("key_share_panel_open_times_today", d1.k("key_share_panel_open_times_today") + 1);
        L10:
            d1.x("key_time_to_open_share_panel", System.currentTimeMillis());
            return;
        L9:
            this.a.getData().setCurrentHolderPosition(CurrentHolderPosition.c.a());
            d1.w("key_share_panel_open_times_today", 1);
            goto L10
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ d a;

        public b(d r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.getData().getHolderList().clear();
            this.a.getData().setCurrentHolderPosition(CurrentHolderPosition.c.a());
        }
    }

    @SourceDebugExtension
    public static final class c implements Runnable {
        final /* synthetic */ d a;
        final /* synthetic */ CurrentHolderPosition b;

        public c(d r1, CurrentHolderPosition r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.a.getData().getCurrentHolderPosition().b() != this.b.b()) goto L6;
            m.l("FriendPageService", "position is the same.", new Object[0]);
            return;
        L6:
            if (this.b.b() < this.a.getData().getHolderList().size()) goto L8;
        L11:
            m.l("FriendPageService", "invalid pos '" + this.b + "', just return!", new Object[0]);
            return;
        L8:
            if (this.b.b() < 0) goto L11;
            d1.w("key_share_panel_position", this.b.b());
            this.a.getData().setCurrentHolderPosition(this.b);
        }
    }

    public d() {
        this.a = new FriendPageData();
    }

    @Override // com.yy.hiyo.channel.component.invite.friendV2.b
    public void D7(@NotNull Context r16, @NotNull j r17, @NotNull g r18, @NotNull com.yy.hiyo.channel.component.invite.friend.b r19, @NotNull com.yy.hiyo.channel.component.invite.friend.data.j r20, @NotNull InvitePanelFrom r21) {
        Intrinsics.checkNotNullParameter(r16, "context");
        Intrinsics.checkNotNullParameter(r17, "channel");
        Intrinsics.checkNotNullParameter(r18, "friendInviteBehavior");
        Intrinsics.checkNotNullParameter(r19, "friendListCallback");
        Intrinsics.checkNotNullParameter(r20, "friendDataProvider");
        Intrinsics.checkNotNullParameter(r21, RemoteMessageConst.FROM);
        if (u.O() == false) goto L13;
        getData().getHolderList().d(r.p(new com.yy.hiyo.channel.component.invite.friendV2.c[]{new com.yy.hiyo.channel.component.invite.friendV2.friend.d(r16, r17, r18, r19, r20, r21), new RecommendPageHolder(r16, r17, r18, r19), new ChannelItemHolder(r16, r17, r18)}));
        if (s1.r(d1.n("key_time_to_open_share_panel", 0), System.currentTimeMillis()) == false) goto L11;
        int r0 = d1.l("key_share_panel_position", 0);
        if (r0 >= getData().getHolderList().size()) goto L10;
        if (r0 < 0) goto L10;
        getData().setCurrentHolderPosition(new CurrentHolderPosition(r0, CurrentHolderPosition.From.DEFAULT));
    L10:
        d1.w("key_share_panel_open_times_today", d1.k("key_share_panel_open_times_today") + 1);
    L12:
        d1.x("key_time_to_open_share_panel", System.currentTimeMillis());
        return;
    L11:
        getData().setCurrentHolderPosition(CurrentHolderPosition.c.a());
        d1.w("key_share_panel_open_times_today", 1);
        goto L12
    L13:
        u.W(new a(this, r16, r17, r18, r19, r20, r21));
    }

    @Override // com.yy.hiyo.channel.component.invite.friendV2.b
    public void Oa() {
        if (u.O() == false) goto L5;
        getData().getHolderList().clear();
        getData().setCurrentHolderPosition(CurrentHolderPosition.c.a());
        return;
    L5:
        u.W(new b(this));
    }

    @Override // com.yy.hiyo.channel.component.invite.friendV2.b
    public void bs(@NotNull CurrentHolderPosition r5) {
        Intrinsics.checkNotNullParameter(r5, "pos");
        if (u.O() == true) goto L5;
        u.W(new c(this, r5));
        return;
    L5:
        if (getData().getCurrentHolderPosition().b() != r5.b()) goto L8;
        m.l("FriendPageService", "position is the same.", new Object[0]);
        return;
    L8:
        if (r5.b() < getData().getHolderList().size()) goto L10;
    L13:
        m.l("FriendPageService", "invalid pos '" + r5 + "', just return!", new Object[0]);
        return;
    L10:
        if (r5.b() < 0) goto L13;
        d1.w("key_share_panel_position", r5.b());
        getData().setCurrentHolderPosition(r5);
    }

    @Override // com.yy.hiyo.channel.component.invite.friendV2.b
    @NotNull
    public FriendPageData getData() {
        return this.a;
    }
}
