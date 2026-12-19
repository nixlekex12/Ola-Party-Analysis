package com.yy.hiyo.channel.component.setting.report;

import android.content.Context;
import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.http.BaseResponseBean;
import com.yy.appbase.http.CommonHttpHeader;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.g0;
import com.yy.appbase.service.i0;
import com.yy.appbase.ui.dialog.e0;
import com.yy.appbase.ui.dialog.n0;
import com.yy.appbase.ui.dialog.x;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.q2;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.DontProguardClass;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelDynamicInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.ReportParamBean;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.channel.base.service.h1;
import com.yy.hiyo.channel.base.service.v0;
import com.yy.hiyo.channel.cbase.channelhiido.RoomTrack;
import com.yy.hiyo.channel.cbase.publicscreen.msg.ImageMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.PureTextMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.VideoMsg;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.inform.srv.mgr.ReportReq;
import net.ihago.inform.srv.mgr.ReportRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class ChannelReportManager {

    @NotNull
    public static final a b = null;

    @NotNull
    private final com.yy.hiyo.channel.base.service.j a;

    @DontProguardClass
    private final class MsgBean {

        @SerializedName(RemoteMessageConst.Notification.CONTENT)
        @Nullable
        private String mContent;

        @SerializedName("msgid")
        @Nullable
        private String msgId;

        @SerializedName(CrashHianalyticsData.TIME)
        private long sendTime;
        final /* synthetic */ ChannelReportManager this$0;

        public MsgBean(ChannelReportManager r1) {
            this.this$0 = r1;
        }

        @Nullable
        public final String getMContent() {
            return this.mContent;
        }

        @Nullable
        public final String getMsgId() {
            return this.msgId;
        }

        public final long getSendTime() {
            return this.sendTime;
        }

        public final void setMContent(@Nullable String r1) {
            this.mContent = r1;
        }

        public final void setMsgId(@Nullable String r1) {
            this.msgId = r1;
        }

        public final void setSendTime(long r1) {
            this.sendTime = r1;
        }
    }

    @DontProguardClass
    private final class ReportData {

        @SerializedName("session_id")
        @Nullable
        private String sessionId;
        final /* synthetic */ ChannelReportManager this$0;

        public ReportData(ChannelReportManager r1) {
            this.this$0 = r1;
        }

        @Nullable
        public final String getSessionId() {
            return this.sessionId;
        }

        public final void setSessionId(@Nullable String r1) {
            this.sessionId = r1;
        }
    }

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    private final class b {

        @NotNull
        private String a;
        private long b;

        @Nullable
        private String c;

        @Nullable
        private c d;

        @Nullable
        private c e;

        @NotNull
        private List<String> f;

        @NotNull
        private List<String> g;

        @NotNull
        private List<String> h;

        @NotNull
        private List<String> i;
        private int j;

        @Nullable
        private long[] k;
        private int l;
        private boolean m;
        private long n;
        private long o;

        @NotNull
        private String p;
        private int q;
        final /* synthetic */ ChannelReportManager r;

        public b(ChannelReportManager r3) {
            this.r = r3;
            this.a = "";
            this.f = new ArrayList();
            this.g = new ArrayList();
            this.h = new ArrayList();
            this.i = new ArrayList();
            this.o = -1;
            this.p = "";
        }

        public final void A(long r1) {
            this.b = r1;
        }

        public final void B(@Nullable long[] r1) {
            this.k = r1;
        }

        public final void C(int r1) {
            this.q = r1;
        }

        public final void D(int r1) {
            this.j = r1;
        }

        public final void E(int r1) {
            this.l = r1;
        }

        public final long a() {
            return this.n;
        }

        @NotNull
        public final String b() {
            return this.p;
        }

        @NotNull
        public final List<String> c() {
            return this.h;
        }

        @NotNull
        public final List<String> d() {
            return this.g;
        }

        @NotNull
        public final List<String> e() {
            return this.f;
        }

        @Nullable
        public final c f() {
            return this.e;
        }

        @NotNull
        public final List<String> g() {
            return this.i;
        }

        @Nullable
        public final c h() {
            return this.d;
        }

        public final long i() {
            return this.o;
        }

        @NotNull
        public final String j() {
            return this.a;
        }

        @Nullable
        public final String k() {
            return this.c;
        }

        public final long l() {
            return this.b;
        }

        @Nullable
        public final long[] m() {
            return this.k;
        }

        public final int n() {
            return this.q;
        }

        public final int o() {
            return this.j;
        }

        public final int p() {
            return this.l;
        }

        public final boolean q() {
            return this.m;
        }

        public final void r(boolean r1) {
            this.m = r1;
        }

        public final void s(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.p = r2;
        }

        public final void t(@NotNull List<String> r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.g = r2;
        }

        public final void u(@NotNull List<String> r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.f = r2;
        }

        public final void v(@Nullable c r1) {
            this.e = r1;
        }

        public final void w(@Nullable c r1) {
            this.d = r1;
        }

        public final void x(long r1) {
            this.o = r1;
        }

        public final void y(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.a = r2;
        }

        public final void z(@Nullable String r1) {
            this.c = r1;
        }
    }

    public static final class c {
        private final long a;

        @NotNull
        private final String b;

        @NotNull
        private final String c;

        public c(long r2, @NotNull String r4, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r4, "nickName");
            Intrinsics.checkNotNullParameter(r5, "avatarUrl");
            this.a = r2;
            this.b = r4;
            this.c = r5;
        }

        @NotNull
        public final String a() {
            return this.c;
        }

        @NotNull
        public final String b() {
            return this.b;
        }

        public final long c() {
            return this.a;
        }

        public boolean equals(@Nullable Object r8) {
            if (this != r8) goto L6;
            return true;
        L6:
            if ((r8 instanceof c) == true) goto L8;
            return false;
        L8:
            c r9 = (c) r8;
            if (this.a == r9.a) goto L12;
            return false;
        L12:
            if (Intrinsics.c(this.b, r9.b) == true) goto L15;
            return false;
        L15:
            if (Intrinsics.c(this.c, r9.c) == true) goto L17;
            return false;
        L17:
            return true;
        }

        public int hashCode() {
            return (((androidx.privacysandbox.ads.adservices.adselection.b.a(this.a) * 31) + this.b.hashCode()) * 31) + this.c.hashCode();
        }

        @NotNull
        public String toString() {
            return "ReportUserInfo(uid=" + this.a + ", nickName=" + this.b + ", avatarUrl=" + this.c + ')';
        }
    }

    public static final class d implements com.yy.hiyo.report.base.b {
        final /* synthetic */ ChannelReportManager a;
        final /* synthetic */ b b;
        final /* synthetic */ com.yy.framework.core.ui.dialog.frame.h c;
        final /* synthetic */ Context d;

        d(ChannelReportManager r1, b r2, com.yy.framework.core.ui.dialog.frame.h r3, Context r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // com.yy.hiyo.report.base.b
        public void a(@Nullable String r3, int r4) {
            com.yy.base.logger.m.l("ChannelReportManager", "send report error, errorType:%s, error:%s", new Object[]{Integer.valueOf(r4), r3});
            ToastUtils.m(this.d, R.string.network_error, 0);
        }

        @Override // com.yy.hiyo.report.base.b
        public void b(@Nullable com.yy.hiyo.report.base.j r3) {
            ChannelReportManager.o(this.a, this.b, this.c);
        }
    }

    public static final class e implements com.yy.hiyo.report.base.c {
        final /* synthetic */ Context a;
        final /* synthetic */ ChannelReportManager b;
        final /* synthetic */ com.yy.framework.core.ui.dialog.frame.h c;
        final /* synthetic */ b d;
        final /* synthetic */ com.yy.hiyo.report.base.e e;

        e(Context r1, ChannelReportManager r2, com.yy.framework.core.ui.dialog.frame.h r3, b r4, com.yy.hiyo.report.base.e r5) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.e = r5;
        }

        @Override // com.yy.hiyo.report.base.c
        public void a(int r3, @NotNull Exception r4) {
            Intrinsics.checkNotNullParameter(r4, "e");
            com.yy.base.logger.m.l("ChannelReportManager", "send report error, errorType:%s, error:%s", new Object[]{Integer.valueOf(r3), r4.toString()});
            ToastUtils.m(this.a, R.string.network_error, 0);
        }

        @Override // com.yy.hiyo.report.base.c
        public void onSuccess(@NotNull String r8) {
            Intrinsics.checkNotNullParameter(r8, "response");
            ChannelReportManager.n(this.b, this.a, this.c, r8, this.d, this.e);
        }
    }

    public static final class f extends com.google.gson.reflect.a<BaseResponseBean<com.yy.hiyo.report.base.j>> {
        f() {
        }
    }

    public static final class g extends com.yy.hiyo.proto.callback.k<ReportRes> {
        final /* synthetic */ ChannelReportManager g;
        final /* synthetic */ b h;
        final /* synthetic */ com.yy.framework.core.ui.dialog.frame.h i;

        g(ChannelReportManager r1, b r2, com.yy.framework.core.ui.dialog.frame.h r3) {
            this.g = r1;
            this.h = r2;
            this.i = r3;
            super("reportHuaweiLive");
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((ReportRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r2, int r3) {
            super.u(r2, r3);
            ToastUtils.m(com.yy.base.g.b, R.string.network_error, 0);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((ReportRes) r1, r2, r4);
        }

        public void x(@NotNull ReportRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, "res");
            super.w(r2, r3, r5);
            if (q(r3) == false) goto L5;
            ChannelReportManager.o(this.g, this.h, this.i);
            return;
        L5:
            ToastUtils.m(com.yy.base.g.b, R.string.network_error, 0);
        }
    }

    public static final class h implements x {
        final /* synthetic */ ChannelReportManager a;
        final /* synthetic */ String b;

        h(ChannelReportManager r1, String r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.ui.dialog.x
        public void a() {
            this.a.p(this.b);
        }

        @Override // com.yy.appbase.ui.dialog.x
        public void cancel() {
        }
    }

    public static final class i implements n0.i {
        final /* synthetic */ com.yy.framework.core.ui.dialog.frame.h a;
        final /* synthetic */ b b;

        i(com.yy.framework.core.ui.dialog.frame.h r1, b r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.ui.dialog.n0.i
        public void a() {
            RoomTrack.INSTANCE.reportPopBlankClick(this.b.j());
        }

        @Override // com.yy.appbase.ui.dialog.n0.i
        public void b() {
            com.yy.framework.core.ui.dialog.frame.h r0 = this.a;
            if (r0 == null) goto L5;
            r0.a();
        L5:
            c0 r1 = ServiceManagerProxy.d();
            if (r1 == null) goto L11;
            i0 r2 = (i0) r1.U(i0.class);
            if (r2 == null) goto L12;
            r2.nO(UriProvider.p1());
            return;
        L12:
            return;
        }
    }

    static {
        b = new a(null);
    }

    public ChannelReportManager(@NotNull com.yy.hiyo.channel.base.service.j r2) {
        Intrinsics.checkNotNullParameter(r2, "channelService");
        this.a = r2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final void A(com.yy.hiyo.report.base.e r1, Ref$ObjectRef r2) {
        Intrinsics.checkNotNullParameter(r2, "$parseData");
        com.yy.hiyo.report.base.j r3 = (com.yy.hiyo.report.base.j) ((BaseResponseBean) r2.element).data;
        if (r3 == null) goto L6;
        String r4 = r3.a();
        if (r4 == null) goto L6;
    L7:
        r1.a(r4);
        return;
    L6:
        r4 = "";
        goto L7
    }

    private static final void B(Context r2) {
        Intrinsics.checkNotNullParameter(r2, "$context");
        ToastUtils.m(r2, R.string.network_error, 0);
    }

    private final boolean C(b r2) {
        if (r2.o() != 400) goto L5;
        return true;
    L5:
        return false;
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [T, com.yy.hiyo.report.base.j] */
    private final BaseResponseBean<com.yy.hiyo.report.base.j> D(JSONObject r11) {
        BaseResponseBean<com.yy.hiyo.report.base.j> r0 = new BaseResponseBean();
        int r1 = r11.optInt("code");
        String r2 = r11.optString(CrashHianalyticsData.MESSAGE);
        r0.code = r1;
        r0.message = r2;
        JSONObject r12 = r11.optJSONObject(RemoteMessageConst.DATA);
        if (r12 == null) goto L8;
        ?? r3 = new com.yy.hiyo.report.base.j();
        String r4 = r12.optString("session_id");
        JSONObject r13 = r12.optJSONObject("tips");
        if (r13 == null) goto L7;
        com.yy.hiyo.report.base.k r5 = new com.yy.hiyo.report.base.k();
        String r6 = r13.optString("title");
        String r7 = r13.optString(RemoteMessageConst.Notification.CONTENT);
        String r8 = r13.optString("rules_url");
        String r14 = r13.optString("rules_txt");
        Intrinsics.checkNotNullExpressionValue(r6, "title");
        r5.h(r6);
        Intrinsics.checkNotNullExpressionValue(r7, RemoteMessageConst.Notification.CONTENT);
        r5.e(r7);
        Intrinsics.checkNotNullExpressionValue(r8, "rulesUrl");
        r5.g(r8);
        Intrinsics.checkNotNullExpressionValue(r14, "rulesTxt");
        r5.f(r14);
        r3.d(r5);
    L7:
        Intrinsics.checkNotNullExpressionValue(r4, "sessionId");
        r3.c(r4);
        r0.data = r3;
    L8:
        return r0;
    }

    public static /* synthetic */ void F(ChannelReportManager r13, Context r14, com.yy.framework.core.ui.dialog.frame.h r15, int r16, long r17, ChannelInfo r19, String r20, long r21, int r23, int r24, Object r25) {
        if ((r24 & 32) == 0) goto L5;
        String r9 = "";
    L7:
        if ((r24 & 64) == 0) goto L9;
        long r10 = 0;
    L11:
        if ((r24 & TJ.FLAG_FORCESSE3) == 0) goto L13;
        int r12 = 0;
    L14:
        r13.E(r14, r15, r16, r17, r19, r9, r10, r12);
        return;
    L13:
        r12 = r23;
        goto L14
    L9:
        r10 = r21;
        goto L11
    L5:
        r9 = r20;
        goto L7
    }

    private static final void G(ChannelReportManager r2, b r3, ChannelInfo r4, long r5, Context r7, com.yy.framework.core.ui.dialog.frame.h r8, Ref$ObjectRef r9, String r10, long r11, int r13, List r14) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "$reportParamData");
        Intrinsics.checkNotNullParameter(r4, "$channelInfo");
        Intrinsics.checkNotNullParameter(r7, "$context");
        Intrinsics.checkNotNullParameter(r9, "$callback");
        if (r14 == null) goto L42;
        Collections.sort(r14, new BaseImMsg.a());
        Iterator r12 = r14.iterator();
    L6:
        if (r12.hasNext() == false) goto L20;
        BaseImMsg r15 = (BaseImMsg) r12.next();
        if ((r15 instanceof PureTextMsg) == true) goto L9;
        if ((r15 instanceof ImageMsg) == true) goto L15;
        if ((r15 instanceof VideoMsg) == false) goto L6;
        MsgBean r16 = new MsgBean(r2);
        r16.setMsgId(r15.getMsgId());
        VideoMsg r17 = (VideoMsg) r15;
        r16.setMContent(r17.getVideoUrl());
        r16.setSendTime(r17.getTs());
        List<String> r18 = r3.g();
    L16:
        String r19 = com.yy.base.utils.json.a.o(r16);
        Intrinsics.checkNotNullExpressionValue(r19, "toJson(msgBean)");
        r18.add(r19);
        goto L6
    L15:
        r16 = new MsgBean(r2);
        r16.setMsgId(r15.getMsgId());
        ImageMsg r110 = (ImageMsg) r15;
        r16.setMContent(r110.getImageUrl());
        r16.setSendTime(r110.getTs());
        r18 = r3.d();
        goto L16
    L9:
        r16 = new MsgBean(r2);
        r16.setMsgId(r15.getMsgId());
        PureTextMsg r111 = (PureTextMsg) r15;
        String r112 = r111.getOriginalContent();
        if (r112 != null) goto L12;
        r112 = "";
    L12:
        r16.setMContent(r112);
        r16.setSendTime(r111.getTs());
        r18 = r3.e();
        goto L16
    L20:
        String r6 = r4.getChannelId();
        Intrinsics.checkNotNullExpressionValue(r6, "channelInfo.channelId");
        List<String> r20 = r2.u(r6, r5);
        if (r20 != null) goto L23;
    L26:
        boolean r21 = true;
    L27:
        if (r21 == true) goto L32;
        Iterator<T> r22 = r20.iterator();
    L30:
        if (r22.hasNext() == false) goto L32;
        String r23 = (String) r22.next();
        MsgBean r113 = new MsgBean(r2);
        r113.setMContent(r23);
        List<String> r24 = r3.e();
        String r114 = com.yy.base.utils.json.a.o(r113);
        Intrinsics.checkNotNullExpressionValue(r114, "toJson(msgBean)");
        r24.add(r114);
    L32:
        com.yy.base.logger.m.l("ChannelReportManager", "fetchChannelHistoryMsg, textMsg: " + r3.e() + " imgMsg: " + r3.d(), new Object[0]);
        r2.v(r7, r3, r8, (com.yy.hiyo.report.base.e) r9.element);
        return;
    L23:
        if (r20.isEmpty() == true) goto L26;
        r21 = false;
        goto L27
    }

    private final void N(b r5, String r6, String r7, com.yy.framework.core.ui.dialog.frame.h r8) {
        ReportReq.Builder r9 = new ReportReq.Builder().report_type(Integer.valueOf(r5.o())).cid(r5.j());
        c r10 = r5.h();
        if (r10 == null) goto L5;
        long r0 = r10.c();
    L6:
        ReportReq.Builder r11 = r9.t_uid(Long.valueOf(r0));
        if (r5.o() != 52) goto L10;
        r11.texts(r.p(new String[]{r5.k(), r5.b()}));
    L12:
        r11.report_t = System.currentTimeMillis() / ((long) 1000);
        r11.token = CommonHttpHeader.getAuthToken();
        Intrinsics.checkNotNullExpressionValue(r11, "builder");
        com.yy.hiyo.report.base.l.b(r11);
        com.yy.hiyo.proto.r.o().M(r11.build(), new g(this, r5, r8));
        return;
    L10:
        if (r5.o() != 54) goto L12;
        r11.imgs(r5.d());
        goto L12
    L5:
        r0 = 0;
        goto L6
    }

    private final void P(b r4, String r5, String r6, com.yy.framework.core.ui.dialog.frame.h r7, final com.yy.hiyo.report.base.c r8) {
        if (r4.o() != 52) goto L5;
    L29:
        com.yy.base.logger.m.l("ChannelReportManager", "start huawei report", new Object[0]);
        N(r4, r5, r6, r7);
        return;
    L5:
        if (r4.o() == 54) goto L29;
        final ReportParamBean r9 = new ReportParamBean();
        r9.type = r4.o();
        c r0 = r4.h();
        if (r0 == null) goto L10;
        long r1 = r0.c();
    L11:
        r9.reportedUid = r1;
        c r2 = r4.h();
        String r3 = null;
        if (r2 == null) goto L14;
        String r10 = r2.b();
    L15:
        r9.reportedUserName = r10;
        c r11 = r4.h();
        if (r11 == null) goto L18;
        String r12 = r11.a();
    L19:
        r9.reportedAvatarUrl = r12;
        c r13 = r4.f();
        if (r13 == null) goto L22;
        r3 = r13.b();
    L22:
        r9.reportUserName = r3;
        r9.reportTexts = r4.e();
        r9.roomId = r4.j();
        r9.roomOwnerUid = r4.l();
        r9.roomName = r4.k();
        r9.roomUids = r4.m();
        r9.ip = r6;
        r9.mac = r5;
        r9.reportPictures = r4.d();
        r9.reportAudios = r4.c();
        r9.reportVideos = r4.g();
        r9.isPK = r4.q();
        r9.notifyUid = r4.a();
        r9.source = r4.n();
        if (r4.i() != (-1)) goto L25;
    L27:
        r9.makeSign();
        u.q(new com.yy.hiyo.channel.component.setting.report.i(r9, r8));
        return;
    L25:
        if (r4.o() != 17) goto L27;
        r9.robotUid = String.valueOf(r4.i());
        goto L27
    L18:
        r12 = null;
        goto L19
    L14:
        r10 = null;
        goto L15
    L10:
        r1 = 0;
        goto L11
    }

    private static final void Q(ReportParamBean r2, com.yy.hiyo.report.base.c r3) {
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

    private final void R(long r3, int r5) {
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L8;
        com.yy.hiyo.report.base.d r1 = (com.yy.hiyo.report.base.d) r0.U(com.yy.hiyo.report.base.d.class);
        if (r1 == null) goto L9;
        r1.SB(r3, r5);
        return;
    L9:
        return;
    }

    private final void S(long r3, int r5) {
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L8;
        com.yy.hiyo.report.base.d r1 = (com.yy.hiyo.report.base.d) r0.U(com.yy.hiyo.report.base.d.class);
        if (r1 == null) goto L9;
        r1.fz(r3, r5);
        return;
    L9:
        return;
    }

    private static final void U(com.yy.framework.core.ui.dialog.frame.h r1, ChannelReportManager r2, Context r3) {
        Intrinsics.checkNotNullParameter(r1, "$dialogLinkManager");
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "$context");
        r1.a();
        String r4 = r2.a.e();
        Intrinsics.checkNotNullExpressionValue(r4, "channelService.channelId");
        r2.W(r3, r4);
    }

    private static final void V(com.yy.framework.core.ui.dialog.frame.h r1, ChannelReportManager r2, Context r3, ChannelInfo r4, int r5, boolean r6, boolean r7, boolean r8) {
        Intrinsics.checkNotNullParameter(r1, "$dialogLinkManager");
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "$context");
        Intrinsics.checkNotNullParameter(r4, "$channelInfo");
        r1.a();
        r2.X(r3, r4, r5, r6, r7, r8);
    }

    public static /* synthetic */ void Y(ChannelReportManager r7, Context r8, ChannelInfo r9, int r10, boolean r11, boolean r12, boolean r13, int r14, Object r15) {
        if ((r14 & 32) == 0) goto L5;
        boolean r6 = false;
    L6:
        r7.X(r8, r9, r10, r11, r12, r6);
        return;
    L5:
        r6 = r13;
        goto L6
    }

    private final void Z(final b r2, final com.yy.framework.core.ui.dialog.frame.h r3) {
        u.W(new com.yy.hiyo.channel.component.setting.report.h(r2, r3, this));
    }

    public static /* synthetic */ void a(ChannelReportManager r0, b r1, ChannelInfo r2, long r3, Context r5, com.yy.framework.core.ui.dialog.frame.h r6, Ref$ObjectRef r7, String r8, long r9, int r11, List r12) {
        G(r0, r1, r2, r3, r5, r6, r7, r8, r9, r11, r12);
    }

    private static final void a0(final b r4, com.yy.framework.core.ui.dialog.frame.h r5, final ChannelReportManager r6) {
        Intrinsics.checkNotNullParameter(r4, "$param");
        Intrinsics.checkNotNullParameter(r6, "this$0");
        n0 r0 = new n0(R.drawable.img_im_report_success);
        if (r4.o() != 10) goto L5;
    L8:
        RoomTrack.INSTANCE.reportPopShow(r4.j());
        r0.k(1);
        r0.j(new com.yy.hiyo.channel.component.setting.report.c(r4, r6));
    L9:
        r0.l(new i(r5, r4));
        Intrinsics.e(r5);
        r5.y(r0);
        r0.m(x0.k(R.string.btn_block_channel));
        com.yy.appbase.unifyconfig.config.a r7 = UnifyConfig.INSTANCE.getConfigData(BssCode.COMMON_CONFIG);
        if ((r7 instanceof q2) == true) goto L12;
        return;
    L12:
        if (r4.p() != 1) goto L20;
        q2 r8 = (q2) r7;
        if (r8.a() != null) goto L16;
        return;
    L16:
        if (r8.a().r == false) goto L22;
        r0.n();
        return;
    L22:
        return;
    L20:
        return;
    L5:
        if (r4.o() == 13) goto L8;
        if (r4.o() != 14) goto L9;
        goto L8
    }

    public static /* synthetic */ void b(com.yy.framework.core.ui.dialog.frame.h r0, ChannelReportManager r1, Context r2, ChannelInfo r3, int r4, boolean r5, boolean r6, boolean r7) {
        V(r0, r1, r2, r3, r4, r5, r6, r7);
    }

    private static final void b0(b r1, ChannelReportManager r2, int r3) {
        Intrinsics.checkNotNullParameter(r1, "$param");
        Intrinsics.checkNotNullParameter(r2, "this$0");
        RoomTrack.INSTANCE.reportPopBlockClick(r1.j());
        r2.p(r1.j());
    }

    public static /* synthetic */ void c(com.yy.hiyo.report.base.e r0, Ref$ObjectRef r1) {
        A(r0, r1);
    }

    public static /* synthetic */ void d(String r0, ChannelReportManager r1, com.yy.hiyo.report.base.e r2, b r3, com.yy.framework.core.ui.dialog.frame.h r4, Context r5) {
        y(r0, r1, r2, r3, r4, r5);
    }

    private static final void d0(com.yy.framework.core.ui.dialog.frame.h r2, long r3, final Context r5) {
        Intrinsics.checkNotNullParameter(r2, "$dialogLinkManager");
        Intrinsics.checkNotNullParameter(r5, "$context");
        r2.a();
        c0 r4 = ServiceManagerProxy.d();
        if (r4 == null) goto L8;
        com.yy.hiyo.relation.base.a r6 = (com.yy.hiyo.relation.base.a) r4.U(com.yy.hiyo.relation.base.a.class);
        if (r6 == null) goto L9;
        r6.l3(r3, new ChannelReportManager$showUserReportAndBlock$blockItem$1$1(r5), new ChannelReportManager$showUserReportAndBlock$blockItem$1$2(r5));
        return;
    L9:
        return;
    }

    public static /* synthetic */ void e(com.yy.framework.core.ui.dialog.frame.h r0, ChannelReportManager r1, Context r2, long r3, ChannelInfo r5, String r6, long r7) {
        e0(r0, r1, r2, r3, r5, r6, r7);
    }

    private static final void e0(com.yy.framework.core.ui.dialog.frame.h r1, ChannelReportManager r2, Context r3, long r4, ChannelInfo r6, String r7, long r8) {
        Intrinsics.checkNotNullParameter(r1, "$dialogLinkManager");
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "$context");
        Intrinsics.checkNotNullParameter(r6, "$channelInfo");
        Intrinsics.checkNotNullParameter(r7, "$otherRoomId");
        r1.a();
        r2.f0(r3, r4, r6, r7, r8);
    }

    public static /* synthetic */ void f(b r0, com.yy.framework.core.ui.dialog.frame.h r1, ChannelReportManager r2) {
        a0(r0, r1, r2);
    }

    public static /* synthetic */ void g(ReportParamBean r0, com.yy.hiyo.report.base.c r1) {
        Q(r0, r1);
    }

    private final b g0(int r2, long r3, String r5, long r6, String r8, String r9, int r10) {
        b r0 = new b(this);
        r0.y(r5);
        r0.A(r6);
        r0.z(r8);
        r0.D(r2);
        r0.s(r9);
        r0.C(r10);
        com.yy.appbase.kvomodule.d r4 = com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class);
        Intrinsics.e(r4);
        UserInfoKS r7 = ((com.yy.appbase.kvomodule.module.c) r4).p(r3, null);
        String r11 = r7.nick;
        Intrinsics.checkNotNullExpressionValue(r11, "reportedUserInfo.nick");
        String r12 = r7.avatar;
        Intrinsics.checkNotNullExpressionValue(r12, "reportedUserInfo.avatar");
        r0.w(new c(r3, r11, r12));
        UserInfoKS r13 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(com.yy.appbase.account.b.n());
        Intrinsics.checkNotNullExpressionValue(r13, "getService(\n            …il.getUid()\n            )");
        long r14 = r13.uid;
        String r15 = r13.nick;
        Intrinsics.checkNotNullExpressionValue(r15, "reportUserInfo.nick");
        String r16 = r13.avatar;
        Intrinsics.checkNotNullExpressionValue(r16, "reportUserInfo.avatar");
        r0.v(new c(r14, r15, r16));
        return r0;
    }

    public static /* synthetic */ void h(com.yy.framework.core.ui.dialog.frame.h r0, long r1, Context r3) {
        d0(r0, r1, r3);
    }

    static /* synthetic */ b h0(ChannelReportManager r11, int r12, long r13, String r15, long r16, String r18, String r19, int r20, int r21, Object r22) {
        if ((r21 & 32) == 0) goto L5;
        String r9 = "";
    L7:
        if ((r21 & 64) == 0) goto L9;
        int r10 = 0;
    L11:
        return r11.g0(r12, r13, r15, r16, r18, r9, r10);
    L9:
        r10 = r20;
        goto L11
    L5:
        r9 = r19;
        goto L7
    }

    public static /* synthetic */ void i(com.yy.framework.core.ui.dialog.frame.h r0, ChannelReportManager r1, Context r2) {
        U(r0, r1, r2);
    }

    public static /* synthetic */ void j(com.yy.framework.core.ui.dialog.frame.h r0, int r1, long r2, ChannelReportManager r4, Context r5, ChannelInfo r6, String r7, long r8) {
        s(r0, r1, r2, r4, r5, r6, r7, r8);
    }

    public static /* synthetic */ void k(Context r0) {
        B(r0);
    }

    public static /* synthetic */ void l(Context r0) {
        z(r0);
    }

    public static /* synthetic */ void m(b r0, ChannelReportManager r1, int r2) {
        b0(r0, r1, r2);
    }

    public static final /* synthetic */ void n(ChannelReportManager r0, Context r1, com.yy.framework.core.ui.dialog.frame.h r2, String r3, b r4, com.yy.hiyo.report.base.e r5) {
        r0.x(r1, r2, r3, r4, r5);
    }

    public static final /* synthetic */ void o(ChannelReportManager r0, b r1, com.yy.framework.core.ui.dialog.frame.h r2) {
        r0.Z(r1, r2);
    }

    private final com.yy.framework.core.ui.dialog.popmenu.a q(final Context r14, final com.yy.framework.core.ui.dialog.frame.h r15, String r16, final int r17, final long r18, final ChannelInfo r20, final String r21, final long r22) {
        return new com.yy.framework.core.ui.dialog.popmenu.a(r16, new com.yy.hiyo.channel.component.setting.report.b(r15, r17, r18, this, r14, r20, r21, r22));
    }

    static /* synthetic */ com.yy.framework.core.ui.dialog.popmenu.a r(ChannelReportManager r13, Context r14, com.yy.framework.core.ui.dialog.frame.h r15, String r16, int r17, long r18, ChannelInfo r20, String r21, long r22, int r24, Object r25) {
        if ((r24 & 64) == 0) goto L5;
        String r10 = "";
    L7:
        if ((r24 & TJ.FLAG_FORCESSE3) == 0) goto L9;
        long r11 = 0;
    L11:
        return r13.q(r14, r15, r16, r17, r18, r20, r10, r11);
    L9:
        r11 = r22;
        goto L11
    L5:
        r10 = r21;
        goto L7
    }

    private static final void s(com.yy.framework.core.ui.dialog.frame.h r19, int r20, long r21, ChannelReportManager r23, Context r24, ChannelInfo r25, String r26, long r27) {
        Intrinsics.checkNotNullParameter(r23, "this$0");
        Intrinsics.checkNotNullParameter(r24, "$context");
        Intrinsics.checkNotNullParameter(r25, "$channelInfo");
        Intrinsics.checkNotNullParameter(r26, "$otherRoomId");
        if (r19 == null) goto L5;
        r19.a();
    L5:
        com.yy.base.logger.m.l("ChannelReportManager", "report click, type: " + r20 + ", targetUid: " + r21, new Object[0]);
        if (r20 == 83) goto L11;
        if (r20 == 84) goto L11;
        if (r20 == 60002) goto L10;
        int r15 = 60002;
        F(r23, r24, r19, r20, r21, r25, r26, r27, 0, TJ.FLAG_FORCESSE3, null);
    L13:
        if (r20 != 6) goto L15;
        String r0 = "4";
    L36:
        RoomTrack.INSTANCE.onReportClick(r25.gid, r0, r23.a.R2().yf().getPluginId());
        return;
    L15:
        if (r20 != 13) goto L17;
        r0 = "2";
        goto L36
    L17:
        if (r20 == 17) goto L33;
        if (r20 != r15) goto L20;
        r0 = "60002";
        goto L36
    L20:
        if (r20 != 10) goto L22;
        r0 = "1";
        goto L36
    L22:
        if (r20 != 11) goto L24;
        r0 = "3";
        goto L36
    L24:
        if (r20 != 83) goto L26;
        r0 = "83";
        goto L36
    L26:
        if (r20 == 84) goto L28;
        r0 = "9";
        goto L36
    L28:
        r0 = "84";
        goto L36
    L33:
        r0 = "5";
        goto L36
    L10:
        r15 = 60002;
        r23.S(r21, r20);
    L11:
        r15 = 60002;
        r23.R(r21, r20);
        goto L13
    }

    private final void t(String r8, long r9, int r11, v0.e r12) {
        v0 r1 = this.a.u3();
        if (r1 == null) goto L6;
        r1.m0(r8, r9, r11, r12);
        return;
    }

    private final List<String> u(String r3, long r4) {
        com.yy.hiyo.wallet.base.revenue.prop.e r0 = ((com.yy.hiyo.wallet.base.k) ServiceManagerProxy.c().U(com.yy.hiyo.wallet.base.k.class)).qm(r3);
        if ((r0 instanceof com.yy.hiyo.wallet.base.revenue.gift.d) == false) goto L7;
        List<String> r5 = ((com.yy.hiyo.wallet.base.revenue.gift.d) r0).x(r3, r4);
        Intrinsics.checkNotNullExpressionValue(r5, "handle.getDiyContentByCidAndUid(cid, uid)");
        return r5;
    L7:
        return r.m();
    }

    private final void v(Context r12, b r13, com.yy.framework.core.ui.dialog.frame.h r14, com.yy.hiyo.report.base.e r15) {
        if (C(r13) == false) goto L5;
        Z(r13, r14);
        return;
    L5:
        String r3 = com.yy.base.utils.network.g.w(com.yy.base.g.b);
        Intrinsics.checkNotNullExpressionValue(r3, "getMac(RuntimeContext.sApplicationContext)");
        P(r13, r3, com.yy.base.utils.network.g.u(), r14, new e(r12, this, r14, r13, r15));
    }

    private final void w(ReportReq.Builder r3, Context r4, b r5, com.yy.framework.core.ui.dialog.frame.h r6) {
        if (C(r5) == false) goto L6;
        Z(r5, r6);
        return;
    L6:
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L12;
        com.yy.hiyo.report.base.d r1 = (com.yy.hiyo.report.base.d) r0.U(com.yy.hiyo.report.base.d.class);
        if (r1 == null) goto L13;
        r1.U6(r3, new d(this, r5, r6, r4));
        return;
    L13:
        return;
    }

    private final void x(final Context r11, final com.yy.framework.core.ui.dialog.frame.h r12, final String r13, final b r14, final com.yy.hiyo.report.base.e r15) {
        if (r13.length() != 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L13;
        return;
    L13:
        u.q(new j(r13, this, r15, r14, r12, r11));     // Catch: Exception -> L10
        return;
    L10:
        e = move-exception;
        com.yy.base.logger.m.l("ChannelReportManager", "parse json error:%s", new Object[]{e.toString()});
        return;
    L5:
        r0 = false;
        goto L6
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v5, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v2, types: [T, com.yy.appbase.http.BaseResponseBean] */
    private static final void y(String r5, ChannelReportManager r6, final com.yy.hiyo.report.base.e r7, b r8, com.yy.framework.core.ui.dialog.frame.h r9, final Context r10) {
        Intrinsics.checkNotNullParameter(r5, "$response");
        Intrinsics.checkNotNullParameter(r6, "this$0");
        Intrinsics.checkNotNullParameter(r8, "$param");
        Intrinsics.checkNotNullParameter(r10, "$context");
        com.yy.base.logger.m.l("ChannelReportManager", "send report response:%s", new Object[]{r5});
        final Ref$ObjectRef r1 = new Ref$ObjectRef();
        r1.element = com.yy.base.utils.json.a.l(r5, new f().getType());     // Catch: Exception -> L5
    L9:
        T r11 = r1.element;
        if (r11 != 0) goto L14;
        u.W(new l(r10));
        com.yy.base.logger.m.l("ChannelReportManager", "send report parseData null", new Object[0]);
        return;
    L14:
        if (((BaseResponseBean) r11).isSuccess() == false) goto L16;
    L19:
        if (r7 == null) goto L22;
        u.W(new m(r7, r1));
    L22:
        if (r8.n() == 1) goto L32;
        if (((BaseResponseBean) r1.element).data == 0) goto L30;
        com.yy.hiyo.report.base.a r12 = (com.yy.hiyo.report.base.a) ServiceManagerProxy.getService(com.yy.hiyo.report.base.a.class);
        T r13 = ((BaseResponseBean) r1.element).data;
        Intrinsics.checkNotNullExpressionValue(r13, "parseData.data");
        com.yy.hiyo.report.base.j r14 = (com.yy.hiyo.report.base.j) r13;
        c r15 = r8.h();
        if (r15 == null) goto L28;
        long r16 = r15.c();
    L29:
        r12.Ez(r14, r16, r8.o());
        return;
    L28:
        r16 = 0;
        goto L29
    L30:
        r6.Z(r8, r9);
        return;
    L32:
        if (r8.o() != 17) goto L40;
        ToastUtils.l(r10, R.string.c_a_report_success);
        return;
    L40:
        return;
    L16:
        if (Intrinsics.c(((BaseResponseBean) r1.element).message, "KReturnParamError") == true) goto L19;
        u.W(new n(r10));
        com.yy.base.logger.m.l("ChannelReportManager", "send report error，code:%s, message:%s", new Object[]{Integer.valueOf(((BaseResponseBean) r1.element).code), ((BaseResponseBean) r1.element).message});
        return;
    L5:
        e = move-exception;
        com.yy.base.logger.m.e("ChannelReportManager", e);
        JSONObject r17 = com.yy.base.utils.json.a.f(r5);
        if (r17 == null) goto L9;
        r1.element = r6.D(r17);
        goto L9
    }

    private static final void z(Context r2) {
        Intrinsics.checkNotNullParameter(r2, "$context");
        ToastUtils.m(r2, R.string.network_error, 0);
    }

    public final void E(@NotNull final Context r21, @Nullable final com.yy.framework.core.ui.dialog.frame.h r22, int r23, final long r24, @NotNull final ChannelInfo r26, @NotNull String r27, long r28, int r30) {
        String r1 = r27;
        Intrinsics.checkNotNullParameter(r21, "context");
        Intrinsics.checkNotNullParameter(r26, "channelInfo");
        Intrinsics.checkNotNullParameter(r1, "otherRoomId");
        int r10 = 1;
        final Ref$ObjectRef r9 = new Ref$ObjectRef();     // Catch: Exception -> L71
        if (r27.length() <= 0) goto L6;
        boolean r2 = true;
    L7:
        if (r2 == true) goto L9;
    L11:
        boolean r17 = false;
    L12:
        if (r17 == true) goto L15;
        r1 = r26.getChannelId();     // Catch: Exception -> L71
    L15:
        String r5 = r1;
        if (r17 == false) goto L18;
        long r6 = r28;
    L19:
        if (r17 == false) goto L21;
        String r3 = "";
    L22:
        String r8 = r3;
        Intrinsics.checkNotNullExpressionValue(r5, "reportedRoomId");     // Catch: Exception -> L71
        Intrinsics.checkNotNullExpressionValue(r8, "reportedRoomName");     // Catch: Exception -> L71
        String r4 = r26.announcement;     // Catch: Exception -> L71
        Intrinsics.checkNotNullExpressionValue(r4, "channelInfo.announcement");     // Catch: Exception -> L71
        final b r7 = g0(r23, r24, r5, r6, r8, r4, r30);     // Catch: Exception -> L69
        if (r23 != 10) goto L28;
        v(r21, r7, r22, null);     // Catch: Exception -> L71
        return;
    L28:
        if (r23 != 11) goto L30;
        r7.B(new long[]{r24});     // Catch: Exception -> L71
        if (r17 == false) goto L66;
        r7.r(true);     // Catch: Exception -> L71
    L66:
        v(r21, r7, r22, null);     // Catch: Exception -> L71
        return;
    L30:
        if (r23 != 14) goto L32;
        r7.u(new ArrayList(1));     // Catch: Exception -> L71
        String r11 = r26.announcement;     // Catch: Exception -> L71
        List<String> r12 = r7.e();     // Catch: Exception -> L71
        Intrinsics.checkNotNullExpressionValue(r11, "notice");     // Catch: Exception -> L71
        r12.add(r11);     // Catch: Exception -> L71
        com.yy.hiyo.report.base.e r13 = (com.yy.hiyo.report.base.e) r9.element;     // Catch: Exception -> L71
    L59:
        v(r21, r7, r22, r13);     // Catch: Exception -> L71
        return;
    L32:
        if (r23 != 17) goto L34;
        String r14 = r26.gid;     // Catch: Exception -> L71
        Intrinsics.checkNotNullExpressionValue(r14, "channelInfo.gid");     // Catch: Exception -> L71
        t(r14, r24, 30, new k(this, r7, r26, r24, r21, r22, r9));     // Catch: Exception -> L71
        return;
    L34:
        if (r23 != 37) goto L36;
        r7.t(new ArrayList(1));     // Catch: Exception -> L71
        String r15 = r26.avatar;     // Catch: Exception -> L71
        List<String> r16 = r7.d();     // Catch: Exception -> L71
        Intrinsics.checkNotNullExpressionValue(r15, "channelAvatar");     // Catch: Exception -> L71
        r16.add(r15);     // Catch: Exception -> L71
        r13 = (com.yy.hiyo.report.base.e) r9.element;     // Catch: Exception -> L71
        goto L59
    L36:
        if (r23 == 46) goto L58;
        if (r23 != 54) goto L40;
        List<String> r18 = r7.d();     // Catch: Exception -> L69
        String r19 = r26.roomAvatar;     // Catch: Exception -> L69
        Intrinsics.checkNotNullExpressionValue(r19, "channelInfo.roomAvatar");     // Catch: Exception -> L69
        r18.add(r19);     // Catch: Exception -> L69
        com.yy.hiyo.report.base.e r20 = (com.yy.hiyo.report.base.e) r9.element;     // Catch: Exception -> L69
    L48:
        v(r21, r7, r22, r20);     // Catch: Exception -> L69
        return;
    L40:
        if (r23 != 56) goto L42;
        ReportReq.Builder r25 = new ReportReq.Builder();     // Catch: Exception -> L69
        r25.report_type = 56;     // Catch: Exception -> L69
        r25.t_uid = r26.ownerUid;     // Catch: Exception -> L69
        r25.cid = r26.getChannelId();     // Catch: Exception -> L69
        r25.imgs = r.e(r26.roomAvatar);     // Catch: Exception -> L69
        r25.report_t = System.currentTimeMillis() / ((long) 1000);     // Catch: Exception -> L69
        r25.token = CommonHttpHeader.getAuthToken();     // Catch: Exception -> L69
        com.yy.hiyo.report.base.l.b(r25);     // Catch: Exception -> L69
    L53:
        w(r25, r21, r7, r22);     // Catch: Exception -> L69
        return;
    L42:
        if (r23 != 61) goto L44;
        r25 = new ReportReq.Builder();     // Catch: Exception -> L69
        r25.report_type = 61;     // Catch: Exception -> L69
        r25.t_uid = r26.ownerUid;     // Catch: Exception -> L69
        r25.cid = r26.getChannelId();     // Catch: Exception -> L69
        r25.texts = r.e(r26.intro);     // Catch: Exception -> L69
        r25.report_t = System.currentTimeMillis() / ((long) 1000);     // Catch: Exception -> L69
        r25.token = CommonHttpHeader.getAuthToken();     // Catch: Exception -> L69
        com.yy.hiyo.report.base.l.b(r25);     // Catch: Exception -> L69
        goto L53
    L44:
        if (r23 != 91) goto L46;
        ReportReq.Builder r29 = new ReportReq.Builder();     // Catch: Exception -> L69
        r29.report_type = 91;     // Catch: Exception -> L69
        r29.t_uid = r26.ownerUid;     // Catch: Exception -> L69
        r29.cid = r26.getChannelId();     // Catch: Exception -> L69
        r29.texts = r.e(((com.yy.hiyo.festival.base.a) ServiceManagerProxy.getService(com.yy.hiyo.festival.base.a.class)).M().getText());     // Catch: Exception -> L69
        LinkedHashMap r31 = new LinkedHashMap();     // Catch: Exception -> L69
        r31.put("serial", ((com.yy.hiyo.festival.base.a) ServiceManagerProxy.getService(com.yy.hiyo.festival.base.a.class)).gN());     // Catch: Exception -> L69
        r29.ext = com.yy.base.utils.json.a.o(r31);     // Catch: Exception -> L69
        r29.report_t = System.currentTimeMillis() / ((long) 1000);     // Catch: Exception -> L69
        r29.token = CommonHttpHeader.getAuthToken();     // Catch: Exception -> L69
        com.yy.hiyo.report.base.l.b(r29);     // Catch: Exception -> L69
    L50:
        w(r29, r21, r7, r22);     // Catch: Exception -> L69
        return;
    L46:
        if (r23 == 92) goto L49;
        r20 = (com.yy.hiyo.report.base.e) r9.element;     // Catch: Exception -> L69
        goto L48
    L49:
        r29 = new ReportReq.Builder();     // Catch: Exception -> L69
        r29.report_type = 92;     // Catch: Exception -> L69
        r29.t_uid = r26.ownerUid;     // Catch: Exception -> L69
        r29.cid = r26.getChannelId();     // Catch: Exception -> L69
        r29.imgs = ((com.yy.hiyo.festival.base.a) ServiceManagerProxy.getService(com.yy.hiyo.festival.base.a.class)).M().getBgUrls();     // Catch: Exception -> L69
        LinkedHashMap r32 = new LinkedHashMap();     // Catch: Exception -> L69
        r32.put("serial", ((com.yy.hiyo.festival.base.a) ServiceManagerProxy.getService(com.yy.hiyo.festival.base.a.class)).GE());     // Catch: Exception -> L69
        r29.ext = com.yy.base.utils.json.a.o(r32);     // Catch: Exception -> L69
        r29.report_t = System.currentTimeMillis() / ((long) 1000);     // Catch: Exception -> L69
        r29.token = CommonHttpHeader.getAuthToken();     // Catch: Exception -> L69
        com.yy.hiyo.report.base.l.b(r29);     // Catch: Exception -> L69
        goto L50
    L58:
        r7.t(new ArrayList(1));     // Catch: Exception -> L71
        String r33 = r26.chatBg;     // Catch: Exception -> L71
        List<String> r34 = r7.d();     // Catch: Exception -> L71
        Intrinsics.checkNotNullExpressionValue(r33, "channelAvatar");     // Catch: Exception -> L71
        r34.add(r33);     // Catch: Exception -> L71
        r13 = (com.yy.hiyo.report.base.e) r9.element;     // Catch: Exception -> L71
    L69:
        e = e;
        r10 = 1;
    L72:
        Object[] r35 = new Object[r10];
        r35[0] = e.toString();
        com.yy.base.logger.m.l("ChannelReportManager", "report content error:%s", r35);
        return;
    L21:
        r3 = r26.name;     // Catch: Exception -> L71
        goto L22
    L18:
        r6 = r26.ownerUid;     // Catch: Exception -> L71
        goto L19
    L9:
        if (Intrinsics.c(r26.getChannelId(), r1) == true) goto L11;
        r17 = true;
        goto L12
    L6:
        r2 = false;
    L71:
        e = e;
        goto L72
    }

    public final void H(@NotNull Context r19, @NotNull ChannelInfo r20, long r21, @NotNull String r23, @NotNull String r24, long r25) {
        Intrinsics.checkNotNullParameter(r19, "context");
        Intrinsics.checkNotNullParameter(r20, "channelInfo");
        Intrinsics.checkNotNullParameter(r23, RemoteMessageConst.MSGID);
        Intrinsics.checkNotNullParameter(r24, RemoteMessageConst.Notification.URL);
        com.yy.framework.core.ui.dialog.frame.h r11 = new com.yy.framework.core.ui.dialog.frame.h(r19);
        String r4 = r20.getChannelId();
        Intrinsics.checkNotNullExpressionValue(r4, "channelInfo.channelId");
        long r5 = r20.ownerUid;
        String r7 = r20.name;
        Intrinsics.checkNotNullExpressionValue(r7, "channelInfo.name");
        b r0 = h0(this, 26, r21, r4, r5, r7, null, 0, 96, null);
        MsgBean r1 = new MsgBean(this);
        r1.setMsgId(r23);
        r1.setMContent(r24);
        r1.setSendTime(r25);
        List<String> r2 = r0.c();
        String r3 = com.yy.base.utils.json.a.o(r1);
        Intrinsics.checkNotNullExpressionValue(r3, "toJson(msgBean)");
        r2.add(r3);
        v(r19, r0, r11, null);
    }

    public final void I(@NotNull Context r19, @NotNull ChannelInfo r20, long r21, @NotNull String r23, @NotNull String r24, int r25, long r26) {
        Intrinsics.checkNotNullParameter(r19, "context");
        Intrinsics.checkNotNullParameter(r20, "channelInfo");
        Intrinsics.checkNotNullParameter(r23, RemoteMessageConst.MSGID);
        Intrinsics.checkNotNullParameter(r24, "imgUrl");
        com.yy.framework.core.ui.dialog.frame.h r11 = new com.yy.framework.core.ui.dialog.frame.h(r19);
        String r4 = r20.getChannelId();
        Intrinsics.checkNotNullExpressionValue(r4, "channelInfo.channelId");
        long r5 = r20.ownerUid;
        String r7 = r20.name;
        Intrinsics.checkNotNullExpressionValue(r7, "channelInfo.name");
        b r0 = h0(this, 17, r21, r4, r5, r7, null, 0, 96, null);
        MsgBean r1 = new MsgBean(this);
        r1.setMsgId(r23);
        r1.setMContent(r24);
        r1.setSendTime(r26);
        List<String> r2 = r0.d();
        String r3 = com.yy.base.utils.json.a.o(r1);
        Intrinsics.checkNotNullExpressionValue(r3, "toJson(msgBean)");
        r2.add(r3);
        r0.E(r25);
        v(r19, r0, r11, null);
    }

    public final void J(@NotNull Context r19, @NotNull ChannelInfo r20, long r21, @NotNull String r23, @NotNull String r24, long r25) {
        Intrinsics.checkNotNullParameter(r19, "context");
        Intrinsics.checkNotNullParameter(r20, "channelInfo");
        Intrinsics.checkNotNullParameter(r23, RemoteMessageConst.MSGID);
        Intrinsics.checkNotNullParameter(r24, RemoteMessageConst.Notification.CONTENT);
        com.yy.framework.core.ui.dialog.frame.h r11 = new com.yy.framework.core.ui.dialog.frame.h(r19);
        String r4 = r20.getChannelId();
        Intrinsics.checkNotNullExpressionValue(r4, "channelInfo.channelId");
        long r5 = r20.ownerUid;
        String r7 = r20.name;
        Intrinsics.checkNotNullExpressionValue(r7, "channelInfo.name");
        b r0 = h0(this, 17, r21, r4, r5, r7, null, 0, 96, null);
        MsgBean r1 = new MsgBean(this);
        r1.setMsgId(r23);
        r1.setMContent(r24);
        r1.setSendTime(r25);
        List<String> r2 = r0.e();
        String r3 = com.yy.base.utils.json.a.o(r1);
        Intrinsics.checkNotNullExpressionValue(r3, "toJson(msgBean)");
        r2.add(r3);
        v(r19, r0, r11, null);
    }

    public final void K(@NotNull Context r18, @NotNull ChannelInfo r19, long r20, @NotNull String r22, @NotNull CharSequence r23, long r24) {
        Intrinsics.checkNotNullParameter(r18, "context");
        Intrinsics.checkNotNullParameter(r19, "channelInfo");
        Intrinsics.checkNotNullParameter(r22, RemoteMessageConst.MSGID);
        Intrinsics.checkNotNullParameter(r23, RemoteMessageConst.Notification.CONTENT);
        com.yy.framework.core.ui.dialog.frame.h r11 = new com.yy.framework.core.ui.dialog.frame.h(r18);
        String r4 = r19.getChannelId();
        Intrinsics.checkNotNullExpressionValue(r4, "channelInfo.channelId");
        long r5 = r19.ownerUid;
        String r7 = r19.name;
        Intrinsics.checkNotNullExpressionValue(r7, "channelInfo.name");
        b r0 = h0(this, 17, r20, r4, r5, r7, null, 0, 96, null);
        MsgBean r1 = new MsgBean(this);
        r1.setMsgId(r22);
        r1.setMContent(r23.toString());
        r1.setSendTime(r24);
        List<String> r2 = r0.e();
        String r3 = com.yy.base.utils.json.a.o(r1);
        Intrinsics.checkNotNullExpressionValue(r3, "toJson(msgBean)");
        r2.add(r3);
        v(r18, r0, r11, null);
    }

    public final void L(@NotNull Context r22, @NotNull ChannelInfo r23, long r24, @NotNull String r26, @NotNull String r27, int r28, @NotNull CharSequence r29, long r30) {
        Intrinsics.checkNotNullParameter(r22, "context");
        Intrinsics.checkNotNullParameter(r23, "channelInfo");
        Intrinsics.checkNotNullParameter(r26, RemoteMessageConst.MSGID);
        Intrinsics.checkNotNullParameter(r27, "imgUrl");
        Intrinsics.checkNotNullParameter(r29, RemoteMessageConst.Notification.CONTENT);
        com.yy.framework.core.ui.dialog.frame.h r8 = new com.yy.framework.core.ui.dialog.frame.h(r22);
        String r4 = r23.getChannelId();
        Intrinsics.checkNotNullExpressionValue(r4, "channelInfo.channelId");
        long r5 = r23.ownerUid;
        String r7 = r23.name;
        Intrinsics.checkNotNullExpressionValue(r7, "channelInfo.name");
        b r0 = h0(this, 17, r24, r4, r5, r7, null, 0, 96, null);
        MsgBean r1 = new MsgBean(this);
        r1.setMsgId(r26);
        r1.setMContent(r29.toString());
        r1.setSendTime(r30);
        List<String> r6 = r0.e();
        String r2 = com.yy.base.utils.json.a.o(r1);
        Intrinsics.checkNotNullExpressionValue(r2, "toJson(textMsgBean)");
        r6.add(r2);
        MsgBean r3 = new MsgBean(this);
        r3.setMsgId(r26);
        r3.setMContent(r27);
        r3.setSendTime(r30);
        List<String> r9 = r0.d();
        String r10 = com.yy.base.utils.json.a.o(r3);
        Intrinsics.checkNotNullExpressionValue(r10, "toJson(imageMsgBean)");
        r9.add(r10);
        r0.E(r28);
        v(r22, r0, r8, null);
    }

    public final void M(@NotNull Context r19, @NotNull ChannelInfo r20, long r21, @NotNull String r23, @NotNull String r24, long r25) {
        Intrinsics.checkNotNullParameter(r19, "context");
        Intrinsics.checkNotNullParameter(r20, "channelInfo");
        Intrinsics.checkNotNullParameter(r23, RemoteMessageConst.MSGID);
        Intrinsics.checkNotNullParameter(r24, RemoteMessageConst.Notification.URL);
        com.yy.framework.core.ui.dialog.frame.h r11 = new com.yy.framework.core.ui.dialog.frame.h(r19);
        String r4 = r20.getChannelId();
        Intrinsics.checkNotNullExpressionValue(r4, "channelInfo.channelId");
        long r5 = r20.ownerUid;
        String r7 = r20.name;
        Intrinsics.checkNotNullExpressionValue(r7, "channelInfo.name");
        b r0 = h0(this, 17, r21, r4, r5, r7, null, 0, 96, null);
        MsgBean r1 = new MsgBean(this);
        r1.setMsgId(r23);
        r1.setMContent(r24);
        r1.setSendTime(r25);
        List<String> r2 = r0.g();
        String r3 = com.yy.base.utils.json.a.o(r1);
        Intrinsics.checkNotNullExpressionValue(r3, "toJson(msgBean)");
        r2.add(r3);
        v(r19, r0, r11, null);
    }

    public final void O(@NotNull Context r18, @NotNull ChannelInfo r19, long r20, @NotNull String r22, @NotNull CharSequence r23, long r24, long r26) {
        Intrinsics.checkNotNullParameter(r18, "context");
        Intrinsics.checkNotNullParameter(r19, "channelInfo");
        Intrinsics.checkNotNullParameter(r22, RemoteMessageConst.MSGID);
        Intrinsics.checkNotNullParameter(r23, RemoteMessageConst.Notification.CONTENT);
        com.yy.framework.core.ui.dialog.frame.h r11 = new com.yy.framework.core.ui.dialog.frame.h(r18);
        String r4 = r19.getChannelId();
        Intrinsics.checkNotNullExpressionValue(r4, "channelInfo.channelId");
        long r5 = r19.ownerUid;
        String r7 = r19.name;
        Intrinsics.checkNotNullExpressionValue(r7, "channelInfo.name");
        b r0 = h0(this, 17, r20, r4, r5, r7, null, 0, 96, null);
        MsgBean r1 = new MsgBean(this);
        r1.setMsgId(r22);
        r1.setMContent(r23.toString());
        r1.setSendTime(r26);
        List<String> r2 = r0.e();
        String r3 = com.yy.base.utils.json.a.o(r1);
        Intrinsics.checkNotNullExpressionValue(r3, "toJson(msgBean)");
        r2.add(r3);
        r0.x(r24);
        v(r18, r0, r11, null);
    }

    public final void T(@NotNull final Context r16, @NotNull final ChannelInfo r17, final int r18, final boolean r19, final boolean r20, final boolean r21) {
        Intrinsics.checkNotNullParameter(r16, "context");
        Intrinsics.checkNotNullParameter(r17, "channelInfo");
        final com.yy.framework.core.ui.dialog.frame.h r9 = new com.yy.framework.core.ui.dialog.frame.h(r16);
        ArrayList r10 = new ArrayList();
        r10.add(new com.yy.framework.core.ui.dialog.popmenu.a(x0.k(R.string.tips_block_room), new com.yy.hiyo.channel.component.setting.report.f(r9, this, r16)));
        r10.add(new com.yy.framework.core.ui.dialog.popmenu.a(x0.k(R.string.short_tips_share_report), new com.yy.hiyo.channel.component.setting.report.g(r9, this, r16, r17, r18, r19, r20, r21)));
        r9.x(new com.yy.appbase.widget.c(r10));
    }

    public final void W(@NotNull Context r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.Notification.CHANNEL_ID);
        com.yy.framework.core.ui.dialog.frame.h r0 = new com.yy.framework.core.ui.dialog.frame.h(r4);
        e0 r6 = new e0();
        String r1 = x0.k(R.string.tips_block_room_remind);
        Intrinsics.checkNotNullExpressionValue(r1, "getString(R.string.tips_block_room_remind)");
        r6.q(r1);
        r6.n(new h(this, r5));
        r0.x(r6);
    }

    public final void X(@NotNull Context r23, @NotNull ChannelInfo r24, int r25, boolean r26, boolean r27, boolean r28) {
        Intrinsics.checkNotNullParameter(r23, "context");
        Intrinsics.checkNotNullParameter(r24, "channelInfo");
        com.yy.framework.core.ui.dialog.frame.h r11 = new com.yy.framework.core.ui.dialog.frame.h(r23);
        ArrayList r9 = new ArrayList();
        if (r25 != 1) goto L5;
        String r3 = x0.k(R.string.short_tips_channel_intro_invalid);
        Intrinsics.checkNotNullExpressionValue(r3, "getString(R.string.short…ps_channel_intro_invalid)");
        com.yy.framework.core.ui.dialog.frame.h r17 = r11;
        r9.add(r(this, r23, r11, r3, 61, r24.ownerUid, r24, null, 0, 192, null));
        String r4 = x0.k(R.string.short_tips_channel_avatar_invalid);
        Intrinsics.checkNotNullExpressionValue(r4, "getString(R.string.short…s_channel_avatar_invalid)");
        ArrayList r14 = r9;
        r14.add(r(this, r23, r17, r4, 37, r24.ownerUid, r24, null, 0, 192, null));
    L6:
        if (r26 == true) goto L9;
        if (r27 == true) goto L9;
        String r5 = x0.k(R.string.short_tips_report_voice_room_violation);
        Intrinsics.checkNotNullExpressionValue(r5, "getString(R.string.short…ort_voice_room_violation)");
        r14.add(r(this, r23, r17, r5, 10, r24.ownerUid, r24, null, 0, 192, null));
    L9:
        ChannelDetailInfo r0 = this.a.x().a1();
        if (r0 == null) goto L17;
        ChannelDynamicInfo r1 = r0.dynamicInfo;
        if (r1 == null) goto L17;
        if (r1.mBgmPlaying != true) goto L17;
        boolean r10 = true;
    L18:
        if (r10 == false) goto L20;
        String r6 = x0.k(R.string.short_tips_report_bgm_infringement);
        Intrinsics.checkNotNullExpressionValue(r6, "getString(R.string.short…_report_bgm_infringement)");
        r14.add(r(this, r23, r17, r6, 400, r24.ownerUid, r24, null, 0, 192, null));
    L20:
        String r7 = x0.k(R.string.title_channel_name);
        Intrinsics.checkNotNullExpressionValue(r7, "getString(R.string.title_channel_name)");
        r14.add(r(this, r23, r17, r7, 13, r24.ownerUid, r24, null, 0, 192, null));
        if (com.yy.base.utils.r.e(r24.announcement) == true) goto L23;
        String r8 = x0.k(R.string.short_tips_report_notice);
        Intrinsics.checkNotNullExpressionValue(r8, "getString(R.string.short_tips_report_notice)");
        r14.add(r(this, r23, r17, r8, 14, r24.ownerUid, r24, null, 0, 192, null));
    L23:
        Long r2 = (Long) this.a.R2().yf().getExt("ktv_open_video_uid", 0L);
        com.yy.base.logger.m.l("ChannelReportManager", "showChannelReportPopup cid:" + r24.getChannelId() + ", openVideoUid:" + r2, new Object[0]);
        Intrinsics.checkNotNullExpressionValue(r2, "openVideoUid");
        if (r2.longValue() <= 0) goto L26;
        String r12 = x0.k(R.string.voice_room_video_report);
        Intrinsics.checkNotNullExpressionValue(r12, "getString(R.string.voice_room_video_report)");
        r14.add(r(this, r23, r17, r12, 21, r24.ownerUid, r24, null, 0, 192, null));
    L26:
        ArrayList r13 = r14;
        if (r25 == 1) goto L29;
    L31:
        ArrayList r15 = r13;
    L33:
        if (r25 != 18) goto L35;
    L38:
        String r16 = x0.k(R.string.title_huawei_live_content_report);
        Intrinsics.checkNotNullExpressionValue(r16, "getString(R.string.title…awei_live_content_report)");
        r15.add(r(this, r23, r17, r16, 52, this.a.t3().K(), r24, null, 0, 192, null));
    L39:
        if (r28 == false) goto L42;
        String r18 = x0.k(R.string.cover_report);
        Intrinsics.checkNotNullExpressionValue(r18, "getString(R.string.cover_report)");
        r15 = r15;
        r15.add(r(this, r23, r17, r18, 56, r24.ownerUid, r24, null, 0, 192, null));
    L42:
        if (r25 == 22) goto L44;
    L46:
        int r19 = 22;
    L47:
        if (r25 != r19) goto L52;
        if (((com.yy.hiyo.festival.base.a) ServiceManagerProxy.getService(com.yy.hiyo.festival.base.a.class)).xI() == false) goto L52;
        String r20 = x0.k(R.string.title_report_festival_bg);
        Intrinsics.checkNotNullExpressionValue(r20, "getString(R.string.title_report_festival_bg)");
        r15.add(r(this, r23, r17, r20, 92, this.a.t3().K(), r24, null, 0, 192, null));
    L52:
        r17.x(new com.yy.appbase.widget.c(r15));
        return;
    L44:
        if (((com.yy.hiyo.festival.base.a) ServiceManagerProxy.getService(com.yy.hiyo.festival.base.a.class)).p5() == false) goto L46;
        String r21 = x0.k(R.string.title_report_festival_text);
        Intrinsics.checkNotNullExpressionValue(r21, "getString(R.string.title_report_festival_text)");
        r19 = 22;
        r15.add(r(this, r23, r17, r21, 91, this.a.t3().K(), r24, null, 0, 192, null));
        goto L47
    L35:
        if (r25 != 400) goto L39;
        if (this.a.s3().Wd().d() == false) goto L39;
    L29:
        if (TextUtils.isEmpty(r24.chatBg) == true) goto L31;
        String r22 = x0.k(R.string.short_tips_report_group_chat_bg);
        Intrinsics.checkNotNullExpressionValue(r22, "getString(R.string.short…ips_report_group_chat_bg)");
        r15 = r13;
        r15.add(r(this, r23, r17, r22, 46, r24.ownerUid, r24, null, 0, 192, null));
    L17:
        r10 = false;
        goto L18
    L5:
        r14 = r9;
        r17 = r11;
        goto L6
    }

    public final void c0(@NotNull final Context r16, final long r17, @NotNull final ChannelInfo r19, @NotNull final String r20, final long r21) {
        Intrinsics.checkNotNullParameter(r16, "context");
        Intrinsics.checkNotNullParameter(r19, "channelInfo");
        Intrinsics.checkNotNullParameter(r20, "otherRoomId");
        final com.yy.framework.core.ui.dialog.frame.h r10 = new com.yy.framework.core.ui.dialog.frame.h(r16);
        ArrayList r11 = new ArrayList();
        r11.add(new com.yy.framework.core.ui.dialog.popmenu.a(x0.k(R.string.add_to_black_list), new com.yy.hiyo.channel.component.setting.report.d(r10, r17, r16)));
        r11.add(new com.yy.framework.core.ui.dialog.popmenu.a(x0.k(R.string.short_tips_share_report), new com.yy.hiyo.channel.component.setting.report.e(r10, this, r16, r17, r19, r20, r21)));
        r10.x(new com.yy.appbase.widget.c(r11));
    }

    public final void f0(@NotNull Context r21, long r22, @NotNull ChannelInfo r24, @NotNull String r25, long r26) {
        Intrinsics.checkNotNullParameter(r21, "context");
        Intrinsics.checkNotNullParameter(r24, "channelInfo");
        Intrinsics.checkNotNullParameter(r25, "otherRoomId");
        com.yy.framework.core.ui.dialog.frame.h r10 = new com.yy.framework.core.ui.dialog.frame.h(r21);
        ArrayList r8 = new ArrayList();
        String r3 = x0.k(R.string.short_tips_report_voice_room_violation);
        Intrinsics.checkNotNullExpressionValue(r3, "getString(R.string.short…ort_voice_room_violation)");
        r8.add(q(r21, r10, r3, 11, r22, r24, r25, r26));
        String r4 = x0.k(R.string.tips_report_avatar);
        Intrinsics.checkNotNullExpressionValue(r4, "getString(R.string.tips_report_avatar)");
        r8.add(q(r21, r10, r4, 83, r22, r24, r25, r26));
        String r5 = x0.k(R.string.tips_report_album);
        Intrinsics.checkNotNullExpressionValue(r5, "getString(R.string.tips_report_album)");
        r8.add(q(r21, r10, r5, 84, r22, r24, r25, r26));
        String r6 = x0.k(R.string.tips_report_nickname_and_sign);
        Intrinsics.checkNotNullExpressionValue(r6, "getString(R.string.tips_report_nickname_and_sign)");
        r8.add(q(r21, r10, r6, 60002, r22, r24, r25, r26));
        if (p1.E(r25) == false) goto L5;
    L6:
        String r7 = x0.k(R.string.short_tips_report_public_screen);
        Intrinsics.checkNotNullExpressionValue(r7, "getString(R.string.short…ips_report_public_screen)");
        r8.add(q(r21, r10, r7, 17, r22, r24, r25, r26));
    L7:
        com.yy.hiyo.channel.base.service.plugin.a r1 = this.a.R2();
        if (r1 == null) goto L12;
        ChannelPluginData r2 = r1.yf();
        if (r2 == null) goto L12;
        Integer r9 = Integer.valueOf(r2.getMode());
    L13:
        int r11 = 36;
        long r12 = 0;
        boolean r13 = true;
        if (r9 != null) goto L17;
    L35:
        if (r9 != null) goto L38;
    L93:
        if (r9 == null) goto L103;
        if (r9.intValue() != 18) goto L103;
        ChannelDetailInfo r14 = this.a.x().a1();
        if (r14 != null) goto L99;
    L34:
        r13 = false;
    L119:
        com.yy.base.logger.m.l("ChannelReportManager", "showUserReportPopup targetUid:" + r22 + ", openVideoUid:" + r12, new Object[0]);
        if (r22 != r12) goto L122;
    L136:
        String r15 = x0.k(R.string.voice_room_video_report);
        Intrinsics.checkNotNullExpressionValue(r15, "getString(R.string.voice_room_video_report)");
        r8.add(q(r21, r10, r15, r11, r22, r24, r25, r26));
    L137:
        r10.x(new com.yy.appbase.widget.c(r8));
        return;
    L122:
        if (TextUtils.isEmpty(r25) == true) goto L135;
        if (r9 != null) goto L126;
    L127:
        if (r9 != null) goto L130;
    L131:
        if (r9 == null) goto L135;
        if (r9.intValue() == 18) goto L136;
    L130:
        if (r9.intValue() == 14) goto L136;
    L126:
        if (r9.intValue() == 15) goto L136;
    L135:
        if (r13 == false) goto L137;
    L99:
        ChannelInfo r16 = r14.baseInfo;
        if (r16 == null) goto L34;
        long r17 = r16.ownerUid;
    L92:
        r12 = r17;
    L103:
        if (r9 != null) goto L106;
    L110:
        com.yy.hiyo.channel.base.service.plugin.a r18 = this.a.R2();
        if (r18 == null) goto L115;
        ChannelPluginData r19 = r18.yf();
        if (r19 == null) goto L115;
        Long r20 = (Long) r19.getExt("ktv_open_video_uid", 0L);
    L116:
        if (r20 == null) goto L32;
        r12 = r20.longValue();
    L32:
        r11 = 21;
    L115:
        r20 = null;
        goto L116
    L106:
        if (r9.intValue() != 400) goto L110;
        if (this.a.s3().Wd().d() == false) goto L110;
        r12 = this.a.t3().K();
        goto L119
    L38:
        if (r9.intValue() != 14) goto L93;
        d1 r23 = this.a.t3();
        if (r23 == null) goto L42;
        com.yy.hiyo.linkmic.base.bean.b r27 = r23.x6();
    L43:
        if (r27 == null) goto L83;
        d1 r28 = this.a.t3();
        if (r28 != null) goto L47;
    L49:
        boolean r29 = false;
    L50:
        if (r29 == true) goto L58;
        d1 r30 = this.a.t3();
        if (r30 != null) goto L54;
    L56:
        boolean r31 = false;
    L57:
        if (r31 == true) goto L58;
    L66:
        d1 r32 = this.a.t3();
        if (r32 != null) goto L69;
    L71:
        boolean r33 = false;
    L72:
        if (r33 == false) goto L34;
        d1 r34 = this.a.t3();
        if (r34 == null) goto L80;
        com.yy.hiyo.linkmic.base.bean.b r35 = r34.x6();
        if (r35 == null) goto L80;
        if (r35.i() != 2) goto L80;
    L81:
        if (r13 == false) goto L34;
    L82:
        r12 = r22;
    L80:
        r13 = false;
        goto L81
    L69:
        if (r32.Le(r22) != true) goto L71;
        r33 = true;
        goto L72
    L54:
        if (r30.ig(r22) != true) goto L56;
        r31 = true;
    L58:
        h1 r36 = this.a.T2();
        if (r36 != null) goto L61;
    L63:
        boolean r37 = false;
    L64:
        if (r37 == false) goto L66;
    L61:
        if (r36.Fa(r22) != true) goto L63;
        r37 = true;
        goto L64
    L47:
        if (r28.I8(r22) != true) goto L49;
        r29 = true;
        goto L50
    L83:
        com.yy.hiyo.channel.base.service.plugin.a r38 = this.a.R2();
        if (r38 == null) goto L88;
        ChannelPluginData r39 = r38.yf();
        if (r39 == null) goto L88;
        Long r40 = (Long) r39.getExt("radio_open_video_uid", 0L);
    L89:
        if (r40 == null) goto L34;
        r17 = r40.longValue();
    L88:
        r40 = null;
        goto L89
    L42:
        r27 = null;
        goto L43
    L17:
        if (r9.intValue() != 15) goto L35;
        h1 r41 = this.a.T2();
        if (r41 != null) goto L21;
    L23:
        r13 = false;
    L24:
        if (r13 == false) goto L33;
        h1 r42 = this.a.T2();
        if (r42 == null) goto L28;
        long r110 = r42.H(r22);
    L30:
        if (com.yy.hiyo.channel.base.e0.i(r110) == false) goto L33;
        r12 = r22;
        goto L32
    L28:
        r110 = 0;
    L33:
        r11 = -1;
        goto L34
    L21:
        if (r41.Fa(r22) != true) goto L23;
    L12:
        r9 = null;
        goto L13
    L5:
        if (Intrinsics.c(r24.getChannelId(), r25) == false) goto L7;
        goto L6
    }

    public final void p(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.CHANNEL_ID);
        this.a.j3(new ChannelReportManager$blockChannel$1(r3));
    }
}
