package com.yy.hiyo.channel.service.teamup;

import android.os.Build;
import android.os.SystemClock;
import android.util.Base64;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.permission.helper.e;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.unifyconfig.config.a2;
import com.yy.appbase.unifyconfig.config.c2;
import com.yy.appbase.unifyconfig.config.y1;
import com.yy.base.logger.m;
import com.yy.base.utils.d1;
import com.yy.hiyo.channel.base.ChannelDefine;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelExtInfo;
import com.yy.hiyo.channel.base.bean.TeamUpInfoBean;
import com.yy.hiyo.channel.base.service.o1;
import com.yy.hiyo.channel.base.service.p1;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.bean.GameInfoSource;
import com.yy.hiyo.game.service.i;
import com.yy.hiyo.proto.callback.k;
import com.yy.hiyo.proto.r;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.amongus.ReportEventReq;
import net.ihago.channel.srv.amongus.ReportEventRes;
import net.ihago.channel.srv.amongus.ReportSeatStatusReq;
import net.ihago.channel.srv.amongus.ReportSeatStatusRes;
import net.ihago.channel.srv.amongus.SeatReportType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class TeamUpService extends com.yy.hiyo.channel.service.a implements p1 {

    @NotNull
    public static final a h = null;
    private boolean d;

    @NotNull
    private String f;

    @NotNull
    private final j g;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends k<ReportSeatStatusRes> {
        final /* synthetic */ com.yy.appbase.callback.b<Boolean> g;

        b(com.yy.appbase.callback.b<Boolean> r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((ReportSeatStatusRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@NotNull String r5, int r6) {
            Intrinsics.checkNotNullParameter(r5, "reason");
            m.l("TeamUpService", "reportSeatStatus onError = " + r5, new Object[0]);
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

    public static final class c extends k<ReportEventRes> {
        c() {
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((ReportEventRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@NotNull String r3, int r4) {
            Intrinsics.checkNotNullParameter(r3, "reason");
            super.u(r3, r4);
            m.d("TeamUpService", "onError code: %d, reason: %s", new Object[]{Integer.valueOf(r4), r3});
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((ReportEventRes) r1, r2, r4);
        }

        public void x(@NotNull ReportEventRes r2, long r3, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r2, CrashHianalyticsData.MESSAGE);
            Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.MessageBody.MSG);
            super.w(r2, r3, r5);
            m.l("TeamUpService", "onResponse code:" + r3 + " msg:" + r5, new Object[0]);
        }
    }

    static {
        h = new a(null);
    }

    public TeamUpService(@NotNull final com.yy.hiyo.channel.base.service.j r2) {
        Intrinsics.checkNotNullParameter(r2, "channel");
        super(r2);
        this.f = "";
        this.g = kotlin.k.b(new TeamUpService$screenLiveService$2(r2));
    }

    private final TeamUpScreenLiveService Nh() {
        return (TeamUpScreenLiveService) this.g.getValue();
    }

    @Override // com.yy.hiyo.channel.base.service.p1
    public void A8(@NotNull String r3, @NotNull SeatReportType r4, long r5, int r7, @NotNull String r8, long r9, @Nullable com.yy.appbase.callback.b<Boolean> r11) {
        Intrinsics.checkNotNullParameter(r3, "cid");
        Intrinsics.checkNotNullParameter(r4, "reportType");
        Intrinsics.checkNotNullParameter(r8, "gid");
        r.o().H(new ReportSeatStatusReq.Builder().cid(r3).sequence(Long.valueOf(System.currentTimeMillis())).report_type(r4).ts(Long.valueOf(r5)).seat(Long.valueOf(r7)).gid(r8).last_stage_ts(Long.valueOf(r9)).session_id(this.f).build(), new b(r11));
    }

    @Override // com.yy.hiyo.channel.base.service.p1
    @NotNull
    public String G1() {
        return this.f;
    }

    @Override // com.yy.hiyo.channel.base.service.p1
    @NotNull
    public String Mc(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "base64Str");
        byte[] r6 = Base64.decode(r5, 0);     // Catch: IllegalArgumentException -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "base64Decode");     // Catch: IllegalArgumentException -> L5
        String r7 = URLDecoder.decode(new String(r6, kotlin.text.b.b), "UTF-8");     // Catch: IllegalArgumentException -> L5
        m.l("TeamUpService", "dataDeoder:" + r7, new Object[0]);     // Catch: IllegalArgumentException -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "{\n            val base64…     dataDeoder\n        }");     // Catch: IllegalArgumentException -> L5
        return r7;
    L5:
        e = move-exception;
        m.d("TeamUpService", "joinMLBB decode exception", new Object[0]);
        e.printStackTrace();
        return "";
    }

    @Override // com.yy.hiyo.channel.base.service.p1
    public boolean Pc() {
        String r0 = this.a.R2().yf().getPluginId();
        c2.a r1 = c2.b;
        Intrinsics.checkNotNullExpressionValue(r0, "gid");
        if (r1.a(r0) == false) goto L6;
        m.l("TeamUpService", "forceClosed float win:" + r0, new Object[0]);
        return false;
    L6:
        int r2 = Build.VERSION.SDK_INT;
        if (r2 >= 23) goto L11;
        m.l("TeamUpService", "Build.VERSION_CODES" + r2, new Object[0]);
        return false;
    L11:
        if (e.u(this.a.getContext()) == false) goto L15;
        m.l("TeamUpService", "hasFloatWinPermission", new Object[0]);
        return false;
    L15:
        return !d1.g("key_channel_game_has_show_float_win_per", false);
    }

    @Override // com.yy.hiyo.channel.base.service.p1
    @NotNull
    public String T2() {
        String r0 = this.a.R2().yf().getPluginId();
        c0 r1 = ServiceManagerProxy.d();
        String r2 = null;
        if (r1 == null) goto L7;
        i r3 = (i) r1.U(i.class);
        if (r3 == null) goto L7;
        GameInfo r4 = r3.getGameInfoByGid(r0);
    L8:
        if (r4 == null) goto L10;
        r2 = r4.getGamePkgName();
    L10:
        if (r2 != null) goto L13;
        return "";
    L13:
        return r2;
    L7:
        r4 = null;
        goto L8
    }

    @Override // com.yy.hiyo.channel.base.service.p1
    @NotNull
    public String Tb() {
        String r0 = this.a.R2().yf().getPluginId();
        c0 r1 = ServiceManagerProxy.d();
        String r2 = null;
        if (r1 == null) goto L7;
        i r3 = (i) r1.U(i.class);
        if (r3 == null) goto L7;
        GameInfo r4 = r3.getGameInfoByIdWithType(r0, GameInfoSource.IN_VOICE_ROOM);
    L8:
        if (r4 == null) goto L10;
        r2 = r4.getGname();
    L10:
        if (r2 != null) goto L13;
        return "";
    L13:
        return r2;
    L7:
        r4 = null;
        goto L8
    }

    @Override // com.yy.hiyo.channel.base.service.p1
    public boolean Wc() {
        String r0 = this.a.R2().yf().getPluginId();
        c0 r1 = ServiceManagerProxy.d();
        if (r1 == null) goto L7;
        i r2 = (i) r1.U(i.class);
        if (r2 == null) goto L7;
        GameInfo r3 = r2.getGameInfoByIdWithType(r0, GameInfoSource.IN_VOICE_ROOM);
    L8:
        if (r3 != null) goto L12;
        return false;
    L12:
        return r3.getIsOutterGame();
    L7:
        r3 = null;
        goto L8
    }

    @Override // com.yy.hiyo.channel.base.service.p1
    @NotNull
    public o1 Wd() {
        return Nh();
    }

    @Override // com.yy.hiyo.channel.base.service.p1
    public boolean X() {
        String r0 = this.a.R2().yf().getPluginId();
        if (this.d == false) goto L7;
        c2.a r1 = c2.b;
        Intrinsics.checkNotNullExpressionValue(r0, "gid");
        if (r1.a(r0) == true) goto L7;
        return true;
    L7:
        return false;
    }

    @Override // com.yy.hiyo.channel.base.service.p1
    public boolean X8() {
        String r0 = this.a.R2().yf().getPluginId();
        a2.a r1 = a2.b;
        Intrinsics.checkNotNullExpressionValue(r0, "gid");
        return r1.a(r0);
    }

    @Override // com.yy.hiyo.channel.base.service.p1
    @NotNull
    public List<String> b1() {
        String r0 = this.a.R2().yf().getPluginId();
        c0 r1 = ServiceManagerProxy.d();
        if (r1 == null) goto L7;
        i r2 = (i) r1.U(i.class);
        if (r2 == null) goto L7;
        GameInfo r3 = r2.getGameInfoByGid(r0);
    L8:
        ArrayList r4 = new ArrayList();
        if (r3 == null) goto L16;
        List<String> r5 = r3.getGamePkgNames();
        if (r5 == null) goto L16;
        Iterator<T> r6 = r5.iterator();
    L14:
        if (r6.hasNext() == false) goto L16;
        String r7 = (String) r6.next();
        Intrinsics.checkNotNullExpressionValue(r7, "it");
        r4.add(r7);
    L16:
        return r4;
    L7:
        r3 = null;
        goto L8
    }

    @Override // com.yy.hiyo.channel.base.service.p1
    public void c1(@NotNull TeamUpInfoBean r8) {
        Intrinsics.checkNotNullParameter(r8, "info");
        m.l("TeamUpService", "sendInviteTeamUpMsg", new Object[0]);
        BaseImMsg r9 = ((com.yy.hiyo.channel.cbase.publicscreen.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class)).i8().I(this.a.e(), this.a.t3().d4(), com.yy.appbase.account.b.n(), r8);
        this.a.u3().Sd(r9);
    }

    @Override // com.yy.hiyo.channel.base.service.p1
    public boolean c4() {
        ChannelDetailInfo r0 = this.a.x().a1();
        if (r0 == null) goto L9;
        ChannelExtInfo r1 = r0.extInfo;
        if (r1 == null) goto L9;
        Map<String, String> r2 = r1.transEnterInfo;
        if (r2 == null) goto L9;
        String r3 = r2.get("net.ihago.channel.srv.mgr:teamuphall");
    L11:
        return Intrinsics.c(r3, "1");
    L9:
        r3 = null;
        goto L11
    }

    @Override // com.yy.hiyo.channel.base.service.p1
    @NotNull
    public String d3() {
        String r0 = URLEncoder.encode("room_id=" + this.a.e() + "&user_id=" + com.yy.appbase.account.b.n(), "UTF-8");
        Intrinsics.checkNotNullExpressionValue(r0, "dataEncoder");
        byte[] r1 = r0.getBytes(kotlin.text.b.b);
        Intrinsics.checkNotNullExpressionValue(r1, "this as java.lang.String).getBytes(charset)");
        String r2 = "mobilelegends://appinvites/hago/" + Base64.encodeToString(r1, 0);
        m.l("TeamUpService", "getMLBBDeepLink:" + r2, new Object[0]);
        return r2;
    }

    @Override // com.yy.hiyo.channel.base.service.p1
    public void gc(long r4) {
        m.l("TeamUpService", "startGameReport", new Object[0]);
        String r0 = this.a.R2().yf().getPluginId();
        ReportEventReq r5 = new ReportEventReq.Builder().gid(r0).cid(this.a.e()).event_type(1).seat(Long.valueOf(r4)).build();
        r.o().H(r5, new c());
    }

    @Override // com.yy.hiyo.channel.base.service.p1
    public void j6(boolean r1) {
        this.d = r1;
    }

    @Override // com.yy.hiyo.channel.base.service.p1
    @Nullable
    public GameInfo l() {
        String r0 = this.a.R2().yf().getPluginId();
        c0 r1 = ServiceManagerProxy.d();
        if (r1 == null) goto L7;
        i r2 = (i) r1.U(i.class);
        if (r2 == null) goto L7;
        return r2.getGameInfoByIdWithType(r0, GameInfoSource.IN_VOICE_ROOM);
    L7:
        return null;
    }

    @Override // com.yy.hiyo.channel.base.service.p1
    public void m3() {
        if (ChannelDefine.b(this.a.R2().yf().mode) == false) goto L14;
        EnterParam r0 = this.a.v();
        if (r0 == null) goto L7;
        int r1 = r0.entry;
    L9:
        if (r1 != EnterParam.e.t) goto L15;
        EnterParam r2 = this.a.v();
        Boolean r3 = Boolean.FALSE;
        Object r4 = r2.getExtra("need_handle_back", r3);
        Intrinsics.checkNotNullExpressionValue(r4, "channel.enterParam.getEx…_NEED_HANDLE_BACK, false)");
        if (((Boolean) r4).booleanValue() == false) goto L16;
        y1.b.b();
        this.a.v().setExtra("need_handle_back", r3);
        return;
    L16:
        return;
    L15:
        return;
    L7:
        r1 = 0;
        goto L9
    }

    @Override // com.yy.hiyo.channel.base.service.p1
    public void nd() {
        StringBuilder r0 = new StringBuilder();
        r0.append(com.yy.appbase.account.b.n());
        r0.append(SystemClock.uptimeMillis());
        this.f = r0.toString();
    }

    @Override // com.yy.hiyo.channel.service.a, com.yy.hiyo.channel.base.service.pluginservice.a, com.yy.hiyo.channel.base.service.f
    public void onDestroy() {
        super.onDestroy();
        this.d = false;
        this.f = "";
        Nh().k();
    }

    @Override // com.yy.hiyo.channel.base.service.p1
    public boolean u9() {
        int r0 = Build.VERSION.SDK_INT;
        if (r0 >= 23) goto L7;
        m.l("TeamUpService", "Build.VERSION_CODES" + r0, new Object[0]);
        return true;
    L7:
        if (e.u(this.a.getContext()) == false) goto L10;
        m.l("TeamUpService", "hasFloatWinPermission", new Object[0]);
        return true;
    L10:
        return false;
    }

    @Override // com.yy.hiyo.channel.base.service.p1
    public void x3() {
        d1.u("key_channel_game_has_show_float_win_per", true);
    }

    @Override // com.yy.hiyo.channel.service.a
    public void xh() {
        super.xh();
        Nh().p();
    }
}
