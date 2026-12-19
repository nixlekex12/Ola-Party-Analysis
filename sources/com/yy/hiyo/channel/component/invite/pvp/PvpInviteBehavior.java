package com.yy.hiyo.channel.component.invite.pvp;

import android.text.TextUtils;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.dialog.m0;
import com.yy.base.utils.x0;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.proto.r;
import com.yy.hiyo.share.base.dataprovider.ShareDataProvider;
import com.yy.socialplatformbase.data.HagoShareData;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.room.srv.follow.EPath;
import net.ihago.room.srv.follow.InviteFansReq;
import net.ihago.room.srv.follow.InviteFansRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class PvpInviteBehavior extends com.yy.hiyo.channel.component.invite.friend.behavior.a {

    @NotNull
    public static final a i = null;

    @NotNull
    private final com.yy.hiyo.mvp.base.h d;

    @Nullable
    private IComGameCallAppCallBack e;

    @NotNull
    private final com.yy.framework.core.ui.dialog.frame.h f;

    @NotNull
    private final kotlin.j g;

    @NotNull
    private final kotlin.j h;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.hiyo.share.base.g {
        b() {
        }

        @Override // com.yy.hiyo.share.base.g
        public void a(@NotNull com.yy.hiyo.share.base.g.a r2) {
            Intrinsics.checkNotNullParameter(r2, "result");
        }
    }

    public static final class c extends com.yy.hiyo.proto.callback.d<InviteFansRes> {
        final /* synthetic */ com.yy.hiyo.channel.component.invite.callback.a d;
        final /* synthetic */ String f;
        final /* synthetic */ String g;

        c(com.yy.hiyo.channel.component.invite.callback.a r1, String r2, String r3) {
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
            com.yy.base.logger.m.l("PvpInviteBehavior", "retryWhenError, canRetry=%s, reason=%s, code=%s", new Object[]{Boolean.valueOf(r3), r4, Integer.valueOf(r5)});
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r4) {
            com.yy.hiyo.channel.component.invite.callback.a r0 = this.d;
            if (r0 == null) goto L5;
            r0.onError(-1);
        L5:
            com.yy.base.logger.m.l("PvpInviteBehavior", "retryWhenTimeout, canRetry=%s", new Object[]{Boolean.valueOf(r4)});
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(InviteFansRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull InviteFansRes r3, long r4, @NotNull String r6) {
            Intrinsics.checkNotNullParameter(r3, CrashHianalyticsData.MESSAGE);
            Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.MessageBody.MSG);
            com.yy.base.logger.m.l("PvpInviteBehavior", "onResponse, code=%s, msg=%s", new Object[]{Long.valueOf(r4), r6});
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

    public static final class d implements com.yy.hiyo.share.base.dataprovider.b {
        final /* synthetic */ PvpInviteBehavior a;

        d(PvpInviteBehavior r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.share.base.dataprovider.b
        public void a() {
            PvpInviteBehavior.p(this.a).a();
        }

        @Override // com.yy.hiyo.share.base.dataprovider.b
        public void onStart() {
            PvpInviteBehavior.p(this.a).x(new m0());
        }
    }

    public static final class e implements com.yy.hiyo.share.base.g {
        e() {
        }

        @Override // com.yy.hiyo.share.base.g
        public void a(@NotNull com.yy.hiyo.share.base.g.a r2) {
            Intrinsics.checkNotNullParameter(r2, "result");
        }
    }

    static {
        i = new a(null);
    }

    public PvpInviteBehavior(@NotNull com.yy.hiyo.mvp.base.h r2, @Nullable IComGameCallAppCallBack r3) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super(r2);
        this.d = r2;
        this.e = r3;
        this.f = new com.yy.framework.core.ui.dialog.frame.h(r2.getContext());
        this.g = kotlin.k.b(new PvpInviteBehavior$mPlatformShareData$2(this));
        this.h = kotlin.k.b(new PvpInviteBehavior$mShareDataProvider$2(this));
    }

    public static /* synthetic */ void m(PvpInviteBehavior r0, com.yy.appbase.invite.a r1, com.yy.hiyo.share.base.n r2) {
        v(r0, r1, r2);
    }

    public static /* synthetic */ void n(int r0, PvpInviteBehavior r1, com.yy.hiyo.share.base.n r2) {
        w(r0, r1, r2);
    }

    public static /* synthetic */ void o(PvpInviteBehavior r0, String r1, com.yy.hiyo.share.base.n r2) {
        u(r0, r1, r2);
    }

    public static final /* synthetic */ com.yy.framework.core.ui.dialog.frame.h p(PvpInviteBehavior r0) {
        return r0.f;
    }

    private final void q(int r28, com.yy.hiyo.share.base.n r29, Function1<? super HagoShareData.a, Unit> r30) {
        String r3 = x0.k(R.string.tips_room_act_invite_title);
        String r4 = x0.k(R.string.tips_room_act_invite_desc);
        HagoShareData.c r5 = HagoShareData.Companion;
        long r7 = com.yy.appbase.account.b.n();
        Intrinsics.checkNotNullExpressionValue(r3, "title");
        Intrinsics.checkNotNullExpressionValue(r4, RemoteMessageConst.Notification.CONTENT);
        HagoShareData.a r6 = new HagoShareData.a(2, "activity", r7, "", r3, "", r4, com.yy.base.env.a.a() + "game/openSoloshowPvp", "https://o-static.ihago.net/hgx/8c29688fd2b296f16e717dcf836899e3/f-b-fen-xiang.png", 0, null, null, null, null, null, null, 0, 0, 261632, null);
        r6.C(0);
        if (r30 == null) goto L5;
        r30.invoke(r6);
    L5:
        HagoShareData r2 = r6.a();
        IComGameCallAppCallBack r8 = this.e;
        if (r8 == null) goto L8;
        JSONObject r9 = com.yy.base.utils.json.a.e();
        r9.put("success", true);
        r8.callGame(r9.toString());
    L8:
        this.e = null;
        r29.h(r2);
        ((com.yy.hiyo.share.base.c) ServiceManagerProxy.getService(com.yy.hiyo.share.base.c.class)).LB(r28, r29, new b());
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void r(PvpInviteBehavior r0, int r1, com.yy.hiyo.share.base.n r2, Function1 r3, int r4, Object r5) {
        if ((r4 & 4) == 0) goto L5;
        r3 = null;
    L5:
        r0.q(r1, r2, r3);
    }

    private final com.yy.hiyo.channel.base.bean.invite.c s() {
        return (com.yy.hiyo.channel.base.bean.invite.c) this.g.getValue();
    }

    private final p t() {
        return (p) this.h.getValue();
    }

    private static final void u(final PvpInviteBehavior r1, final String r2, com.yy.hiyo.share.base.n r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r3, "shareBundle");
        r1.q(16, r3, new PvpInviteBehavior$onInviteChannel$1$1(r1, r2));
    }

    private static final void v(final PvpInviteBehavior r1, final com.yy.appbase.invite.a r2, com.yy.hiyo.share.base.n r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r3, "shareBundle");
        r1.q(16, r3, new PvpInviteBehavior$onInviteFriend$1$1(r1, r2));
    }

    private static final void w(int r7, PvpInviteBehavior r8, com.yy.hiyo.share.base.n r9) {
        Intrinsics.checkNotNullParameter(r8, "this$0");
        if (r7 == 13) goto L9;
        switch(r7) {
            case 17: goto L9;
            case 18: goto L9;
            case 19: goto L9;
            default: goto L5;
        };
    L5:
        IComGameCallAppCallBack r0 = r8.e;
        if (r0 == null) goto L8;
        JSONObject r1 = com.yy.base.utils.json.a.e();
        r1.put("success", true);
        r0.callGame(r1.toString());
    L8:
        r8.e = null;
        ((com.yy.hiyo.share.base.c) ServiceManagerProxy.getService(com.yy.hiyo.share.base.c.class)).LB(r7, r9, new e());
        return;
    L9:
        Intrinsics.checkNotNullExpressionValue(r9, "shareBundle");
        r(r8, r7, r9, null, 4, null);
    }

    @Override // com.yy.hiyo.channel.component.invite.friend.behavior.a, com.yy.hiyo.channel.component.invite.friend.behavior.g
    public void a(final int r3) {
        k().o = r3;
        com.yy.hiyo.share.base.c r0 = (com.yy.hiyo.share.base.c) ServiceManagerProxy.getService(com.yy.hiyo.share.base.c.class);
        if (r0 != null) goto L6;
        return;
    L6:
        if (r3 != 10) goto L8;
    L18:
        f().M();
        f().b(new d(this));
        f().d(new h(r3, this));
        return;
    L8:
        if (r3 == 5) goto L18;
        if (r3 == 9) goto L18;
        if (r3 == 13) goto L18;
        if (r3 == 17) goto L18;
        if (r0.sj(r3) == true) goto L18;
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
        return s();
    }

    @Override // com.yy.hiyo.channel.component.invite.friend.behavior.g
    public void d(@Nullable final com.yy.appbase.invite.a r6, @Nullable com.yy.hiyo.channel.component.invite.callback.b r7) {
        if (r6 != null) goto L6;
        com.yy.base.logger.m.d("PvpInviteBehavior", "onInviteFriend data is null", new Object[0]);
        return;
    L6:
        com.yy.base.logger.m.l("PvpInviteBehavior", "onInviteFriend, uid=%d", new Object[]{Long.valueOf(r6.a.i())});
        f().d(new g(this, r6));
        if (r7 == null) goto L10;
        r7.onSuccess();
        return;
    }

    @Override // com.yy.hiyo.channel.component.invite.friend.behavior.g
    @NotNull
    public ShareDataProvider f() {
        return t();
    }

    @Override // com.yy.hiyo.channel.component.invite.friend.behavior.a, com.yy.hiyo.channel.component.invite.friend.behavior.g
    public void g(@Nullable final String r3) {
        f().d(new i(this, r3));
    }

    @Override // com.yy.hiyo.channel.component.invite.friend.behavior.a, com.yy.hiyo.channel.component.invite.friend.behavior.g
    public void i(@NotNull String r4, @NotNull String r5, @Nullable com.yy.hiyo.channel.component.invite.callback.a r6) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.CHANNEL_ID);
        Intrinsics.checkNotNullParameter(r5, "pid");
        com.yy.base.logger.m.l("PvpInviteBehavior", "inviteAllFans, channelId=%s, pid=%s", new Object[]{r4, r5});
        if (TextUtils.isEmpty(r5) == true) goto L6;
        r.o().I(r4, new InviteFansReq.Builder().pid(r5).path(Integer.valueOf(EPath.PATH_CHANNEL.getValue())).build(), new c(r6, r4, r5));
        return;
    }
}
