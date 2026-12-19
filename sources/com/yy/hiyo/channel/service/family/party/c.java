package com.yy.hiyo.channel.service.family.party;

import android.text.TextUtils;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.network.g;
import com.yy.hiyo.channel.base.bean.MyJoinChannelItem;
import com.yy.hiyo.channel.base.bean.ReportParamBean;
import com.yy.hiyo.channel.base.bean.z;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.base.service.familypartyactivity.FamilyPartyModuleData;
import com.yy.hiyo.channel.base.service.g0;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.proto.callback.f;
import com.yy.hiyo.proto.callback.k;
import com.yy.hiyo.proto.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.familyparty.Act;
import net.ihago.money.api.familyparty.ActStatus;
import net.ihago.money.api.familyparty.BookingPartyReq;
import net.ihago.money.api.familyparty.BookingPartyRes;
import net.ihago.money.api.familyparty.CurrentPartyReq;
import net.ihago.money.api.familyparty.CurrentPartyRes;
import net.ihago.money.api.familyparty.FamilyPartyMsg;
import net.ihago.money.api.familyparty.Uri;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements com.yy.hiyo.channel.base.service.familypartyactivity.d {

    @NotNull
    private static final a d = null;
    private final int a;

    @NotNull
    private final FamilyPartyModuleData b;

    @NotNull
    private final d c;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends k<BookingPartyRes> {
        final /* synthetic */ com.yy.hiyo.channel.base.service.familypartyactivity.c g;

        b(com.yy.hiyo.channel.base.service.familypartyactivity.c r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((BookingPartyRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r2, int r3) {
            super.u(r2, r3);
            com.yy.hiyo.channel.base.service.familypartyactivity.c r0 = this.g;
            if (r0 == null) goto L6;
            r0.onError(r3, r2);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((BookingPartyRes) r1, r2, r4);
        }

        public void x(@NotNull BookingPartyRes r3, long r4, @Nullable String r6) {
            Intrinsics.checkNotNullParameter(r3, "res");
            super.w(r3, r4, r6);
            m.l("FamilyPartyActivityService", "bookFamilyPartyActivity, code=" + r4 + ", msgTip=" + r6, new Object[0]);
            if (r.u(r4) == false) goto L7;
            com.yy.hiyo.channel.base.service.familypartyactivity.c r5 = this.g;
            if (r5 == null) goto L11;
            r5.onSuccess();
            return;
        L11:
            return;
        L7:
            com.yy.hiyo.channel.base.service.familypartyactivity.c r7 = this.g;
            if (r7 == null) goto L13;
            r7.onError((int) r4, r6);
            return;
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.channel.service.family.party.c$c, reason: collision with other inner class name */
    public static final class C1702c extends k<CurrentPartyRes> {
        final /* synthetic */ c g;

        C1702c(c r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((CurrentPartyRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            super.u(r3, r4);
            m.d("FamilyPartyActivityService", "getPartyActivityInfo error reason:" + r3 + ", code:" + r4, new Object[0]);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((CurrentPartyRes) r1, r2, r4);
        }

        public void x(@NotNull CurrentPartyRes r5, long r6, @Nullable String r8) {
            Intrinsics.checkNotNullParameter(r5, CrashHianalyticsData.MESSAGE);
            super.w(r5, r6, r8);
            m.l("FamilyPartyActivityService", "getPartyActivityInfo rsp actId=" + r5.act.act_id + "， fid: " + r5.act.family.fid, new Object[0]);
            Long r9 = r5.result.errcode;
            if (r9 != null) goto L6;
        L10:
            c.d(this.g).setActivity(null);
            c.i(this.g, ActStatus.UNRECOGNIZED.getValue());
        L12:
            if (r.u(r6) == false) goto L15;
            c r7 = this.g;
            Act r10 = r5.act;
            Intrinsics.checkNotNullExpressionValue(r10, "message.act");
            c.h(r7, r10);
            return;
        L15:
            return;
        L6:
            if (r9.longValue() != 0) goto L10;
            if (CommonExtensionsKt.k(r5.act.act_id) == false) goto L10;
            c.d(this.g).setActivity(r5.act);
            c.i(this.g, (int) r5.act.status.longValue());
            goto L12
        }
    }

    public static final class d implements f<FamilyPartyMsg> {
        final /* synthetic */ c a;

        d(c r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ long Yz() {
            return com.yy.hiyo.proto.notify.a.c(this);
        }

        public void a(@NotNull FamilyPartyMsg r4) {
            Intrinsics.checkNotNullParameter(r4, "notify");
            m.l("FamilyPartyActivityService", "onNotify " + r4.uri, new Object[0]);
            int r1 = (int) r4.uri.longValue();
            if (r1 != Uri.UriPartyCreate.getValue()) goto L7;
            c.d(this.a).setActivity(r4.party_create.act);
            c.i(this.a, ActStatus.Planning.getValue());
            c r0 = this.a;
            Act r5 = r4.party_create.act;
            String r2 = "notify.party_create.act";
        L5:
            Intrinsics.checkNotNullExpressionValue(r5, r2);
            c.h(r0, r5);
            return;
        L7:
            if (r1 != Uri.UriPartyCancel.getValue()) goto L11;
            c.d(this.a).setActivity(null);
            c.i(this.a, ActStatus.Cancel.getValue());
            c r3 = this.a;
            String r6 = r4.party_cancel.act_id;
            String r7 = "notify.party_cancel.act_id";
        L9:
            Intrinsics.checkNotNullExpressionValue(r6, r7);
            c.f(r3, r6);
            return;
        L11:
            if (r1 != Uri.UriPartyBegin.getValue()) goto L14;
            c.d(this.a).setActivity(r4.party_begin.act);
            c.i(this.a, ActStatus.Beginning.getValue());
            r0 = this.a;
            r5 = r4.party_begin.act;
            r2 = "notify.party_begin.act";
            goto L5
        L14:
            if (r1 != Uri.UriPartyEnd.getValue()) goto L18;
            c.d(this.a).setActivity(null);
            c.i(this.a, ActStatus.End.getValue());
            r3 = this.a;
            r6 = r4.party_end.act_id;
            r7 = "notify.party_end.act_id";
            goto L9
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean g0() {
            return com.yy.hiyo.proto.callback.e.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        @NotNull
        public String h1() {
            return "net.ihago.money.api.familyparty";
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean od() {
            return com.yy.hiyo.proto.notify.a.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* bridge */ /* synthetic */ void u(Object r1) {
            a((FamilyPartyMsg) r1);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ Class zJ() {
            return com.yy.hiyo.proto.notify.a.b(this);
        }
    }

    public static final class e implements com.yy.appbase.callback.b<MyJoinChannelItem> {
        final /* synthetic */ c a;

        e(c r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(MyJoinChannelItem r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r2, @Nullable String r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r4, "ext");
            m.d("FamilyPartyActivityService", "getMyJoinedFamilyChannel errCode:" + r2 + ", msg:" + r3, new Object[0]);
        }

        public void a(@Nullable MyJoinChannelItem r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r4, "ext");
            StringBuilder r5 = new StringBuilder();
            r5.append("get joined family channel ");
            if (r3 == null) goto L5;
            String r0 = r3.cid;
        L6:
            r5.append(r0);
            m.l("FamilyPartyActivityService", r5.toString(), new Object[0]);
            if (r3 != null) goto L9;
            return;
        L9:
            c r6 = this.a;
            String r7 = r3.cid;
            Intrinsics.checkNotNullExpressionValue(r7, "data.cid");
            c.e(r6, r7);
            return;
        L5:
            r0 = null;
            goto L6
        }
    }

    static {
        d = new a(null);
    }

    public c() {
        this.a = 51;
        this.b = new FamilyPartyModuleData();
        d r0 = new d(this);
        this.c = r0;
        r.o().B(r0);
    }

    public static /* synthetic */ void b(ReportParamBean r0, com.yy.hiyo.report.base.c r1) {
        s(r0, r1);
    }

    public static /* synthetic */ void c(String r0, c r1) {
        x(r0, r1);
    }

    public static final /* synthetic */ FamilyPartyModuleData d(c r0) {
        return r0.b;
    }

    public static final /* synthetic */ void e(c r0, String r1) {
        r0.l(r1);
    }

    public static final /* synthetic */ void f(c r0, String r1) {
        r0.u(r1);
    }

    public static final /* synthetic */ void h(c r0, Act r1) {
        r0.v(r1);
    }

    public static final /* synthetic */ void i(c r0, int r1) {
        r0.y(r1);
    }

    private final void l(String r3) {
        CurrentPartyReq r4 = new CurrentPartyReq.Builder().fid(r3).build();
        r.o().H(r4, new C1702c(this));
    }

    private final boolean n(com.yy.hiyo.channel.base.service.familypartyactivity.a r3) {
        j r0 = ((l) ServiceManagerProxy.getService(l.class)).T0();
        if (r0 == null) goto L9;
        g0 r1 = r0.E3();
        if (r1 == null) goto L9;
        z r2 = r1.y6();
        if (r2 == null) goto L9;
        String r4 = r2.d();
    L11:
        if (TextUtils.isEmpty(r4) == false) goto L13;
    L15:
        return false;
    L13:
        if (Intrinsics.c(r4, r3.e().b()) == false) goto L15;
        return true;
    L9:
        r4 = null;
        goto L11
    }

    private final boolean p(com.yy.hiyo.channel.base.service.familypartyactivity.a r3) {
        j r0 = ((l) ServiceManagerProxy.getService(l.class)).T0();
        if (r0 == null) goto L5;
        String r1 = r0.e();
    L7:
        if (TextUtils.isEmpty(r1) == false) goto L9;
    L11:
        return false;
    L9:
        if (Intrinsics.c(r1, r3.b()) == false) goto L11;
        return true;
    L5:
        r1 = null;
        goto L7
    }

    private final com.yy.hiyo.channel.base.service.familypartyactivity.a q(Act r5) {
        com.yy.hiyo.channel.base.service.familypartyactivity.a r0 = new com.yy.hiyo.channel.base.service.familypartyactivity.a();
        String r1 = r5.act_id;
        Intrinsics.checkNotNullExpressionValue(r1, "act.act_id");
        r0.i(r1);
        Long r2 = r5.uid;
        Intrinsics.checkNotNullExpressionValue(r2, "act.uid");
        r0.q(r2.longValue());
        String r3 = r5.name;
        Intrinsics.checkNotNullExpressionValue(r3, "act.name");
        r0.n(r3);
        String r4 = r5.desc;
        Intrinsics.checkNotNullExpressionValue(r4, "act.desc");
        r0.k(r4);
        String r6 = r5.cid;
        Intrinsics.checkNotNullExpressionValue(r6, "act.cid");
        r0.j(r6);
        String r7 = r5.jump_url;
        Intrinsics.checkNotNullExpressionValue(r7, "act.jump_url");
        r0.m(r7);
        Long r8 = r5.start_at;
        Intrinsics.checkNotNullExpressionValue(r8, "act.start_at");
        r0.o(r8.longValue());
        Long r9 = r5.end_at;
        Intrinsics.checkNotNullExpressionValue(r9, "act.end_at");
        r0.l(r9.longValue());
        r0.p((int) r5.status.longValue());
        com.yy.hiyo.channel.base.service.familypartyactivity.a.C1214a r10 = r0.e();
        String r11 = r5.family.fid;
        Intrinsics.checkNotNullExpressionValue(r11, "act.family.fid");
        r10.d(r11);
        String r12 = r5.family.avatar;
        Intrinsics.checkNotNullExpressionValue(r12, "act.family.avatar");
        r10.c(r12);
        String r13 = r5.family.name;
        Intrinsics.checkNotNullExpressionValue(r13, "act.family.name");
        r10.e(r13);
        return r0;
    }

    private static final void s(ReportParamBean r2, com.yy.hiyo.report.base.c r3) {
        Intrinsics.checkNotNullParameter(r2, "$bean");
        String r4 = com.yy.base.utils.json.a.o(r2);
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L8;
        com.yy.hiyo.report.base.d r1 = (com.yy.hiyo.report.base.d) r0.U(com.yy.hiyo.report.base.d.class);
        if (r1 == null) goto L9;
        r1.hO(r4, r3);
        return;
    L9:
        return;
    }

    private final void t(com.yy.hiyo.channel.base.service.familypartyactivity.a r2) {
        if (p(r2) == false) goto L6;
        this.b.setRoomActivityInfo(r2);
    L6:
        if (n(r2) == false) goto L9;
        this.b.setMyActivityInfo(r2);
        return;
    }

    private final void u(String r3) {
        com.yy.hiyo.channel.base.service.familypartyactivity.a r0 = this.b.getRoomActivityInfo();
        if (r0 == null) goto L5;
        String r1 = r0.a();
    L7:
        if (Intrinsics.c(r3, r1) == false) goto L9;
        this.b.setRoomActivityInfo(null);
    L9:
        com.yy.hiyo.channel.base.service.familypartyactivity.a r2 = this.b.getMyActivityInfo();
        if (r2 == null) goto L12;
        String r4 = r2.a();
    L14:
        if (Intrinsics.c(r3, r4) == false) goto L17;
        this.b.setMyActivityInfo(null);
        return;
    L17:
        return;
    L12:
        r4 = null;
        goto L14
    L5:
        r1 = null;
        goto L7
    }

    private final void v(Act r2) {
        if (CommonExtensionsKt.k(r2.act_id) == true) goto L5;
        return;
    L5:
        if (CommonExtensionsKt.k(r2.family.fid) == false) goto L9;
        t(q(r2));
        return;
    }

    private static final void x(String r1, c r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.hiyo.channel.base.service.familypartyactivity.a r3 = (com.yy.hiyo.channel.base.service.familypartyactivity.a) com.yy.base.utils.json.a.j(r1, com.yy.hiyo.channel.base.service.familypartyactivity.a.class);
        Intrinsics.checkNotNullExpressionValue(r3, "info");
        r2.t(r3);
    }

    private final void y(int r3) {
        this.b.setValue("state", Integer.valueOf(r3));
    }

    @Override // com.yy.hiyo.channel.base.service.familypartyactivity.d
    public void IA(@NotNull String r4, @Nullable com.yy.hiyo.channel.base.service.familypartyactivity.c r5) {
        Intrinsics.checkNotNullParameter(r4, "actId");
        m.l("FamilyPartyActivityService", "bookFamilyPartyActivity, actId=" + r4, new Object[0]);
        r.o().M(new BookingPartyReq.Builder().act_id(r4).build(), new b(r5));
    }

    @Override // com.yy.hiyo.channel.base.service.familypartyactivity.d
    public void Km(@Nullable final String r2) {
        if (TextUtils.isEmpty(r2) == false) goto L5;
        return;
    L5:
        u.q(new com.yy.hiyo.channel.service.family.party.a(r2, this));
    }

    @Override // com.yy.hiyo.channel.base.service.familypartyactivity.d
    @NotNull
    public FamilyPartyModuleData N6() {
        return this.b;
    }

    @Override // com.yy.hiyo.channel.base.service.familypartyactivity.d
    public void Q7(boolean r2) {
        if (r2 == true) goto L5;
        this.b.setMyActivityInfo(null);
        return;
    L5:
        this.b.setRoomActivityInfo(null);
    }

    @Override // com.yy.hiyo.channel.base.service.familypartyactivity.d
    public void eh(long r6, @Nullable final com.yy.hiyo.report.base.c r8) {
        Act r0 = this.b.getActivity();
        if (r0 == null) goto L5;
        String r1 = r0.act_id;
    L6:
        if (r1 != null) goto L10;
        if (r8 == null) goto L12;
        r8.a(1, null);
        return;
    L12:
        return;
    L10:
        UserInfoKS r2 = ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).u3(com.yy.appbase.account.b.n());
        Intrinsics.checkNotNullExpressionValue(r2, "getService(\n            …nfo(AccountUtil.getUid())");
        com.yy.appbase.kvomodule.d r3 = com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class);
        Intrinsics.e(r3);
        UserInfoKS r4 = ((com.yy.appbase.kvomodule.module.c) r3).p(r6, null);
        final ReportParamBean r5 = new ReportParamBean();
        r5.mac = g.w(com.yy.base.g.b);
        r5.ip = g.u();
        r5.type = this.a;
        r5.familyPartyActId = r1;
        r5.reportedUid = r6;
        r5.reportUserName = r2.nick;
        r5.reportedUserName = r4.nick;
        r5.reportedAvatarUrl = r4.avatar;
        r5.makeSign();
        u.q(new com.yy.hiyo.channel.service.family.party.b(r5, r8));
        return;
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.yy.hiyo.channel.base.service.familypartyactivity.d
    public void rh() {
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L8;
        l r1 = (l) r0.U(l.class);
        if (r1 == null) goto L9;
        r1.DJ(new e(this));
        return;
    L9:
        return;
    }
}
