package com.yy.hiyo.amongus;

import android.content.Context;
import android.os.Message;
import biz.CInfo;
import biz.SourceEntry;
import com.live.party.R;
import com.squareup.wire.AndroidMessage;
import com.yy.base.utils.ToastUtils;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.proto.r;
import common.Result;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.channel.srv.amongus.CreateMyChannelReq;
import net.ihago.channel.srv.amongus.CreateMyChannelRes;
import net.ihago.channel.srv.amongus.ReportSeatStatusReq;
import net.ihago.channel.srv.amongus.ReportSeatStatusRes;
import net.ihago.channel.srv.amongus.SeatReportType;
import net.ihago.channel.srv.mgr.EntryPoint;
import net.ihago.room.srv.teamupmatch.GetTeamUpRoomStatusReq;
import net.ihago.room.srv.teamupmatch.GetTeamUpRoomStatusRes;
import net.ihago.room.srv.teamupmatch.MatchType;
import net.ihago.room.srv.teamupmatch.TeamUpMatchReq;
import net.ihago.room.srv.teamupmatch.TeamUpMatchRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class g implements com.yy.hiyo.amongus.base.d {

    public static final class a extends com.yy.hiyo.proto.callback.k<CreateMyChannelRes> {
        final /* synthetic */ com.yy.appbase.callback.b<CInfo> g;

        a(com.yy.appbase.callback.b<CInfo> r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((CreateMyChannelRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@NotNull String r5, int r6) {
            Intrinsics.checkNotNullParameter(r5, "reason");
            com.yy.base.logger.m.d("AmongUsService", "createMyChannel onError = " + r5, new Object[0]);
            com.yy.appbase.callback.b<CInfo> r0 = this.g;
            if (r0 == null) goto L6;
            r0.W8(r6, r5, new Object[0]);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((CreateMyChannelRes) r1, r2, r4);
        }

        public void x(@NotNull CreateMyChannelRes r7, long r8, @Nullable String r10) {
            Intrinsics.checkNotNullParameter(r7, "res");
            if (r.u(r8) == false) goto L6;
            CInfo r9 = r7.cinfo;
            Intrinsics.checkNotNullExpressionValue(r9, "res.cinfo");
            Message r11 = Message.obtain();
            r11.what = com.yy.appbase.a.d.f;
            EnterParam r12 = EnterParam.obtain(r9.cid, SourceEntry.SE_AMONGUS_ENTRY.getValue());
            r12.entryInfo = new EntryInfo(FirstEntType.OTHER_ROOM_LIST, "2", null, 4, null);
            r11.obj = r12;
            v.r().v(r11);
            return;
        L6:
            if (com.yy.base.utils.r.e(r10) == false) goto L8;
            ToastUtils.m(com.yy.base.g.b, R.string.among_us_user_create_fail, 0);
        L9:
            com.yy.base.logger.m.d("AmongUsService", "createMyChannel fail = code" + r8 + " msg:" + r10, new Object[0]);
            return;
        L8:
            ToastUtils.q(com.yy.base.g.b, r10, 0);
            goto L9
        }
    }

    public static final class b implements com.yy.appbase.callback.b<GetTeamUpRoomStatusRes.TeamUpRoomStatus> {
        final /* synthetic */ com.yy.hiyo.amongus.base.f a;

        public /* synthetic */ class a {
            public static final /* synthetic */ int[] a = null;

            static {
                int[] r0 = new int[GetTeamUpRoomStatusRes.TeamUpRoomStatus.values().length];
                r0[GetTeamUpRoomStatusRes.TeamUpRoomStatus.TEAM_UP_ROOM_CREATED.ordinal()] = 1;     // Catch: NoSuchFieldError -> L11
            L19:
                r0[GetTeamUpRoomStatusRes.TeamUpRoomStatus.TEAM_UP_ROOM_ENDED.ordinal()] = 2;     // Catch: NoSuchFieldError -> L12
            L27:
                r0[GetTeamUpRoomStatusRes.TeamUpRoomStatus.TEAM_UP_ROOM_STARTED.ordinal()] = 3;     // Catch: NoSuchFieldError -> L13
            L21:
                r0[GetTeamUpRoomStatusRes.TeamUpRoomStatus.TEAM_UP_ROOM_NONE.ordinal()] = 4;     // Catch: NoSuchFieldError -> L14
            L23:
                r0[GetTeamUpRoomStatusRes.TeamUpRoomStatus.TEAM_UP_ROOM_INVALID.ordinal()] = 5;     // Catch: NoSuchFieldError -> L15
            L17:
                r0[GetTeamUpRoomStatusRes.TeamUpRoomStatus.TEAM_UP_ROOM_NOT_EXIST.ordinal()] = 6;     // Catch: NoSuchFieldError -> L16
            L9:
                a = r0;
            }
        }

        b(com.yy.hiyo.amongus.base.f r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(GetTeamUpRoomStatusRes.TeamUpRoomStatus r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            this.a.a(true);
        }

        public void a(@Nullable GetTeamUpRoomStatusRes.TeamUpRoomStatus r4, @NotNull Object... r5) {
            Intrinsics.checkNotNullParameter(r5, "ext");
            com.yy.base.logger.m.l("AmongUsService", "getTeamUpRoomStatus = " + r4, new Object[0]);
            if (r4 != null) goto L5;
            int r6 = -1;
        L7:
            switch(r6) {
                case 1: goto L12;
                case 2: goto L12;
                case 3: goto L10;
                case 4: goto L9;
                case 5: goto L9;
                case 6: goto L9;
                default: goto L12;
            };
        L9:
            Context r7 = com.yy.base.g.b;
            int r8 = R.string.among_us_room_invalid;
        L11:
            ToastUtils.l(r7, r8);
            this.a.a(false);
            return;
        L10:
            r7 = com.yy.base.g.b;
            r8 = R.string.among_us_room_is_start;
            goto L11
        L12:
            this.a.a(true);
            return;
        L5:
            r6 = a.a[r4.ordinal()];
            goto L7
        }
    }

    public static final class c extends com.yy.hiyo.proto.callback.k<GetTeamUpRoomStatusRes> {
        final /* synthetic */ com.yy.appbase.callback.b<GetTeamUpRoomStatusRes.TeamUpRoomStatus> g;

        c(com.yy.appbase.callback.b<GetTeamUpRoomStatusRes.TeamUpRoomStatus> r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(Object r1) {
            x((GetTeamUpRoomStatusRes) r1);
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            y((GetTeamUpRoomStatusRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@NotNull String r5, int r6) {
            Intrinsics.checkNotNullParameter(r5, "reason");
            com.yy.base.logger.m.l("AmongUsService", "getTeamUpRoomStatus onError = " + r5, new Object[0]);
            com.yy.appbase.callback.b<GetTeamUpRoomStatusRes.TeamUpRoomStatus> r0 = this.g;
            if (r0 == null) goto L6;
            r0.W8(r6, r5, new Object[0]);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void v(AndroidMessage r1) {
            x((GetTeamUpRoomStatusRes) r1);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            y((GetTeamUpRoomStatusRes) r1, r2, r4);
        }

        public void x(@Nullable GetTeamUpRoomStatusRes r6) {
            super.v(r6);
            String r0 = null;
            Integer r1 = null;
            r0 = null;
            if (r6 == null) goto L7;
            Result r2 = r6.result;
            if (r2 == null) goto L7;
            Long r3 = r2.errcode;
        L8:
            if (r3 != null) goto L10;
            long r4 = -1;
        L12:
            if (q(r4) == false) goto L21;
            com.yy.appbase.callback.b<GetTeamUpRoomStatusRes.TeamUpRoomStatus> r5 = this.g;
            if (r5 == null) goto L30;
            if (r6 == null) goto L17;
            r1 = r6.room_status;
        L17:
            if (r1 != null) goto L19;
            int r7 = GetTeamUpRoomStatusRes.TeamUpRoomStatus.UNRECOGNIZED.getValue();
        L20:
            r5.O1(GetTeamUpRoomStatusRes.TeamUpRoomStatus.fromValue(r7), new Object[0]);
            return;
        L19:
            r7 = r1.intValue();
            goto L20
        L30:
            return;
        L21:
            com.yy.appbase.callback.b<GetTeamUpRoomStatusRes.TeamUpRoomStatus> r8 = this.g;
            if (r8 == null) goto L32;
            int r9 = (int) r4;
            if (r6 == null) goto L28;
            Result r10 = r6.result;
            if (r10 == null) goto L28;
            r0 = r10.errmsg;
        L28:
            r8.W8(r9, r0, new Object[0]);
            return;
        L32:
            return;
        L10:
            r4 = r3.longValue();
        L7:
            r3 = null;
            goto L8
        }

        public void y(@NotNull GetTeamUpRoomStatusRes r3, long r4, @Nullable String r6) {
            Intrinsics.checkNotNullParameter(r3, "res");
            if (q(r4) == false) goto L7;
            com.yy.appbase.callback.b<GetTeamUpRoomStatusRes.TeamUpRoomStatus> r5 = this.g;
            if (r5 == null) goto L11;
            Integer r7 = r3.room_status;
            Intrinsics.checkNotNullExpressionValue(r7, "res.room_status");
            r5.O1(GetTeamUpRoomStatusRes.TeamUpRoomStatus.fromValue(r7.intValue()), new Object[0]);
            return;
        L11:
            return;
        L7:
            com.yy.appbase.callback.b<GetTeamUpRoomStatusRes.TeamUpRoomStatus> r8 = this.g;
            if (r8 == null) goto L13;
            r8.W8((int) r4, r6, new Object[0]);
            return;
        }
    }

    public static final class d extends com.yy.hiyo.proto.callback.k<ReportSeatStatusRes> {
        final /* synthetic */ com.yy.appbase.callback.b<Boolean> g;

        d(com.yy.appbase.callback.b<Boolean> r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((ReportSeatStatusRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@NotNull String r5, int r6) {
            Intrinsics.checkNotNullParameter(r5, "reason");
            com.yy.base.logger.m.l("AmongUsService", "reportSeatStatus onError = " + r5, new Object[0]);
            com.yy.appbase.callback.b<Boolean> r0 = this.g;
            if (r0 == null) goto L6;
            r0.W8(r6, r5, new Object[0]);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((ReportSeatStatusRes) r1, r2, r4);
        }

        public void x(@NotNull ReportSeatStatusRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, "res");
            if (q(r3) == false) goto L7;
            com.yy.appbase.callback.b<Boolean> r4 = this.g;
            if (r4 == null) goto L11;
            r4.O1(Boolean.TRUE, new Object[0]);
            return;
        L11:
            return;
        L7:
            com.yy.appbase.callback.b<Boolean> r6 = this.g;
            if (r6 == null) goto L13;
            r6.W8((int) r3, r5, new Object[0]);
            return;
        }
    }

    public static final class e extends com.yy.hiyo.proto.callback.k<TeamUpMatchRes> {
        final /* synthetic */ com.yy.hiyo.amongus.base.e g;

        e(com.yy.hiyo.amongus.base.e r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public long j() {
            return 0;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((TeamUpMatchRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@NotNull String r4, int r5) {
            Intrinsics.checkNotNullParameter(r4, "reason");
            com.yy.base.logger.m.l("AmongUsService", "requestTeamUpMatch onError = " + r4, new Object[0]);
            com.yy.hiyo.amongus.base.e r0 = this.g;
            if (r0 == null) goto L6;
            r0.onFailed(r5, r4);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((TeamUpMatchRes) r1, r2, r4);
        }

        public void x(@NotNull TeamUpMatchRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, "res");
            if (q(r3) == false) goto L7;
            com.yy.hiyo.amongus.base.e r4 = this.g;
            if (r4 == null) goto L11;
            String r6 = r2.cid;
            Intrinsics.checkNotNullExpressionValue(r6, "res.cid");
            r4.onSuccess(r6);
            return;
        L11:
            return;
        L7:
            com.yy.hiyo.amongus.base.e r7 = this.g;
            if (r7 == null) goto L13;
            r7.onFailed((int) r3, r5);
            return;
        }
    }

    public g() {
    }

    private final void b(String r3, com.yy.appbase.callback.b<GetTeamUpRoomStatusRes.TeamUpRoomStatus> r4) {
        GetTeamUpRoomStatusReq r5 = new GetTeamUpRoomStatusReq.Builder().cid(r3).build();
        r.o().M(r5, new c(r4));
    }

    @Override // com.yy.hiyo.amongus.base.d
    public void A4(@NotNull String r2, @NotNull com.yy.hiyo.amongus.base.f r3) {
        Intrinsics.checkNotNullParameter(r2, "cid");
        Intrinsics.checkNotNullParameter(r3, "callback");
        b(r2, new b(r3));
    }

    @Override // com.yy.hiyo.amongus.base.d
    public void Ce(@Nullable com.yy.appbase.callback.b<CInfo> r4) {
        CreateMyChannelReq r0 = new CreateMyChannelReq.Builder().entry_point(Integer.valueOf(EntryPoint.AMONGUS_MATCH.getValue())).sequence(Long.valueOf(System.currentTimeMillis())).build();
        r.o().M(r0, new a(r4));
    }

    @Override // com.yy.hiyo.amongus.base.d
    public void Jg(@Nullable com.yy.hiyo.amongus.base.e r4) {
        TeamUpMatchReq r0 = new TeamUpMatchReq.Builder().match_type(Integer.valueOf(MatchType.MATCH_AMONG_US.getValue())).build();
        r.o().H(r0, new e(r4));
    }

    @Override // com.yy.hiyo.amongus.base.d
    public void Yj(@NotNull String r3, @NotNull SeatReportType r4, long r5, int r7, @Nullable com.yy.appbase.callback.b<Boolean> r8) {
        Intrinsics.checkNotNullParameter(r3, "cid");
        Intrinsics.checkNotNullParameter(r4, "reportType");
        r.o().H(new ReportSeatStatusReq.Builder().cid(r3).sequence(Long.valueOf(System.currentTimeMillis())).report_type(r4).ts(Long.valueOf(r5)).seat(Long.valueOf(r7)).build(), new d(r8));
    }
}
