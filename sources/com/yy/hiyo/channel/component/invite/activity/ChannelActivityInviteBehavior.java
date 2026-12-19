package com.yy.hiyo.channel.component.invite.activity;

import android.text.TextUtils;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.callback.t;
import com.yy.appbase.service.g0;
import com.yy.base.logger.m;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.invite.InviteData;
import com.yy.hiyo.channel.component.invite.InvitePresenter;
import com.yy.hiyo.mvp.base.h;
import com.yy.hiyo.proto.r;
import com.yy.hiyo.share.base.dataprovider.ShareDataProvider;
import java.util.List;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import net.ihago.room.srv.follow.EPath;
import net.ihago.room.srv.follow.InviteFansReq;
import net.ihago.room.srv.follow.InviteFansRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class ChannelActivityInviteBehavior extends com.yy.hiyo.channel.component.invite.friend.behavior.a {

    @NotNull
    public static final a i = null;

    @NotNull
    private final h d;

    @Nullable
    private final InvitePresenter.j e;

    @Nullable
    private com.yy.hiyo.channel.base.bean.invite.c f;

    @Nullable
    private com.yy.hiyo.channel.component.invite.activity.b g;

    @NotNull
    private final j h;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends com.yy.hiyo.proto.callback.d<InviteFansRes> {
        final /* synthetic */ com.yy.hiyo.channel.component.invite.callback.a d;
        final /* synthetic */ String f;
        final /* synthetic */ String g;

        b(com.yy.hiyo.channel.component.invite.callback.a r1, String r2, String r3) {
            this.d = r1;
            this.f = r2;
            this.g = r3;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r3, @NotNull String r4, int r5) {
            Intrinsics.checkNotNullParameter(r4, "reason");
            com.yy.hiyo.channel.component.invite.callback.a r0 = this.d;
            if (r0 == null) goto L5;
            r0.onError(r5);
        L5:
            m.l("FTVoiceRoomDefaultFriendInviteBehavior", "retryWhenError, canRetry=%s, reason=%s, code=%s", new Object[]{Boolean.valueOf(r3), r4, Integer.valueOf(r5)});
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r4) {
            com.yy.hiyo.channel.component.invite.callback.a r0 = this.d;
            if (r0 == null) goto L5;
            r0.onError(-1);
        L5:
            m.l("FTVoiceRoomDefaultFriendInviteBehavior", "retryWhenTimeout, canRetry=%s", new Object[]{Boolean.valueOf(r4)});
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(InviteFansRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull InviteFansRes r3, long r4, @NotNull String r6) {
            Intrinsics.checkNotNullParameter(r3, CrashHianalyticsData.MESSAGE);
            Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.MessageBody.MSG);
            m.l("FTVoiceRoomDefaultFriendInviteBehavior", "onResponse, code=%s, msg=%s", new Object[]{Long.valueOf(r4), r6});
            if (r.u(r4) == false) goto L7;
            com.yy.hiyo.channel.component.invite.callback.a r5 = this.d;
            if (r5 == null) goto L11;
            r5.onSuccess(this.f, this.g);
            return;
        L11:
            return;
        L7:
            com.yy.hiyo.channel.component.invite.callback.a r7 = this.d;
            if (r7 == null) goto L13;
            r7.onError((int) r4);
            return;
        }
    }

    public static final class c implements t {
        final /* synthetic */ com.yy.hiyo.channel.component.invite.callback.b a;
        final /* synthetic */ ChannelActivityInviteBehavior b;
        final /* synthetic */ com.yy.appbase.invite.a c;

        c(com.yy.hiyo.channel.component.invite.callback.b r1, ChannelActivityInviteBehavior r2, com.yy.appbase.invite.a r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(@NotNull String r1, long r2) {
            Intrinsics.checkNotNullParameter(r1, "reason");
            com.yy.hiyo.channel.component.invite.callback.b r3 = this.a;
            if (r3 == null) goto L6;
            r3.a(3);
            return;
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(@NotNull List<? extends UserInfoKS> r5) {
            Intrinsics.checkNotNullParameter(r5, "userInfo");
            if (com.yy.base.utils.r.f(r5) == false) goto L8;
            com.yy.hiyo.channel.component.invite.callback.b r6 = this.a;
            if (r6 == null) goto L17;
            r6.a(3);
            return;
        L17:
            return;
        L8:
            String r7 = r5.get(0).region;
            String r1 = this.b.k().m;
            m.l("FTVoiceRoomDefaultFriendInviteBehavior", "channelRegion=%s,userRegion=%s", new Object[]{r1, r7});
            if (com.yy.base.utils.r.e(r7) == false) goto L11;
        L15:
            ChannelActivityInviteBehavior.n(this.b, this.c, this.a);
            return;
        L11:
            if (com.yy.appbase.util.r.a(r1, r7) == false) goto L15;
            com.yy.hiyo.channel.component.invite.callback.b r8 = this.a;
            if (r8 == null) goto L18;
            r8.a(4);
            return;
        }
    }

    static {
        i = new a(null);
    }

    public ChannelActivityInviteBehavior(@NotNull h r2, @Nullable InvitePresenter.j r3) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super(r2);
        this.d = r2;
        this.e = r3;
        this.h = k.b(new ChannelActivityInviteBehavior$shareHelper$2(this));
    }

    public static /* synthetic */ String m() {
        return p();
    }

    public static final /* synthetic */ void n(ChannelActivityInviteBehavior r0, com.yy.appbase.invite.a r1, com.yy.hiyo.channel.component.invite.callback.b r2) {
        r0.r(r1, r2);
    }

    private static final String p() {
        return "voice_room_enter_invite";
    }

    private final ChannelActivityShareHelper q() {
        return (ChannelActivityShareHelper) this.h.getValue();
    }

    private final void r(com.yy.appbase.invite.a r5, com.yy.hiyo.channel.component.invite.callback.b r6) {
        k().o = 18;
        ChannelActivityShareHelper r0 = q();
        InviteData r1 = k();
        Intrinsics.checkNotNullExpressionValue(r1, "inviteData");
        r0.r(r1, String.valueOf(r5.a.i()));
        if (r6 == null) goto L6;
        r6.onSuccess();
        return;
    }

    @Override // com.yy.hiyo.channel.component.invite.friend.behavior.a, com.yy.hiyo.channel.component.invite.friend.behavior.g
    public void a(int r4) {
        k().o = r4;
        ChannelActivityShareHelper r0 = q();
        InviteData r1 = k();
        Intrinsics.checkNotNullExpressionValue(r1, "inviteData");
        r0.m(r4, r1);
        if (r4 != 10) goto L6;
        com.yy.hiyo.cactivity.base.report.a.a.j();
        return;
    L6:
        if (r4 == 13) goto L10;
        com.yy.hiyo.cactivity.base.report.a.a.p();
        return;
    }

    @Override // com.yy.hiyo.channel.component.invite.friend.behavior.g
    @NotNull
    public String b() {
        String r0 = x0.k(R.string.short_title_invite_to_channel_activity);
        Intrinsics.checkNotNullExpressionValue(r0, "getString(R.string.short…vite_to_channel_activity)");
        return r0;
    }

    @Override // com.yy.hiyo.channel.component.invite.friend.behavior.g
    @NotNull
    public com.yy.hiyo.channel.base.bean.invite.c c() {
        if (this.f != null) goto L5;
        com.yy.hiyo.channel.base.bean.invite.c r0 = new com.yy.hiyo.channel.base.bean.invite.c();
        this.f = r0;
        Intrinsics.e(r0);
        r0.f(k());
        c0 r1 = ServiceManagerProxy.d();
        Intrinsics.e(r1);
        List<com.yy.hiyo.share.base.a> r2 = ((com.yy.hiyo.share.base.c) r1.U(com.yy.hiyo.share.base.c.class)).r0(new com.yy.hiyo.channel.component.invite.activity.a());
        com.yy.hiyo.channel.base.bean.invite.c r3 = this.f;
        Intrinsics.e(r3);
        r3.e(r2);
    L5:
        com.yy.hiyo.channel.base.bean.invite.c r4 = this.f;
        Intrinsics.e(r4);
        return r4;
    }

    @Override // com.yy.hiyo.channel.component.invite.friend.behavior.g
    public void d(@NotNull com.yy.appbase.invite.a r5, @NotNull com.yy.hiyo.channel.component.invite.callback.b r6) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        Intrinsics.checkNotNullParameter(r6, "callback");
        m.l("FTVoiceRoomDefaultFriendInviteBehavior", "onInviteFriend, uid=%d", new Object[]{Long.valueOf(r5.a.i())});
        if (k().i != null) goto L5;
    L8:
        InvitePresenter.j r0 = this.e;
        if (r0 == null) goto L14;
        com.yy.appbase.kvo.a r1 = r5.a;
        if (r1 == null) goto L14;
        r0.a(r1.i());
    L14:
        if (k().i != null) goto L16;
    L18:
        r(r5, r6);
        return;
    L16:
        if (k().i.a() == true) goto L18;
        ((g0) ServiceManagerProxy.getService(g0.class)).EB(r5.a.i(), new c(r6, this, r5));
        return;
    L5:
        if (k().i.b() == true) goto L8;
        r6.a(2);
    }

    @Override // com.yy.hiyo.channel.component.invite.friend.behavior.g
    @NotNull
    public ShareDataProvider f() {
        if (this.g != null) goto L5;
        com.yy.hiyo.channel.component.invite.activity.b r0 = new com.yy.hiyo.channel.component.invite.activity.b();
        this.g = r0;
        Intrinsics.e(r0);
        r0.P(c());
    L5:
        com.yy.hiyo.channel.component.invite.activity.b r1 = this.g;
        Intrinsics.e(r1);
        return r1;
    }

    @Override // com.yy.hiyo.channel.component.invite.friend.behavior.a, com.yy.hiyo.channel.component.invite.friend.behavior.g
    public void g(@Nullable String r4) {
        ChannelActivityShareHelper r0 = q();
        InviteData r1 = k();
        Intrinsics.checkNotNullExpressionValue(r1, "inviteData");
        r0.p(r1, r4);
    }

    @Override // com.yy.hiyo.channel.component.invite.friend.behavior.a, com.yy.hiyo.channel.component.invite.friend.behavior.g
    public void i(@NotNull String r4, @NotNull String r5, @NotNull com.yy.hiyo.channel.component.invite.callback.a r6) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.CHANNEL_ID);
        Intrinsics.checkNotNullParameter(r5, "pid");
        Intrinsics.checkNotNullParameter(r6, "callback");
        m.l("FTVoiceRoomDefaultFriendInviteBehavior", "inviteAllFans, channelId=%s, pid=%s", new Object[]{r4, r5});
        if (TextUtils.isEmpty(r5) == true) goto L6;
        r.o().I(r4, new InviteFansReq.Builder().pid(r5).path(Integer.valueOf(EPath.PATH_CHANNEL.getValue())).build(), new b(r6, r4, r5));
        return;
    }

    @NotNull
    public final h o() {
        return this.d;
    }
}
