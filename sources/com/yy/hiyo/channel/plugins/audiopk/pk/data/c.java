package com.yy.hiyo.channel.plugins.audiopk.pk.data;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.squareup.wire.AndroidMessage;
import com.yy.base.logger.m;
import com.yy.hiyo.pk.base.audio.f;
import com.yy.hiyo.proto.callback.k;
import com.yy.hiyo.proto.r;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.n;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.channel.srv.roompk.AcceptSurrenderReq;
import net.ihago.channel.srv.roompk.AcceptSurrenderRes;
import net.ihago.channel.srv.roompk.GetStatusReq;
import net.ihago.channel.srv.roompk.GetStatusRes;
import net.ihago.channel.srv.roompk.JoinReq;
import net.ihago.channel.srv.roompk.JoinRes;
import net.ihago.channel.srv.roompk.RejectSurrenderReq;
import net.ihago.channel.srv.roompk.RejectSurrenderRes;
import net.ihago.channel.srv.roompk.Status;
import net.ihago.channel.srv.roompk.SurrenderReq;
import net.ihago.channel.srv.roompk.SurrenderRes;
import net.ihago.channel.srv.roompk.Team;
import net.ihago.channel.srv.roompk.Teams;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public class c implements com.yy.hiyo.pk.base.audio.d, com.yy.hiyo.pk.base.audio.c {

    @NotNull
    private final com.yy.hiyo.pk.base.audio.a a;

    @NotNull
    private final com.yy.hiyo.channel.plugins.audiopk.pk.data.d b;

    @Nullable
    private com.yy.hiyo.pk.base.audio.e c;
    private volatile boolean d;

    public static final class a extends k<AcceptSurrenderRes> {
        final /* synthetic */ Function2<Integer, String, Unit> g;
        final /* synthetic */ long h;

        /* JADX WARN: Multi-variable type inference failed */
        a(Function2<? super Integer, ? super String, Unit> r1, long r2) {
            this.g = r1;
            this.h = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((AcceptSurrenderRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r10, int r11) {
            super.u(r10, r11);
            Function2<Integer, String, Unit> r0 = this.g;
            if (r0 == null) goto L5;
            r0.invoke(Integer.valueOf(r11), r10);
        L5:
            m.d("FTAPk_Data", "AcceptSurrenderReq error code=" + r11 + ", reason=" + r10, new Object[0]);
            com.yy.hiyo.channel.plugins.audiopk.a.a.a("audiopk/acceptSurrender", System.currentTimeMillis() - this.h, false, (long) r11);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((AcceptSurrenderRes) r1, r2, r4);
        }

        public void x(@NotNull AcceptSurrenderRes r9, long r10, @Nullable String r12) {
            Intrinsics.checkNotNullParameter(r9, "res");
            super.w(r9, r10, r12);
            if (r.u(r10) == false) goto L7;
            Function2<Integer, String, Unit> r11 = this.g;
            if (r11 == null) goto L10;
            r11.invoke(Integer.valueOf((int) r10), r12);
        L10:
            com.yy.hiyo.channel.plugins.audiopk.a.a.a("audiopk/acceptSurrender", System.currentTimeMillis() - this.h, q(r10), r10);
            return;
        L7:
            Function2<Integer, String, Unit> r13 = this.g;
            if (r13 == null) goto L10;
            r13.invoke(Integer.valueOf((int) r9.result.errcode.longValue()), r9.result.errmsg);
            goto L10
        }
    }

    public static final class b extends k<JoinRes> {
        final /* synthetic */ c g;
        final /* synthetic */ n<Integer, String, Long, Unit> h;
        final /* synthetic */ long i;

        /* JADX WARN: Multi-variable type inference failed */
        b(c r1, n<? super Integer, ? super String, ? super Long, Unit> r2, long r3) {
            this.g = r1;
            this.h = r2;
            this.i = r3;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((JoinRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r10, int r11) {
            super.u(r10, r11);
            n<Integer, String, Long, Unit> r0 = this.h;
            if (r0 == null) goto L5;
            r0.invoke(Integer.valueOf(r11), r10, 0L);
        L5:
            m.d("FTAPk_Data", "reqJoin error code=" + r11 + ", reason=" + r10, new Object[0]);
            com.yy.hiyo.channel.plugins.audiopk.a.a.a("audiopk/join", System.currentTimeMillis() - this.i, false, (long) r11);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((JoinRes) r1, r2, r4);
        }

        public void x(@NotNull JoinRes r10, long r11, @Nullable String r13) {
            Intrinsics.checkNotNullParameter(r10, "res");
            super.w(r10, r11, r13);
            if (r.u(r11) == false) goto L7;
            c.e(this.g).y(true);
            n<Integer, String, Long, Unit> r0 = this.h;
            if (r0 == null) goto L10;
            Integer r1 = Integer.valueOf((int) r11);
            Long r12 = r10.score;
            Intrinsics.checkNotNullExpressionValue(r12, "res.score");
            r0.invoke(r1, r13, r12);
        L10:
            com.yy.hiyo.channel.plugins.audiopk.a.a.a("audiopk/join", System.currentTimeMillis() - this.i, q(r11), r11);
            return;
        L7:
            n<Integer, String, Long, Unit> r14 = this.h;
            if (r14 == null) goto L10;
            r14.invoke(Integer.valueOf((int) r10.result.errcode.longValue()), r10.result.errmsg, 0L);
            goto L10
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.audiopk.pk.data.c$c, reason: collision with other inner class name */
    public static final class C1547c extends k<GetStatusRes> {
        final /* synthetic */ c g;
        final /* synthetic */ n<Integer, String, com.yy.hiyo.pk.base.audio.bean.n, Unit> h;
        final /* synthetic */ long i;

        /* JADX WARN: Multi-variable type inference failed */
        C1547c(c r1, n<? super Integer, ? super String, ? super com.yy.hiyo.pk.base.audio.bean.n, Unit> r2, long r3) {
            this.g = r1;
            this.h = r2;
            this.i = r3;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetStatusRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r10, int r11) {
            super.u(r10, r11);
            c.h(this.g, false);
            n<Integer, String, com.yy.hiyo.pk.base.audio.bean.n, Unit> r0 = this.h;
            if (r0 == null) goto L5;
            r0.invoke(Integer.valueOf(r11), r10, null);
        L5:
            m.d("FTAPk_Data", "getPkStatus status error code=" + r11 + ", reason=" + r10, new Object[0]);
            com.yy.hiyo.channel.plugins.audiopk.a.a.a("audiopk/getStatus", System.currentTimeMillis() - this.i, false, (long) r11);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetStatusRes) r1, r2, r4);
        }

        public void x(@NotNull GetStatusRes r17, long r18, @Nullable String r20) {
            Intrinsics.checkNotNullParameter(r17, CrashHianalyticsData.MESSAGE);
            super.w(r17, r18, r20);
            int r3 = 0;
            c.h(this.g, false);
            Integer r5 = null;
            if (r.u(r18) == false) goto L26;
            Status r2 = r17.status;
            c r8 = this.g;
            n<Integer, String, com.yy.hiyo.pk.base.audio.bean.n, Unit> r9 = this.h;
            int r10 = c.f(r8).getPkState();
            String r11 = c.f(r8).getPkId();
            m.l("FTAPk_Data", "getPkStatus: lastState>" + r10 + ", state>" + r2.state + ", ownTeam: theme>" + r2.teams.own_side.theme + ", cid>" + r2.teams.own_side.cid + ", owner>" + r2.teams.own_side.owner.uid + "otherTeam: theme>" + r2.teams.other_side.theme + ", cid>" + r2.teams.other_side.cid + ", owner>" + r2.teams.other_side.owner.uid + ", pkfinishTime " + r2.state_pk_finish_timestamp, new Object[0]);
            com.yy.hiyo.channel.plugins.audiopk.pk.data.b r4 = c.e(r8);
            Intrinsics.checkNotNullExpressionValue(r2, "status");
            r4.O(r2, r17.play_again_status);
            com.yy.hiyo.pk.base.audio.e r1 = c.g(r8);
            if (r1 == null) goto L7;
            String r6 = r2.pk_id;
            Intrinsics.checkNotNullExpressionValue(r6, "status.pk_id");
            Integer r12 = r2.state;
            Intrinsics.checkNotNullExpressionValue(r12, "status.state");
            r1.a(r11, r6, r10, r12.intValue());
        L7:
            if (r9 == null) goto L30;
            Teams r7 = r2.teams;
            if (r7 == null) goto L13;
            Team r13 = r7.own_side;
            if (r13 == null) goto L13;
            Integer r14 = r13.theme;
        L14:
            if (r14 != null) goto L16;
            int r15 = 0;
        L17:
            Teams r16 = r2.teams;
            if (r16 == null) goto L22;
            Team r19 = r16.other_side;
            if (r19 == null) goto L22;
            r5 = r19.theme;
        L22:
            if (r5 == null) goto L25;
            Intrinsics.checkNotNullExpressionValue(r5, "status?.teams?.other_side?.theme ?: 0");
            r3 = r5.intValue();
        L25:
            r9.invoke(Integer.valueOf((int) r18), r20, new com.yy.hiyo.pk.base.audio.bean.n(r15, r3));
            goto L30
        L16:
            Intrinsics.checkNotNullExpressionValue(r14, "status?.teams?.own_side?.theme ?: 0");
            r15 = r14.intValue();
        L13:
            r14 = null;
        L30:
            com.yy.hiyo.channel.plugins.audiopk.a.a.a("audiopk/getStatus", System.currentTimeMillis() - this.i, q(r18), r18);
            return;
        L26:
            n<Integer, String, com.yy.hiyo.pk.base.audio.bean.n, Unit> r21 = this.h;
            if (r21 == null) goto L29;
            r21.invoke(Integer.valueOf((int) r17.result.errcode.longValue()), r17.result.errmsg, null);
        L29:
            m.d("FTAPk_Data", "getPkStatus status error code=" + ((int) r17.result.errcode.longValue()) + ", reason=" + r17.result.errmsg, new Object[0]);
            goto L30
        }
    }

    public static final class d extends k<RejectSurrenderRes> {
        final /* synthetic */ Function2<Integer, String, Unit> g;
        final /* synthetic */ long h;

        /* JADX WARN: Multi-variable type inference failed */
        d(Function2<? super Integer, ? super String, Unit> r1, long r2) {
            this.g = r1;
            this.h = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((RejectSurrenderRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r10, int r11) {
            super.u(r10, r11);
            Function2<Integer, String, Unit> r0 = this.g;
            if (r0 == null) goto L5;
            r0.invoke(Integer.valueOf(r11), r10);
        L5:
            m.d("FTAPk_Data", "RejectSurrenderReq error code=" + r11 + ", reason=" + r10, new Object[0]);
            com.yy.hiyo.channel.plugins.audiopk.a.a.a("audiopk/rejectSurrender", System.currentTimeMillis() - this.h, false, (long) r11);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((RejectSurrenderRes) r1, r2, r4);
        }

        public void x(@NotNull RejectSurrenderRes r9, long r10, @Nullable String r12) {
            Intrinsics.checkNotNullParameter(r9, "res");
            super.w(r9, r10, r12);
            if (r.u(r10) == false) goto L7;
            Function2<Integer, String, Unit> r11 = this.g;
            if (r11 == null) goto L10;
            r11.invoke(Integer.valueOf((int) r10), r12);
        L10:
            com.yy.hiyo.channel.plugins.audiopk.a.a.a("audiopk/rejectSurrender", System.currentTimeMillis() - this.h, q(r10), r10);
            return;
        L7:
            Function2<Integer, String, Unit> r13 = this.g;
            if (r13 == null) goto L10;
            r13.invoke(Integer.valueOf((int) r9.result.errcode.longValue()), r9.result.errmsg);
            goto L10
        }
    }

    public static final class e extends k<SurrenderRes> {
        final /* synthetic */ Function2<Integer, String, Unit> g;
        final /* synthetic */ long h;

        /* JADX WARN: Multi-variable type inference failed */
        e(Function2<? super Integer, ? super String, Unit> r1, long r2) {
            this.g = r1;
            this.h = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((SurrenderRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r10, int r11) {
            super.u(r10, r11);
            Function2<Integer, String, Unit> r0 = this.g;
            if (r0 == null) goto L5;
            r0.invoke(Integer.valueOf(r11), r10);
        L5:
            m.d("FTAPk_Data", "reqSurrender error code=" + r11 + ", reason=" + r10, new Object[0]);
            com.yy.hiyo.channel.plugins.audiopk.a.a.a("audiopk/surrender", System.currentTimeMillis() - this.h, false, (long) r11);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((SurrenderRes) r1, r2, r4);
        }

        public void x(@NotNull SurrenderRes r9, long r10, @Nullable String r12) {
            Intrinsics.checkNotNullParameter(r9, "res");
            super.w(r9, r10, r12);
            if (r.u(r10) == false) goto L7;
            Function2<Integer, String, Unit> r11 = this.g;
            if (r11 == null) goto L10;
            r11.invoke(Integer.valueOf((int) r10), r12);
        L10:
            com.yy.hiyo.channel.plugins.audiopk.a.a.a("audiopk/surrender", System.currentTimeMillis() - this.h, q(r10), r10);
            return;
        L7:
            Function2<Integer, String, Unit> r13 = this.g;
            if (r13 == null) goto L10;
            r13.invoke(Integer.valueOf((int) r9.result.errcode.longValue()), r9.result.errmsg);
            goto L10
        }
    }

    public c(@NotNull com.yy.hiyo.pk.base.audio.a r2) {
        Intrinsics.checkNotNullParameter(r2, "audioPkData");
        this.a = r2;
        this.b = new com.yy.hiyo.channel.plugins.audiopk.pk.data.d(r2);
        j();
    }

    public static final /* synthetic */ com.yy.hiyo.channel.plugins.audiopk.pk.data.b e(c r0) {
        return r0.i();
    }

    public static final /* synthetic */ com.yy.hiyo.pk.base.audio.a f(c r0) {
        return r0.a;
    }

    public static final /* synthetic */ com.yy.hiyo.pk.base.audio.e g(c r0) {
        return r0.c;
    }

    public static final /* synthetic */ void h(c r0, boolean r1) {
        r0.d = r1;
    }

    private final com.yy.hiyo.channel.plugins.audiopk.pk.data.b i() {
        com.yy.hiyo.pk.base.audio.a r0 = this.a;
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.hiyo.channel.plugins.audiopk.pk.data.AudioPkDataImpl");
        return (com.yy.hiyo.channel.plugins.audiopk.pk.data.b) r0;
    }

    private final void j() {
        r.o().B(this.b);
    }

    private final void k() {
        r.o().S(this.b);
        this.b.a();
    }

    @Override // com.yy.hiyo.pk.base.audio.d
    public void K1(@NotNull String r5, @Nullable n<? super Integer, ? super String, ? super Long, Unit> r6, int r7) {
        Intrinsics.checkNotNullParameter(r5, "cid");
        JoinReq r8 = new JoinReq.Builder().build();
        long r0 = System.currentTimeMillis();
        r.o().N(r5, r8, new b(this, r6, r0));
    }

    @Override // com.yy.hiyo.pk.base.audio.c
    public void a(@Nullable f r2) {
        this.b.f(r2);
    }

    @Override // com.yy.hiyo.pk.base.audio.c
    public void b(@NotNull String r5, @NotNull String r6, @Nullable Function2<? super Integer, ? super String, Unit> r7) {
        Intrinsics.checkNotNullParameter(r5, "cid");
        Intrinsics.checkNotNullParameter(r6, "surrenderId");
        AcceptSurrenderReq r8 = new AcceptSurrenderReq.Builder().cid(r5).surrender_id(r6).build();
        long r0 = System.currentTimeMillis();
        r.o().N(r5, r8, new a(r7, r0));
    }

    @Override // com.yy.hiyo.pk.base.audio.c
    public void c(@NotNull String r5, @NotNull String r6, @Nullable Function2<? super Integer, ? super String, Unit> r7) {
        Intrinsics.checkNotNullParameter(r5, "cid");
        Intrinsics.checkNotNullParameter(r6, "pkId");
        SurrenderReq r8 = new SurrenderReq.Builder().cid(r5).pk_id(r6).build();
        long r0 = System.currentTimeMillis();
        r.o().N(r5, r8, new e(r7, r0));
    }

    @Override // com.yy.hiyo.pk.base.audio.c
    public void d(@NotNull String r5, @NotNull String r6, @Nullable Function2<? super Integer, ? super String, Unit> r7) {
        Intrinsics.checkNotNullParameter(r5, "cid");
        Intrinsics.checkNotNullParameter(r6, "surrenderId");
        RejectSurrenderReq r8 = new RejectSurrenderReq.Builder().cid(r5).surrender_id(r6).build();
        long r0 = System.currentTimeMillis();
        r.o().N(r5, r8, new d(r7, r0));
    }

    @Override // com.yy.hiyo.pk.base.audio.d
    public void g1(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "cid");
        k();
        this.c = null;
        this.d = false;
    }

    @Override // com.yy.hiyo.pk.base.audio.d
    public void he(@NotNull com.yy.hiyo.pk.base.audio.e r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        this.c = r2;
        this.b.e(r2);
    }

    @Override // com.yy.hiyo.pk.base.audio.d
    public void n7(@NotNull String r6, @Nullable n<? super Integer, ? super String, ? super com.yy.hiyo.pk.base.audio.bean.n, Unit> r7) {
        Intrinsics.checkNotNullParameter(r6, "cid");
        if (this.d == false) goto L6;
        m.l("FTAPk_Data", "getPkStatus isReqingAudioPkData:" + this.d + " , return, cid" + r6, new Object[0]);
        return;
    L6:
        m.l("FTAPk_Data", "getPkStatus cid" + r6, new Object[0]);
        this.d = true;
        r.o().N(r6, new GetStatusReq.Builder().build(), new C1547c(this, r7, System.currentTimeMillis()));
    }
}
