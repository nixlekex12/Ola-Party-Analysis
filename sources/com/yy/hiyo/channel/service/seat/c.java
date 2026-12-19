package com.yy.hiyo.channel.service.seat;

import android.content.Context;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.env.l;
import com.yy.base.logger.m;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelExtInfo;
import com.yy.hiyo.channel.base.bean.LocalSeatPatternBean;
import com.yy.hiyo.channel.base.bean.SeatData;
import com.yy.hiyo.channel.base.bean.m1;
import com.yy.hiyo.channel.base.bean.q;
import com.yy.hiyo.channel.base.bean.w1;
import com.yy.hiyo.channel.base.bean.x;
import com.yy.hiyo.channel.base.service.h1;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.channel.base.service.j1;
import com.yy.hiyo.channel.base.service.z0;
import com.yy.hiyo.proto.callback.k;
import com.yy.hiyo.proto.r;
import common.Result;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.mgr.AcceptSitdownReq;
import net.ihago.channel.srv.mgr.AcceptSitdownRes;
import net.ihago.channel.srv.mgr.ChangeSeatReq;
import net.ihago.channel.srv.mgr.ChangeSeatRes;
import net.ihago.channel.srv.mgr.ECode;
import net.ihago.channel.srv.mgr.LockSeatReq;
import net.ihago.channel.srv.mgr.LockSeatRes;
import net.ihago.channel.srv.mgr.SetFreeSeatCountReq;
import net.ihago.channel.srv.mgr.SetFreeSeatCountRes;
import net.ihago.channel.srv.mgr.SetSeatPatternReq;
import net.ihago.channel.srv.mgr.SetSeatPatternRes;
import net.ihago.channel.srv.mgr.SitdownPlzReq;
import net.ihago.channel.srv.mgr.SitdownPlzRes;
import net.ihago.channel.srv.mgr.SitdownReq;
import net.ihago.channel.srv.mgr.SitdownRes;
import net.ihago.channel.srv.mgr.StandupReq;
import net.ihago.channel.srv.mgr.StandupRes;
import net.ihago.inform.srv.mgr.PunishType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;

/* JADX INFO: loaded from: classes7.dex */
public final class c extends com.yy.hiyo.channel.service.a implements h1 {

    @NotNull
    private String d;

    @NotNull
    private final String f;

    @NotNull
    private SeatData g;
    private boolean h;

    public static final class a extends k<AcceptSitdownRes> {
        final /* synthetic */ c g;
        final /* synthetic */ com.yy.base.callback.a<Integer> h;

        a(c r1, com.yy.base.callback.a<Integer> r2, String r3) {
            this.g = r1;
            this.h = r2;
            super(r3);
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((AcceptSitdownRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@NotNull String r2, int r3) {
            Intrinsics.checkNotNullParameter(r2, "reason");
            super.u(r2, r3);
            com.yy.base.callback.a<Integer> r4 = this.h;
            if (r4 == null) goto L6;
            r4.onResponse(null);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((AcceptSitdownRes) r1, r2, r4);
        }

        public void x(@NotNull AcceptSitdownRes r4, long r5, @NotNull String r7) {
            Intrinsics.checkNotNullParameter(r4, CrashHianalyticsData.MESSAGE);
            Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.MessageBody.MSG);
            super.w(r4, r5, r7);
            m.l(c.Th(this.g), "applySitDownPlz message: " + r4, new Object[0]);
            if (r.u(r5) == false) goto L7;
            Integer r8 = r4.seat;
            Intrinsics.checkNotNullExpressionValue(r8, "message.seat");
            if (r8.intValue() <= 0) goto L7;
            boolean r9 = true;
        L9:
            if (c.Nh(this.g).R2().yf().mode != 15) goto L14;
            if (ECode.SEAT_FULL.getValue() != ((int) r5)) goto L14;
            ToastUtils.q(com.yy.base.g.b, x0.k(R.string.tips_multivideo_full_seat), 0);
        L16:
            com.yy.base.callback.a<Integer> r6 = this.h;
            if (r9 == false) goto L20;
            if (r6 == null) goto L23;
            Integer r10 = r4.seat;
        L22:
            r6.onResponse(r10);
        L23:
            c r11 = this.g;
            Boolean r12 = r4.forbid_age;
            Intrinsics.checkNotNullExpressionValue(r12, "message.forbid_age");
            c.Wh(r11, r12.booleanValue());
            return;
        L20:
            if (r6 == null) goto L23;
            r10 = null;
        L14:
            if (com.yy.hiyo.proto.callback.d.k(r4.result) == true) goto L16;
            com.yy.hiyo.channel.component.base.util.d.a(Long.valueOf(r5));
        L7:
            r9 = false;
            goto L9
        }
    }

