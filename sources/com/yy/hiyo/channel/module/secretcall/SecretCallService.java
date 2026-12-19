package com.yy.hiyo.channel.module.secretcall;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.squareup.wire.AndroidMessage;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.d1;
import com.yy.framework.core.t;
import com.yy.framework.core.v;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.channel.secretcall.AcceptInfo;
import com.yy.hiyo.channel.secretcall.CallMatchInfo;
import com.yy.hiyo.channel.secretcall.SecretCallData;
import com.yy.hiyo.channel.secretcall.SecretCallMatchInfo;
import com.yy.hiyo.channel.secretcall.SecretCallStatus;
import com.yy.hiyo.proto.r;
import kotlin.Pair;
import kotlin.collections.j0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.channel.srv.secretcall.AcceptInviteReq;
import net.ihago.channel.srv.secretcall.AcceptInviteRes;
import net.ihago.channel.srv.secretcall.CancelMatchReq;
import net.ihago.channel.srv.secretcall.CancelMatchRes;
import net.ihago.channel.srv.secretcall.EndCallReq;
import net.ihago.channel.srv.secretcall.EndCallRes;
import net.ihago.channel.srv.secretcall.InviteType;
import net.ihago.channel.srv.secretcall.RefuseInviteReq;
import net.ihago.channel.srv.secretcall.RefuseInviteRes;
import net.ihago.channel.srv.secretcall.ReportUsersForEntReq;
import net.ihago.channel.srv.secretcall.ReportUsersForEntRes;
import net.ihago.channel.srv.secretcall.SecretCallNotify;
import net.ihago.channel.srv.secretcall.Uri;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class SecretCallService implements com.yy.hiyo.channel.secretcall.a, t {

    @NotNull
    public static final a f = null;

    @NotNull
    private final com.yy.framework.core.m a;

    @NotNull
    private final kotlin.j b;

    @Nullable
    private com.yy.hiyo.channel.secretcall.c c;

    @NotNull
    private final com.yy.hiyo.proto.callback.f<SecretCallNotify> d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[SecretCallStatus.values().length];
            r0[SecretCallStatus.NONE.ordinal()] = 1;     // Catch: NoSuchFieldError -> L10
        L15:
            r0[SecretCallStatus.MATCH.ordinal()] = 2;     // Catch: NoSuchFieldError -> L11
        L23:
            r0[SecretCallStatus.PUBLIC_ID.ordinal()] = 3;     // Catch: NoSuchFieldError -> L12
        L17:
            r0[SecretCallStatus.END.ordinal()] = 4;     // Catch: NoSuchFieldError -> L13
        L19:
            r0[SecretCallStatus.TIMEOUT.ordinal()] = 5;     // Catch: NoSuchFieldError -> L14
        L8:
            a = r0;
        }
    }

    public static final class c extends com.yy.hiyo.proto.callback.k<AcceptInviteRes> {
        final /* synthetic */ AcceptInviteReq g;
        final /* synthetic */ String h;
        final /* synthetic */ Integer i;
        final /* synthetic */ Long j;
        final /* synthetic */ SecretCallService k;

        c(AcceptInviteReq r1, String r2, Integer r3, Long r4, SecretCallService r5) {
            this.g = r1;
            this.h = r2;
            this.i = r3;
            this.j = r4;
            this.k = r5;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((AcceptInviteRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@NotNull String r3, int r4) {
            Intrinsics.checkNotNullParameter(r3, "reason");
            super.u(r3, r4);
            com.yy.base.logger.m.d("SecretCallService", "acceptInvite onError code: %d, reason: %s", new Object[]{Integer.valueOf(r4), r3});
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((AcceptInviteRes) r1, r2, r4);
        }

        public void x(@NotNull AcceptInviteRes r4, long r5, @NotNull String r7) {
            Intrinsics.checkNotNullParameter(r4, CrashHianalyticsData.MESSAGE);
            Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.MessageBody.MSG);
            super.w(r4, r5, r7);
            com.yy.base.logger.m.l("SecretCallService", "acceptInvite onResponse code:" + r5 + " msg:" + r7, new Object[0]);
            AcceptInfo r6 = new AcceptInfo();
            r6.setCode(r5);
            AcceptInviteReq r0 = this.g;
            if (r0 == null) goto L6;
            int r1 = r0.invite_type;
            if (r1 == null) goto L6;
        L7:
            r6.setInviteType(r1);
            if (q(r5) == false) goto L11;
            r6.setChannelId(this.h);
        L26:
            this.k.a().setAcceptInfo(r6);
            return;
        L11:
            if (r5 != 1002) goto L26;
            Message r8 = Message.obtain();
            r8.what = com.yy.appbase.a.p.b;
            Bundle r9 = new Bundle();
            r9.putInt("inviteType", InviteType.INVITE_PULLDOWN_POPUPS.getValue());
            r8.setData(r9);
            v.r().v(r8);
            Integer r10 = this.i;
            if (r10 != null) goto L16;
        L19:
            Integer r11 = this.i;
            if (r11 != null) goto L23;
        L25:
            com.yy.hiyo.channel.module.secretcall.d.a.h(this.j.longValue(), "1", "");
            goto L26
        L23:
            if (r11.intValue() != 0) goto L25;
            Context r12 = com.yy.base.g.b;
            int r13 = R.string.channel_secret_call_dialog_toast_female;
        L18:
            ToastUtils.m(r12, r13, 0);
            goto L25
        L16:
            if (r10.intValue() != 1) goto L19;
            r12 = com.yy.base.g.b;
            r13 = R.string.channel_secret_call_dialog_toast_male;
        L6:
            r1 = 0;
            goto L7
        }
    }

    public static final class d extends com.yy.hiyo.proto.callback.k<EndCallRes> {
        d() {
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((EndCallRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@NotNull String r3, int r4) {
            Intrinsics.checkNotNullParameter(r3, "reason");
            super.u(r3, r4);
            com.yy.base.logger.m.d("SecretCallService", "EndCallReq onError code: %d, reason: %s", new Object[]{Integer.valueOf(r4), r3});
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((EndCallRes) r1, r2, r4);
        }

        public void x(@NotNull EndCallRes r2, long r3, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r2, CrashHianalyticsData.MESSAGE);
            Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.MessageBody.MSG);
            super.w(r2, r3, r5);
            com.yy.base.logger.m.l("SecretCallService", "EndCallReq onResponse code:" + r3 + " msg:" + r5, new Object[0]);
        }
    }

    public static final class e implements com.yy.hiyo.proto.callback.f<SecretCallNotify> {
        final /* synthetic */ SecretCallService a;

        e(SecretCallService r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ long Yz() {
            return com.yy.hiyo.proto.notify.a.c(this);
        }

        public void a(@NotNull SecretCallNotify r2) {
            Intrinsics.checkNotNullParameter(r2, "notify");
            if (r2.uri == null) goto L6;
            SecretCallService.c(this.a, r2);
            return;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean g0() {
            return com.yy.hiyo.proto.callback.e.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        @NotNull
        public String h1() {
            return "net.ihago.channel.srv.secretcall";
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean od() {
            return com.yy.hiyo.proto.notify.a.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* bridge */ /* synthetic */ void u(Object r1) {
            a((SecretCallNotify) r1);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ Class zJ() {
            return com.yy.hiyo.proto.notify.a.b(this);
        }
    }

    public static final class f extends com.yy.hiyo.proto.callback.k<RefuseInviteRes> {
        f() {
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((RefuseInviteRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@NotNull String r3, int r4) {
            Intrinsics.checkNotNullParameter(r3, "reason");
            super.u(r3, r4);
            com.yy.base.logger.m.d("SecretCallService", "refuseInvite onError code: %d, reason: %s", new Object[]{Integer.valueOf(r4), r3});
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((RefuseInviteRes) r1, r2, r4);
        }

        public void x(@NotNull RefuseInviteRes r2, long r3, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r2, CrashHianalyticsData.MESSAGE);
            Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.MessageBody.MSG);
            super.w(r2, r3, r5);
            com.yy.base.logger.m.l("SecretCallService", "refuseInvite onResponse code:" + r3 + " msg:" + r5, new Object[0]);
        }
    }

    public static final class g extends com.yy.hiyo.proto.callback.k<CancelMatchRes> {
        g() {
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.b
        public boolean g(boolean r1) {
            return super.g(r1);
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((CancelMatchRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@NotNull String r2, int r3) {
            Intrinsics.checkNotNullParameter(r2, "reason");
            super.u(r2, r3);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((CancelMatchRes) r1, r2, r4);
        }

        public void x(@NotNull CancelMatchRes r2, long r3, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r2, CrashHianalyticsData.MESSAGE);
            Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.MessageBody.MSG);
            super.w(r2, r3, r5);
            com.yy.base.logger.m.l("SecretCallService", "stopMatch onResponse code:" + r3 + " msg:" + r5, new Object[0]);
        }
    }

    public static final class h extends com.yy.hiyo.proto.callback.k<ReportUsersForEntRes> {
        h() {
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((ReportUsersForEntRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@NotNull String r3, int r4) {
            Intrinsics.checkNotNullParameter(r3, "reason");
            super.u(r3, r4);
            com.yy.base.logger.m.d("SecretCallService", "uploadEntranceVisible onError code: %d, reason: %s", new Object[]{Integer.valueOf(r4), r3});
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((ReportUsersForEntRes) r1, r2, r4);
        }

        public void x(@NotNull ReportUsersForEntRes r3, long r4, @NotNull String r6) {
            Intrinsics.checkNotNullParameter(r3, CrashHianalyticsData.MESSAGE);
            Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.MessageBody.MSG);
            super.w(r3, r4, r6);
            if (q(r4) == false) goto L5;
            d1.u("key_bbs_secret_call_visible_UPLOAD" + com.yy.appbase.account.b.n(), true);
        L5:
            com.yy.base.logger.m.l("SecretCallService", "uploadEntranceVisible onResponse code:" + r4 + " msg:" + r6, new Object[0]);
        }
    }

    static {
        f = new a(null);
    }

    public SecretCallService(@NotNull com.yy.framework.core.m r3) {
        Intrinsics.checkNotNullParameter(r3, "env");
        this.a = r3;
        this.b = kotlin.k.b(SecretCallService$moduleData$2.INSTANCE);
        qN(5000);
        this.d = new e(this);
    }

    public static /* synthetic */ void b(SecretCallService r0) {
        f(r0);
    }

    public static final /* synthetic */ void c(SecretCallService r0, SecretCallNotify r1) {
        r0.e(r1);
    }

    private final SecretCallData d() {
        return (SecretCallData) this.b.getValue();
    }

    private final void e(SecretCallNotify r8) {
        SecretCallMatchInfo r0 = new SecretCallMatchInfo();
        com.yy.base.logger.m.l("SecretCallService", "handlerSecretCallNotify: uri:" + r8.uri, new Object[0]);
        Integer r1 = r8.uri;
        int r3 = Uri.URI_NONE.getValue();
        if (r1 != null) goto L6;
    L8:
        int r4 = Uri.URI_MATCH_NOTIFY.getValue();
        if (r1 != null) goto L12;
    L14:
        int r2 = Uri.URI_MAKE_PUBLIC_INFO_NOTIFY.getValue();
        if (r1 != null) goto L18;
    L21:
        int r5 = Uri.URI_OP_END_CALL_NOTIFY.getValue();
        if (r1 != null) goto L25;
    L27:
        int r6 = Uri.URI_OP_TALKING_TIMEOUT_NOTIFY.getValue();
        if (r1 != null) goto L31;
    L33:
        d().setMatchInfo(r0);
        Integer r7 = r8.uri;
        int r9 = Uri.URI_MATCH_NOTIFY.getValue();
        if (r7 != null) goto L37;
    L41:
        Integer r10 = r8.uri;
        Uri.URI_SECRET_TALKING_INVITE.getValue();
        if (r10 == null) goto L46;
        r10.intValue();
        return;
    L46:
        return;
    L37:
        if (r7.intValue() != r9) goto L41;
        com.yy.hiyo.channel.secretcall.c r11 = this.c;
        if (r11 == null) goto L41;
        r11.a();
        goto L41
    L31:
        if (r1.intValue() != r6) goto L33;
        r0.setStatus(SecretCallStatus.TIMEOUT);
        String r12 = r8.opTalkingTimeOutNotify.sid;
        String r13 = "notify.opTalkingTimeOutNotify.sid";
    L20:
        Intrinsics.checkNotNullExpressionValue(r12, r13);
        r0.setSid(r12);
        goto L33
    L25:
        if (r1.intValue() != r5) goto L27;
        r0.setStatus(SecretCallStatus.END);
        r12 = r8.end_call_notify.sid;
        r13 = "notify.end_call_notify.sid";
        goto L20
    L18:
        if (r1.intValue() != r2) goto L21;
        r0.setStatus(SecretCallStatus.PUBLIC_ID);
        r12 = r8.make_public_info_notify.sid;
        r13 = "notify.make_public_info_notify.sid";
        goto L20
    L12:
        if (r1.intValue() != r4) goto L14;
        r0.setStatus(SecretCallStatus.MATCH);
        String r14 = r8.match_notify.match_id;
        Intrinsics.checkNotNullExpressionValue(r14, "notify.match_notify.match_id");
        r0.setMatchId(r14);
        String r15 = r8.match_notify.sid;
        Intrinsics.checkNotNullExpressionValue(r15, "notify.match_notify.sid");
        r0.setSid(r15);
        Long r16 = r8.match_notify.user_info.uid;
        Intrinsics.checkNotNullExpressionValue(r16, "notify.match_notify.user_info.uid");
        r0.setOtherUid(r16.longValue());
        Long r17 = r8.match_notify.heart_beat_interval;
        Intrinsics.checkNotNullExpressionValue(r17, "notify.match_notify.heart_beat_interval");
        r0.setHeartBeat(r17.longValue());
        Integer r18 = r8.match_notify.match_channel;
        Intrinsics.checkNotNullExpressionValue(r18, "notify.match_notify.match_channel");
        r0.setMatchPath(r18.intValue());
        Integer r19 = r8.match_notify.invite_type;
        Intrinsics.checkNotNullExpressionValue(r19, "notify.match_notify.invite_type");
        r0.setInviteType(r19.intValue());
        com.yy.base.logger.m.l("SecretCallService", "match info:sid" + r0.getSid() + "  matchPath:" + r0.getMatchPath() + " inviteType:" + r0.getInviteType(), new Object[0]);
        goto L33
    L6:
        if (r1.intValue() != r3) goto L8;
        r0.setStatus(SecretCallStatus.NONE);
        goto L33
    }

    private static final void f(SecretCallService r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r.o().B(r2.d);
        z.i().p(com.yy.framework.core.e.s, r2);
    }

    @Override // com.yy.hiyo.channel.secretcall.a
    public boolean Jj() {
        return a().getShowMiniWebView();
    }

    @Override // com.yy.hiyo.channel.secretcall.a
    public void KA(boolean r2, long r3, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "sid");
        CallMatchInfo r0 = new CallMatchInfo();
        r0.setMatching(r2);
        r0.setMatchUid(r3);
        r0.setSid(r5);
        d().setCallMatchInfo(r0);
    }

    @Override // com.yy.hiyo.channel.secretcall.a
    public void KI(@NotNull String r3, @NotNull com.yy.hiyo.channel.secretcall.c r4) {
        Intrinsics.checkNotNullParameter(r3, "matchId");
        Intrinsics.checkNotNullParameter(r4, "callback");
        CancelMatchReq r5 = new CancelMatchReq.Builder().match_id(r3).build();
        r.o().H(r5, new g());
        if (Intrinsics.c(this.c, r4) == false) goto L6;
        this.c = null;
        return;
    }

    @Override // com.yy.hiyo.channel.secretcall.a
    public void ND() {
        if (d1.g("key_bbs_secret_call_visible_UPLOAD" + com.yy.appbase.account.b.n(), false) == false) goto L5;
        return;
    L5:
        r.o().H(new ReportUsersForEntReq.Builder().build(), new h());
    }

    @Override // com.yy.hiyo.channel.secretcall.a
    @NotNull
    public String Ub() {
        SecretCallMatchInfo r0 = d().getMatchInfo();
        int r1 = b.a[r0.getStatus().ordinal()];
        if (r1 != 1) goto L5;
        JSONObject r2 = new JSONObject(j0.e(kotlin.o.a("matchStatus", r0.getStatus().toString())));
    L14:
        String r3 = r2.toString();
        Intrinsics.checkNotNullExpressionValue(r3, "when (matchInfo.status) …)\n            }\n        }");
        com.yy.base.logger.m.l("SecretCallService", "notify secret call status: %s", new Object[]{r3});
        return r3;
    L5:
        if (r1 == 2) goto L12;
        if (r1 == 3) goto L11;
        if (r1 == 4) goto L11;
        if (r1 == 5) goto L11;
        r2 = new JSONObject(j0.e(kotlin.o.a("matchStatus", r0.getStatus().toString())));
    L11:
        r2 = new JSONObject(j0.k(new Pair[]{kotlin.o.a("matchStatus", r0.getStatus().toString()), kotlin.o.a("sid", r0.getSid())}));
        goto L14
    L12:
        r2 = new JSONObject(j0.k(new Pair[]{kotlin.o.a("matchStatus", r0.getStatus().toString()), kotlin.o.a("matchId", r0.getMatchId()), kotlin.o.a("sid", r0.getSid()), kotlin.o.a("otherUid", Long.valueOf(r0.getOtherUid()))}));
        goto L14
    }

    @Override // com.yy.hiyo.channel.secretcall.a
    public void Um(boolean r2) {
        d().setWebViewOpen(r2);
    }

    @Override // com.yy.hiyo.channel.secretcall.a
    public boolean XK() {
        return d().getCallMatchInfo().isMatching();
    }

    @Override // com.yy.hiyo.channel.secretcall.a
    public void Zu(boolean r2) {
        d().setShowMiniWebView(r2);
    }

    @Override // com.yy.hiyo.channel.secretcall.a
    @NotNull
    public SecretCallData a() {
        return d();
    }

    @Override // com.yy.hiyo.channel.secretcall.a
    public void bx(@Nullable String r7, @Nullable String r8, @Nullable Long r9, @Nullable String r10, @Nullable Integer r11, @Nullable Integer r12) {
        if (r7 == null) goto L9;
        if (r8 == null) goto L9;
        if (r9 == null) goto L9;
        if (r11 == null) goto L9;
        AcceptInfo r0 = new AcceptInfo();
        r0.setChannelId(r10);
        a().setAcceptInfo(r0);
        AcceptInviteReq r13 = new AcceptInviteReq.Builder().inviter_match_id(r7).match_id(r8).inviter(r9).invite_type(r11).build();
        r.o().H(r13, new c(r13, r10, r12, r9, this));
        return;
    L9:
        com.yy.base.logger.m.d("SecretCallService", "acceptInvite return params is null", new Object[0]);
    }

    @Override // com.yy.hiyo.channel.secretcall.a
    public long fj() {
        return d().getCallMatchInfo().getMatchUid();
    }

    @Override // com.yy.hiyo.channel.secretcall.a
    public void lh(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "inviteMatchId");
        RefuseInviteReq r4 = new RefuseInviteReq.Builder().inviter_match_id(r3).build();
        r.o().H(r4, new f());
    }

    @Override // com.yy.framework.core.t
    public void notify(@Nullable y r3) {
        boolean r0 = false;
        if (r3 != null) goto L5;
    L7:
        if (r0 == false) goto L10;
        resetData();
        return;
    L10:
        return;
    L5:
        if (r3.a != com.yy.framework.core.e.s) goto L7;
        r0 = true;
        goto L7
    }

    @Override // com.yy.hiyo.channel.secretcall.a
    public void qN(long r2) {
        u.X(new com.yy.hiyo.channel.module.secretcall.e(this), r2);
    }

    @Override // com.yy.hiyo.channel.secretcall.a
    public void resetData() {
        d().setMatchInfo(new SecretCallMatchInfo());
        d().setWebViewOpen(false);
        d().setShowMiniWebView(false);
        d().setBackChannelId("");
        KA(false, 0, "");
    }

    @Override // com.yy.hiyo.channel.secretcall.a
    public void xr() {
        EndCallReq r0 = new EndCallReq.Builder().sid(a().getCallMatchInfo().getSid()).build();
        r.o().H(r0, new d());
    }
}