    public static final class b extends k<ChangeSeatRes> {
        final /* synthetic */ com.yy.base.callback.a<Boolean> g;

        b(com.yy.base.callback.a<Boolean> r1, String r2) {
            this.g = r1;
            super(r2);
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((ChangeSeatRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@NotNull String r2, int r3) {
            Intrinsics.checkNotNullParameter(r2, "reason");
            super.u(r2, r3);
            com.yy.base.callback.a<Boolean> r4 = this.g;
            if (r4 == null) goto L6;
            r4.onResponse(Boolean.FALSE);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((ChangeSeatRes) r1, r2, r4);
        }

        public void x(@NotNull ChangeSeatRes r2, long r3, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r2, CrashHianalyticsData.MESSAGE);
            Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.MessageBody.MSG);
            super.w(r2, r3, r5);
            if (com.yy.hiyo.proto.callback.d.k(r2.result) == true) goto L5;
            com.yy.hiyo.channel.component.base.util.d.a(Long.valueOf(r3));
        L5:
            com.yy.base.callback.a<Boolean> r4 = this.g;
            if (r4 == null) goto L9;
            r4.onResponse(Boolean.valueOf(r.u(r3)));
            return;
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.channel.service.seat.c$c, reason: collision with other inner class name */
    public static final class C1771c extends k<SetSeatPatternRes> {
        final /* synthetic */ c g;
        final /* synthetic */ com.yy.base.callback.a<Boolean> h;

        C1771c(c r1, com.yy.base.callback.a<Boolean> r2, String r3) {
            this.g = r1;
            this.h = r2;
            super(r3);
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((SetSeatPatternRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@NotNull String r4, int r5) {
            Intrinsics.checkNotNullParameter(r4, "reason");
            super.u(r4, r5);
            m.d(c.Th(this.g), "changeSeatNum onError reason: " + r4 + ", code: " + r5, new Object[0]);
            com.yy.base.callback.a<Boolean> r6 = this.h;
            if (r6 == null) goto L6;
            r6.onResponse(Boolean.FALSE);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((SetSeatPatternRes) r1, r2, r4);
        }

        public void x(@NotNull SetSeatPatternRes r4, long r5, @NotNull String r7) {
            Intrinsics.checkNotNullParameter(r4, CrashHianalyticsData.MESSAGE);
            Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.MessageBody.MSG);
            super.w(r4, r5, r7);
            m.l(c.Th(this.g), "changeSeatNum message: " + r4 + ", code: " + r5 + ", msg: " + r7, new Object[0]);
            boolean r6 = r.u(r5);
            com.yy.base.callback.a<Boolean> r8 = this.h;
            if (r8 == null) goto L6;
            r8.onResponse(Boolean.valueOf(r6));
            return;
        }
    }

    public static final class d extends k<LockSeatRes> {
        final /* synthetic */ z0 g;

        d(z0 r1, String r2) {
            this.g = r1;
            super(r2);
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((LockSeatRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            super.u(r3, r4);
            z0 r5 = this.g;
            if (r5 == null) goto L6;
            r5.R(2);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((LockSeatRes) r1, r2, r4);
        }

        public void x(@NotNull LockSeatRes r5, long r6, @NotNull String r8) {
            Intrinsics.checkNotNullParameter(r5, CrashHianalyticsData.MESSAGE);
            Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.MessageBody.MSG);
            super.w(r5, r6, r8);
            if (r.u(r6) == false) goto L8;
            z0 r7 = this.g;
            if (r7 == null) goto L22;
            r7.onSuccess();
            return;
        L22:
            return;
        L8:
            if (r6 != ECode.NO_PERMIT.getValue()) goto L13;
            z0 r9 = this.g;
            if (r9 == null) goto L24;
            r9.R(1);
            return;
        L24:
            return;
        L13:
            if (r6 != ECode.OTHER_PEOPLE_ON_SEAT.getValue()) goto L18;
            z0 r10 = this.g;
            if (r10 == null) goto L17;
            r10.R(2);
        L17:
            ToastUtils.q(com.yy.base.g.b, x0.k(R.string.short_tips_lock_fail), 0);
            return;
        L18:
            z0 r11 = this.g;
            if (r11 == null) goto L27;
            r11.R(2);
            return;
        }
    }

    public static final class e extends k<SitdownPlzRes> {
        final /* synthetic */ z0 g;

        e(z0 r1, String r2) {
            this.g = r1;
            super(r2);
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((SitdownPlzRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@NotNull String r3, int r4) {
            Intrinsics.checkNotNullParameter(r3, "reason");
            super.u(r3, r4);
            z0 r5 = this.g;
            if (r5 == null) goto L6;
            r5.R(2);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((SitdownPlzRes) r1, r2, r4);
        }

        public void x(@NotNull SitdownPlzRes r3, long r4, @NotNull String r6) {
            Intrinsics.checkNotNullParameter(r3, CrashHianalyticsData.MESSAGE);
            Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.MessageBody.MSG);
            super.w(r3, r4, r6);
            if (r.u(r4) == false) goto L8;
            z0 r7 = this.g;
            if (r7 == null) goto L17;
            r7.onSuccess();
        L17:
            if (com.yy.hiyo.proto.callback.d.k(r3.result) == true) goto L20;
            com.yy.hiyo.channel.component.base.util.d.a(Long.valueOf(r4));
            return;
        L20:
            return;
        L8:
            if (r4 != ECode.NO_PERMIT.getValue()) goto L12;
            z0 r8 = this.g;
            if (r8 == null) goto L17;
            long r0 = 1;
        L15:
            r8.R(r0);
            goto L17
        L12:
            r8 = this.g;
            if (r8 == null) goto L17;
            r0 = 2;
            goto L15
        }
    }

    public static final class f extends k<StandupRes> {
        final /* synthetic */ c g;
        final /* synthetic */ z0 h;

        f(c r1, z0 r2, String r3) {
            this.g = r1;
            this.h = r2;
            super(r3);
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((StandupRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@NotNull String r4, int r5) {
            Intrinsics.checkNotNullParameter(r4, "reason");
            super.u(r4, r5);
            m.l(c.Th(this.g), "makeStandUp onError reason: %s, code: %d", new Object[]{r4, Integer.valueOf(r5)});
            z0 r6 = this.h;
            if (r6 == null) goto L6;
            r6.R(2);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((StandupRes) r1, r2, r4);
        }

        public void x(@NotNull StandupRes r4, long r5, @NotNull String r7) {
            Intrinsics.checkNotNullParameter(r4, CrashHianalyticsData.MESSAGE);
            Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.MessageBody.MSG);
            super.w(r4, r5, r7);
            boolean r6 = r.u(r5);
            m.l(c.Th(this.g), "makeStandUp onResponse %b, code %s", new Object[]{Boolean.valueOf(r6), Long.valueOf(r5)});
            if (r6 == false) goto L8;
            z0 r8 = this.h;
            if (r8 == null) goto L17;
            r8.onSuccess();
            return;
        L17:
            return;
        L8:
            if (r5 != ECode.NO_PERMIT.getValue()) goto L12;
            z0 r9 = this.h;
            if (r9 == null) goto L19;
            long r10 = 1;
        L15:
            r9.R(r10);
            return;
        L19:
            return;
        L12:
            r9 = this.h;
            if (r9 == null) goto L20;
            r10 = 2;
            goto L15
        }
    }

    public static final class g extends k<SetFreeSeatCountRes> {
        final /* synthetic */ c g;
        final /* synthetic */ com.yy.base.callback.a<Boolean> h;

        g(c r1, com.yy.base.callback.a<Boolean> r2, String r3) {
            this.g = r1;
            this.h = r2;
            super(r3);
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((SetFreeSeatCountRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@NotNull String r4, int r5) {
            Intrinsics.checkNotNullParameter(r4, "reason");
            super.u(r4, r5);
            m.d(c.Th(this.g), "setFreeSeatCount onError reason: " + r4 + ", code: " + r5, new Object[0]);
            com.yy.base.callback.a<Boolean> r6 = this.h;
            if (r6 == null) goto L6;
            r6.onResponse(Boolean.FALSE);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((SetFreeSeatCountRes) r1, r2, r4);
        }

        public void x(@NotNull SetFreeSeatCountRes r4, long r5, @NotNull String r7) {
            Intrinsics.checkNotNullParameter(r4, CrashHianalyticsData.MESSAGE);
            Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.MessageBody.MSG);
            super.w(r4, r5, r7);
            m.l(c.Th(this.g), "setFreeSeatCount message: " + r4 + ", code: " + r5 + ", msg: " + r7, new Object[0]);
            boolean r6 = r.u(r5);
            com.yy.base.callback.a<Boolean> r8 = this.h;
            if (r8 == null) goto L6;
            r8.onResponse(Boolean.valueOf(r6));
            return;
        }
    }

    @SourceDebugExtension
    public static final class h extends k<SitdownRes> {
        final /* synthetic */ c g;
        final /* synthetic */ com.yy.base.callback.a<w1> h;
        final /* synthetic */ int i;

        h(c r1, com.yy.base.callback.a<w1> r2, int r3, String r4) {
            this.g = r1;
            this.h = r2;
            this.i = r3;
            super(r4);
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((SitdownRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@NotNull String r6, int r7) {
            Intrinsics.checkNotNullParameter(r6, "reason");
            super.u(r6, r7);
            com.yy.base.callback.a<w1> r0 = this.h;
            if (r0 == null) goto L6;
            r0.onResponse(new w1(-1, r7, r6));
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((SitdownRes) r1, r2, r4);
        }

        public void x(@NotNull SitdownRes r7, long r8, @NotNull String r10) {
            Intrinsics.checkNotNullParameter(r7, CrashHianalyticsData.MESSAGE);
            Intrinsics.checkNotNullParameter(r10, RemoteMessageConst.MessageBody.MSG);
            super.w(r7, r8, r10);
            m.l(c.Th(this.g), "sitDown message: " + r7, new Object[0]);
            if (r.u(r8) == false) goto L7;
            Integer r1 = r7.seat;
            Intrinsics.checkNotNullExpressionValue(r1, "message.seat");
            if (r1.intValue() < 0) goto L7;
            boolean r2 = true;
        L9:
            if (com.yy.hiyo.proto.callback.d.k(r7.result) == true) goto L11;
            com.yy.hiyo.channel.component.base.util.d.a(Long.valueOf(r8));
        L11:
            if (r2 == false) goto L16;
            com.yy.base.callback.a<w1> r3 = this.h;
            if (r3 == null) goto L15;
            r3.onResponse(new w1(r7.seat.intValue(), r8, r10));
        L15:
            ((com.yy.hiyo.report.base.a) ServiceManagerProxy.getService(com.yy.hiyo.report.base.a.class)).om(new PunishType[]{PunishType.PT_DEV_SIT_DOWN, PunishType.PT_SIT_DOWN});
        L28:
            c r9 = this.g;
            Boolean r11 = r7.forbid_age;
            Intrinsics.checkNotNullExpressionValue(r11, "message.forbid_age");
            c.Wh(r9, r11.booleanValue());
            return;
        L16:
            com.yy.base.callback.a<w1> r4 = this.h;
            if (r4 == null) goto L20;
            r4.onResponse(new w1(-1, r8, r10));
        L20:
            if (r8 != ECode.FREE_SIT_DOWN_LIMIT.getValue()) goto L28;
            com.yy.hiyo.report.base.a r12 = (com.yy.hiyo.report.base.a) ServiceManagerProxy.getService(com.yy.hiyo.report.base.a.class);
            int r13 = this.i;
            String r14 = this.g.Zh();
            Result r0 = r7.result;
            if (r0 == null) goto L24;
            String r5 = r0.errmsg;
        L25:
            if (r5 != null) goto L27;
            r5 = "";
        L27:
            String r6 = c.Nh(this.g).R2().yf().getId();
            Intrinsics.checkNotNullExpressionValue(r6, "channel.pluginService.curPluginData.id");
            r12.tb(r13, r14, r5, r6);
            goto L28
        L24:
            r5 = null;
        L7:
            r2 = false;
            goto L9
        }
    }

    public static final class i extends k<StandupRes> {
        final /* synthetic */ c g;
        final /* synthetic */ com.yy.base.callback.a<Boolean> h;

        i(c r1, com.yy.base.callback.a<Boolean> r2, String r3) {
            this.g = r1;
            this.h = r2;
            super(r3);
        }

        @Override // com.yy.hiyo.proto.callback.d
        public long j() {
            return 0;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((StandupRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((StandupRes) r1, r2, r4);
        }

        public void x(@NotNull StandupRes r3, long r4, @NotNull String r6) {
            Intrinsics.checkNotNullParameter(r3, CrashHianalyticsData.MESSAGE);
            Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.MessageBody.MSG);
            super.w(r3, r4, r6);
            m.l(c.Th(this.g), "standUp uid %s code:%s", new Object[]{Long.valueOf(com.yy.appbase.account.b.n()), Long.valueOf(r4)});
            com.yy.base.callback.a<Boolean> r5 = this.h;
            if (r5 == null) goto L6;
            r5.onResponse(Boolean.TRUE);
            return;
        }
    }

    public c(@NotNull String r2, @NotNull j r3) {
        Intrinsics.checkNotNullParameter(r2, "mChannelId");
        Intrinsics.checkNotNullParameter(r3, "channel");
        super(r3);
        this.d = r2;
        this.f = "SeatService";
        this.g = new SeatData();
    }

    public static final /* synthetic */ j Nh(c r0) {
        return r0.a;
    }

    public static final /* synthetic */ String Th(c r0) {
        return r0.f;
    }

    public static final /* synthetic */ void Wh(c r0, boolean r1) {
        r0.h = r1;
    }

    @Override // com.yy.hiyo.channel.base.service.h1
    @NotNull
    public List<m1> Af() {
        List<m1> r0 = this.g.getHasUserSeatList();
        Intrinsics.checkNotNullExpressionValue(r0, "mSeatData.hasUserSeatList");
        return r0;
    }

    @Override // com.yy.hiyo.channel.base.service.h1
    public void B4(int r5, @Nullable com.yy.base.callback.a<Boolean> r6) {
        m.l(this.f, "changeSeat seat %d, callback %s", new Object[]{Integer.valueOf(r5), r6});
        ChangeSeatReq r7 = new ChangeSeatReq.Builder().cid(this.d).seat(Integer.valueOf(r5)).build();
        r.o().N(this.d, r7, new b(r6, this.f + " changeSeat"));
    }

    @Override // com.yy.hiyo.channel.base.service.h1
    @NotNull
    public List<m1> E() {
        List<m1> r0 = this.g.getSeatList();
        Intrinsics.checkNotNullExpressionValue(r0, "mSeatData.seatList");
        return r0;
    }

    @Override // com.yy.hiyo.channel.base.service.h1
    public int Eb(long r2) {
        return this.g.getSeatIndex(r2);
    }

    @Override // com.yy.hiyo.channel.base.service.h1
    @NotNull
    public List<Long> Ee() {
        List<Long> r0 = this.g.getSeatStatusList();
        Intrinsics.checkNotNullExpressionValue(r0, "mSeatData.seatStatusList");
        return r0;
    }

    @Override // com.yy.hiyo.channel.base.service.h1
    public void F2(boolean r4, int r5, @Nullable z0 r6) {
        m.l(this.f, "lockSeat " + r4 + ",  " + r5, new Object[0]);
        LockSeatReq r7 = new LockSeatReq.Builder().cid(this.d).lock(Boolean.valueOf(r4)).seat(Integer.valueOf(r5)).build();
        r.o().N(this.d, r7, new d(r6, this.f + " lockSeat"));
    }

    @Override // com.yy.hiyo.channel.base.service.h1
    public void F7(@NotNull com.yy.hiyo.channel.base.service.d r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.g.removeBeforeUpdateSeatListener(r2);
    }

    @Override // com.yy.hiyo.channel.base.service.h1
    public boolean Fa(long r2) {
        return this.g.isInSeat(r2);
    }

    @Override // com.yy.hiyo.channel.base.service.h1
    public long H(long r2) {
        return this.g.getSeatStatus(r2);
    }

    @Override // com.yy.hiyo.channel.base.service.h1
    public boolean I2() {
        return this.g.isSeatFullWithLocked();
    }

    @Override // com.yy.hiyo.channel.base.service.h1
    public boolean M4(long r2) {
        if (this.g.isInSeat(r2) == false) goto L5;
    L8:
        return true;
    L5:
        if (this.g.isInOtherSeat(r2) == true) goto L8;
        return false;
    }

    @Override // com.yy.hiyo.channel.base.service.h1
    public void N2(int r5, @Nullable com.yy.base.callback.a<Boolean> r6) {
        m.l(this.f, "changeSeatMode mode:" + r5, new Object[0]);
        SetSeatPatternReq r7 = new SetSeatPatternReq.Builder().cid(this.d).seat_pattern(Integer.valueOf(r5)).build();
        r.o().N(this.d, r7, new C1771c(this, r6, this.f + " changeSeatMode"));
    }

    @Override // com.yy.hiyo.channel.base.service.h1
    public void Q6(@NotNull j1 r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.g.removeSeatUpdateListener(r2);
    }

    @Override // com.yy.hiyo.channel.base.service.h1
    public boolean Qe() {
        return h1.a.c(this);
    }

    @Override // com.yy.hiyo.channel.base.service.h1
    public void Sb(int r4) {
        m.l(this.f, "updateSeatPattern seatPattern:" + r4, new Object[0]);
        this.g.updateSeatPattern(r4);
    }

    @Override // com.yy.hiyo.channel.base.service.h1
    public boolean T9() {
        return this.g.hasUserInSeat();
    }

    @Override // com.yy.hiyo.channel.base.service.h1
    public void U1(@NotNull List<? extends m1> r2) {
        Intrinsics.checkNotNullParameter(r2, "list");
        this.g.updateTeamUpSeat(r2);
    }

    @Override // com.yy.hiyo.channel.base.service.h1
    public boolean W8() {
        return h1.a.b(this);
    }

    @Override // com.yy.hiyo.channel.base.service.h1
    public boolean X1(long r1) {
        if (1 == Eb(r1)) goto L7;
        return false;
    L7:
        return true;
    }

    @Override // com.yy.hiyo.channel.base.service.h1
    public void Yb(@Nullable com.yy.base.callback.a<Boolean> r6) {
        m.l(this.f, "standUp uid %s", new Object[]{Long.valueOf(com.yy.appbase.account.b.n())});
        StandupReq r0 = new StandupReq.Builder().cid(this.d).build();
        r.o().N(this.d, r0, new i(this, r6, this.f + " standUp"));
    }

    @Override // com.yy.hiyo.channel.base.service.h1
    @NotNull
    public List<LocalSeatPatternBean> Z0() {
        ChannelDetailInfo r0 = this.a.x().a1();
        if (r0 == null) goto L9;
        ChannelExtInfo r1 = r0.extInfo;
        if (r1 == null) goto L9;
        Map<String, String> r2 = r1.transEnterInfo;
        if (r2 == null) goto L9;
        String r3 = r2.get("net.ihago.channel.srv.mgr:seatPatterns");
    L10:
        ArrayList r4 = new ArrayList();
        List r5 = com.yy.base.utils.json.a.i(r3, LocalSeatPatternBean.class);     // Catch: JSONException -> L13
        Intrinsics.checkNotNullExpressionValue(r5, "list");     // Catch: JSONException -> L13
        r4.addAll(r5);     // Catch: JSONException -> L13
    L14:
        return r4;
    L13:
        m.d(this.f, "JSONException seatPattern:" + r3, new Object[0]);
    L9:
        r3 = null;
        goto L10
    }

    @Override // com.yy.hiyo.channel.base.service.h1
    public void Z1(int r5, long r6, @Nullable z0 r8) {
        m.l(this.f, "makeSitDown index %d, uid %d, callback %s", new Object[]{Integer.valueOf(r5), Long.valueOf(r6), r8});
        SitdownPlzReq r7 = new SitdownPlzReq.Builder().cid(this.d).seat(Integer.valueOf(r5)).uid(Long.valueOf(r6)).build();
        r.o().N(this.d, r7, new e(r8, this.f + " makeSitDown"));
    }

    @NotNull
    public final String Zh() {
        return this.d;
    }

    @Override // com.yy.hiyo.channel.base.service.h1
    @NotNull
    public List<Long> d6() {
        List<Long> r0 = this.g.getSeatUidsList();
        Intrinsics.checkNotNullExpressionValue(r0, "mSeatData.seatUidsList");
        return r0;
    }

    @Override // com.yy.hiyo.channel.base.service.h1
    public boolean dc() {
        return this.h;
    }

    @Override // com.yy.hiyo.channel.base.service.h1
    public boolean ea() {
        return this.g.isSeatFull();
    }

    @Override // com.yy.hiyo.channel.base.service.h1
    public boolean eg() {
        long r0 = com.yy.appbase.account.b.n();
        Long r2 = this.g.getLastValidFirstSeatUid();
        if (r2 != null) goto L6;
    L8:
        return false;
    L6:
        if (r0 != r2.longValue()) goto L8;
        return true;
    }

    @Override // com.yy.hiyo.channel.base.service.h1
    public void f2(long r5, @Nullable z0 r7) {
        m.l(this.f, "makeStandUp %d", new Object[]{Long.valueOf(r5)});
        StandupReq r6 = new StandupReq.Builder().cid(this.d).uid(Long.valueOf(r5)).build();
        r.o().N(this.d, r6, new f(this, r7, this.f + " makeStandUp"));
    }

    @Override // com.yy.hiyo.channel.base.service.h1
    @NotNull
    public SeatData g6() {
        return this.g;
    }

    @Override // com.yy.hiyo.channel.base.service.h1
    public boolean mg(int r2) {
        return this.g.isSeatLocked(r2);
    }

    @Override // com.yy.hiyo.channel.base.service.h1
    public void o2(@Nullable j1 r2) {
        this.g.addSeatUpdateListener(r2);
    }

    @Override // com.yy.hiyo.channel.service.a, com.yy.hiyo.channel.base.service.pluginservice.a, com.yy.hiyo.channel.base.service.f
    public void onDestroy() {
        super.onDestroy();
        this.g.clear();
        l.d0(this.a.e(), -1);
    }

    @Override // com.yy.hiyo.channel.base.service.h1
    public void pg(boolean r1) {
        this.h = r1;
    }

    @Override // com.yy.hiyo.channel.base.service.h1
    public void q5(@NotNull String r5, boolean r6, @Nullable com.yy.base.callback.a<Integer> r7) {
        Intrinsics.checkNotNullParameter(r5, "plzId");
        if (com.yy.hiyo.login.base.utils.a.a(12) == false) goto L7;
        if (r7 == null) goto L9;
        r7.onResponse(null);
        return;
    L9:
        return;
    L7:
        m.l(this.f, "acceptSitDownPlz plzId %s, accept %b, callback %s", new Object[]{r5, Boolean.valueOf(r6), r7});
        AcceptSitdownReq r8 = new AcceptSitdownReq.Builder().cid(this.d).accept(Boolean.valueOf(r6)).plz_id(r5).build();
        r.o().N(this.d, r8, new a(this, r7, this.f + " acceptSitDownPlz"));
    }

    @Override // com.yy.hiyo.channel.base.service.h1
    public int qf() {
        return this.g.getSeatPattern();
    }

    @Override // com.yy.hiyo.channel.base.service.h1
    @NotNull
    public List<m1> rb() {
        List<m1> r0 = this.g.getTeamUpSeatList();
        Intrinsics.checkNotNullExpressionValue(r0, "mSeatData.teamUpSeatList");
        return r0;
    }

    @Override // com.yy.hiyo.channel.service.a
    public void sh(boolean r2, @NotNull ChannelDetailInfo r3, @NotNull x r4) {
        Intrinsics.checkNotNullParameter(r3, "info");
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        super.sh(r2, r3, r4);
        this.g.update(r4.c, true);
        this.g.updateSeatPattern(r4.d);
        l.d0(this.a.e(), this.g.getHasUserSeatList().size());
    }

    @Override // com.yy.hiyo.channel.base.service.h1
    public void tc(int r5, @Nullable com.yy.base.callback.a<Boolean> r6) {
        m.l(this.f, "setFreeSeatCount free seat:" + r5, new Object[0]);
        SetFreeSeatCountReq r7 = new SetFreeSeatCountReq.Builder().cid(this.d).free_seat_count(Long.valueOf((long) r5)).build();
        r.o().N(this.d, r7, new g(this, r6, this.f + " setFreeSeatCount"));
    }

    @Override // com.yy.hiyo.channel.base.service.h1
    public void te() {
        this.g.clear();
    }

    @Override // com.yy.hiyo.channel.base.service.h1
    public boolean u(int r1) {
        return h1.a.a(this, r1);
    }

    @Override // com.yy.hiyo.channel.base.service.h1
    public boolean w5(long r2) {
        return this.g.isOnlyInOtherSeat(r2);
    }

    @Override // com.yy.hiyo.channel.base.service.h1
    public void w6() {
        this.g.clearLastValidFirstSeatUid();
    }

    @Override // com.yy.hiyo.channel.service.a
    public void yh(@NotNull q r6) {
        Intrinsics.checkNotNullParameter(r6, "notify");
        int r0 = q.b.q;
        int r1 = r6.b;
        if (r0 != r1) goto L13;
        if (1 == r6.c.l.c) goto L7;
        return;
    L7:
        if (Fa(com.yy.appbase.account.b.n()) == true) goto L9;
        return;
    L9:
        if (r6.c.l.b != com.yy.appbase.account.b.n()) goto L33;
        Context r7 = com.yy.base.g.b;
        int r2 = R.string.tips_open_room_mic_forbid;
    L11:
        ToastUtils.q(r7, x0.k(r2), 0);
        return;
    L33:
        return;
    L13:
        if (q.b.Z != r1) goto L22;
        if (1 == r6.c.n.c) goto L17;
        return;
    L17:
        if (Fa(com.yy.appbase.account.b.n()) == true) goto L19;
        return;
    L19:
        if (r6.c.n.b != com.yy.appbase.account.b.n()) goto L37;
        r7 = com.yy.base.g.b;
        r2 = R.string.tips_open_video_forbid;
        goto L11
    L37:
        return;
    L22:
        if (q.b.i != r1) goto L25;
        z(r6.c.d.a, true);
        return;
    L25:
        if (q.b.l0 != r1) goto L28;
        this.h = false;
        return;
    L28:
        if (q.b.p0 != r1) goto L40;
        Sb(r6.c.h0.seatPattern);
        return;
    }

    @Override // com.yy.hiyo.channel.base.service.h1
    public void z(@Nullable List<? extends m1> r2, boolean r3) {
        if (r2 == null) goto L5;
        this.g.update(r2, r3);
        l.d0(this.a.e(), this.g.getHasUserSeatList().size());
        return;
    }

    @Override // com.yy.hiyo.channel.base.service.h1
    public void zc(int r6, @Nullable com.yy.base.callback.a<w1> r7) {
        if (com.yy.hiyo.login.base.utils.a.a(12) == false) goto L7;
        if (r7 == null) goto L9;
        r7.onResponse(null);
        return;
    L9:
        return;
    L7:
        m.l(this.f, "sitDown index: %d", new Object[]{Integer.valueOf(r6)});
        SitdownReq r0 = new SitdownReq.Builder().cid(this.d).seat(Integer.valueOf(r6)).build();
        r.o().N(this.d, r0, new h(this, r7, r6, this.f + " sitDown"));
    }
}
