package com.yy.hiyo.pk.video.data.model;

import android.text.TextUtils;
import android.util.ArrayMap;
import androidx.lifecycle.t;
import androidx.lifecycle.u;
import biz.ActivityEntry;
import biz.UserInfo;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.callback.a0;
import com.yy.appbase.service.callback.z;
import com.yy.hiyo.pk.video.data.PkDataManager;
import com.yy.hiyo.pk.video.data.entity.PkUserData;
import com.yy.hiyo.pk.video.data.entity.n;
import com.yy.hiyo.proto.r;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.pksys.AnchorInfoReq;
import net.ihago.money.api.pksys.BatchGetStageInfoReq;
import net.ihago.money.api.pksys.BatchGetStageInfoRes;
import net.ihago.money.api.pksys.Competitor;
import net.ihago.money.api.pksys.Explain;
import net.ihago.money.api.pksys.PkExplainReq;
import net.ihago.money.api.pksys.PkExplainRes;
import net.ihago.money.api.pksys.PkRecordReq;
import net.ihago.money.api.pksys.PkRecordRes;
import net.ihago.money.api.pksys.StageLv;
import net.ihago.money.api.pksys.StageReward;
import net.ihago.money.api.pksys.StageRewardsReq;
import net.ihago.money.api.pksys.StageRewardsRes;
import net.ihago.money.api.reward.Reward;
import net.ihago.show.api.pk.CancelInviteReq;
import net.ihago.show.api.pk.CancelInviteRes;
import net.ihago.show.api.pk.CancelMatchReq;
import net.ihago.show.api.pk.CancelMatchRes;
import net.ihago.show.api.pk.ConnectInfo;
import net.ihago.show.api.pk.ConnectNotify;
import net.ihago.show.api.pk.ConnectStatus;
import net.ihago.show.api.pk.EPhase;
import net.ihago.show.api.pk.ExitPkReq;
import net.ihago.show.api.pk.ExitPkRes;
import net.ihago.show.api.pk.GetPkConfigReq;
import net.ihago.show.api.pk.GetPkConfigRes;
import net.ihago.show.api.pk.GetPkInfoReq;
import net.ihago.show.api.pk.GetPkInfoRes;
import net.ihago.show.api.pk.InvitePkReq;
import net.ihago.show.api.pk.InvitePkRes;
import net.ihago.show.api.pk.MatchReq;
import net.ihago.show.api.pk.MatchRes;
import net.ihago.show.api.pk.PKAnchorEntranceNotify;
import net.ihago.show.api.pk.PkPhaseInfo;
import net.ihago.show.api.pk.PkUserInfo;
import net.ihago.show.api.pk.RetCode;
import net.ihago.show.api.pk.SwitchMatchInviteReq;
import net.ihago.show.api.pk.SwitchMatchInviteRes;
import net.ihago.show.api.pk.UserPkStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class PkPreviewModelImpl implements com.yy.hiyo.pk.video.data.model.i {

    @NotNull
    private final kotlin.j a;

    @NotNull
    private final kotlin.j b;

    @NotNull
    private final kotlin.j c;

    @NotNull
    private final kotlin.j d;

    @NotNull
    private final kotlin.j e;

    @NotNull
    private final kotlin.j f;

    @NotNull
    private final kotlin.j g;

    @NotNull
    private final kotlin.j h;

    @NotNull
    private final kotlin.j i;

    @Nullable
    private String j;
    private long k;

    @Nullable
    private com.yy.hiyo.pk.video.data.model.d l;

    @NotNull
    private final kotlin.j m;

    public static final class a extends com.yy.hiyo.proto.callback.k<CancelMatchRes> {
        a() {
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((CancelMatchRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            super.u(r3, r4);
            com.yy.base.logger.m.d("FTPK_PkData", "reqCancelMatch error code=" + r4 + ", reason=" + r3, new Object[0]);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((CancelMatchRes) r1, r2, r4);
        }

        public void x(@NotNull CancelMatchRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, "res");
            super.w(r2, r3, r5);
            if (r.u(r3) == true) goto L6;
            com.yy.hiyo.pk.video.business.e.a.f((int) r3);
            com.yy.base.logger.m.d("FTPK_PkData", "reqCancelMatch error code=" + r3 + ", reason=" + r5, new Object[0]);
            return;
        }
    }

    public static final class b extends com.yy.hiyo.proto.callback.k<CancelInviteRes> {
        final /* synthetic */ long g;

        b(long r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((CancelInviteRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r10, int r11) {
            super.u(r10, r11);
            if (r11 == RetCode.ERR_Ok.getValue()) goto L5;
            com.yy.base.logger.m.l("FTPK_PkData", "cancel Pk error code=" + r11 + ", reason=" + r10, new Object[0]);
        L5:
            com.yy.appbase.h.a.a("showpk/cancelInvite", System.currentTimeMillis() - this.g, false, r11);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((CancelInviteRes) r1, r2, r4);
        }

        public void x(@NotNull CancelInviteRes r9, long r10, @Nullable String r12) {
            Intrinsics.checkNotNullParameter(r9, CrashHianalyticsData.MESSAGE);
            super.w(r9, r10, r12);
            if (((int) r10) == RetCode.ERR_Ok.getValue()) goto L5;
            com.yy.base.logger.m.l("FTPK_PkData", "cancel Pk error code=" + r10 + ", reason=" + r12, new Object[0]);
        L5:
            com.yy.appbase.h.a.a("showpk/cancelInvite", System.currentTimeMillis() - this.g, q(r10), r10);
        }
    }

    public static final class c extends com.yy.hiyo.proto.callback.k<ExitPkRes> {
        final /* synthetic */ com.yy.appbase.callback.b<Boolean> g;
        final /* synthetic */ long h;

        c(com.yy.appbase.callback.b<Boolean> r1, long r2) {
            this.g = r1;
            this.h = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((ExitPkRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r10, int r11) {
            super.u(r10, r11);
            com.yy.base.logger.m.l("FTPK_PkData", "exit Pk error code=" + r11 + ", reason=" + r10, new Object[0]);
            com.yy.appbase.callback.b<Boolean> r0 = this.g;
            if (r0 == null) goto L5;
            r0.W8(r11, r10, new Object[0]);
        L5:
            com.yy.appbase.h.a.a("showpk/exitPk", System.currentTimeMillis() - this.h, false, r11);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((ExitPkRes) r1, r2, r4);
        }

        public void x(@NotNull ExitPkRes r9, long r10, @Nullable String r12) {
            Intrinsics.checkNotNullParameter(r9, CrashHianalyticsData.MESSAGE);
            super.w(r9, r10, r12);
            int r11 = (int) r10;
            if (r11 == RetCode.ERR_Ok.getValue()) goto L7;
            com.yy.base.logger.m.l("FTPK_PkData", "exit Pk error code=" + r10 + ", reason=" + r12, new Object[0]);
            com.yy.appbase.callback.b<Boolean> r0 = this.g;
            if (r0 == null) goto L10;
            r0.W8(r11, r12, new Object[0]);
        L10:
            com.yy.appbase.h.a.a("showpk/exitPk", System.currentTimeMillis() - this.h, q(r10), r10);
            return;
        L7:
            com.yy.appbase.callback.b<Boolean> r13 = this.g;
            if (r13 == null) goto L10;
            r13.O1(Boolean.TRUE, new Object[0]);
            goto L10
        }
    }

    public static final class d implements a0 {
        final /* synthetic */ t<com.yy.hiyo.pk.video.data.entity.h> a;
        final /* synthetic */ PkPreviewModelImpl b;
        final /* synthetic */ GetPkConfigRes c;
        final /* synthetic */ boolean d;
        final /* synthetic */ boolean f;

        d(t<com.yy.hiyo.pk.video.data.entity.h> r1, PkPreviewModelImpl r2, GetPkConfigRes r3, boolean r4, boolean r5) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.f = r5;
        }

        @Override // com.yy.appbase.service.callback.a0
        public void a(int r7, @Nullable String r8, @Nullable String r9) {
            com.yy.base.logger.m.l("FTPK_PkData", "getUserInfos is Empty!", new Object[0]);
            t<com.yy.hiyo.pk.video.data.entity.h> r10 = this.a;
            r10.q(PkPreviewModelImpl.e0(this.b, r10.f(), this.c, null, this.d, this.f));
        }

        @Override // com.yy.appbase.service.callback.a0
        public void b(int r7, @Nullable List<UserInfoKS> r8) {
            if (r8 != null) goto L4;
        L6:
            com.yy.base.logger.m.l("FTPK_PkData", "getUserInfo is Empty!", new Object[0]);
            return;
        L4:
            if ((!r8.isEmpty()) == false) goto L6;
            t<com.yy.hiyo.pk.video.data.entity.h> r9 = this.a;
            r9.q(PkPreviewModelImpl.e0(this.b, r9.f(), this.c, r8, this.d, this.f));
        }

        @Override // com.yy.appbase.service.callback.a0
        public /* synthetic */ int id() {
            return z.a(this);
        }
    }

    public static final class e extends com.yy.hiyo.proto.callback.k<InvitePkRes> {
        final /* synthetic */ com.yy.hiyo.pk.video.data.model.e g;
        final /* synthetic */ long h;

        e(com.yy.hiyo.pk.video.data.model.e r1, long r2) {
            this.g = r1;
            this.h = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((InvitePkRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r12, int r13) {
            super.u(r12, r13);
            long r9 = r13;
            this.g.a(r9, r12, 0, 0, "");
            com.yy.base.logger.m.l("FTPK_PkData", "invite Pk error code=" + r13 + ", reason=" + r12, new Object[0]);
            com.yy.appbase.h.a.a("showpk/invitePk", System.currentTimeMillis() - this.h, false, r9);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((InvitePkRes) r1, r2, r4);
        }

        public void x(@NotNull InvitePkRes r11, long r12, @Nullable String r14) {
            Intrinsics.checkNotNullParameter(r11, CrashHianalyticsData.MESSAGE);
            super.w(r11, r12, r14);
            com.yy.hiyo.pk.video.data.model.e r1 = this.g;
            Long r0 = r11.ttl;
            Intrinsics.checkNotNullExpressionValue(r0, "message.ttl");
            long r5 = r0.longValue();
            Long r2 = r11.timestamp;
            Intrinsics.checkNotNullExpressionValue(r2, "message.timestamp");
            r1.a(r12, r14, r5, r2.longValue(), r11.pk_id);
            if (((int) r12) == RetCode.ERR_Ok.getValue()) goto L5;
            com.yy.base.logger.m.l("FTPK_PkData", "invite Pk error code=" + r12 + ", reason=" + r14, new Object[0]);
        L5:
            com.yy.appbase.h.a.a("showpk/invitePk", System.currentTimeMillis() - this.h, q(r12), r12);
        }
    }

    public static final class f extends com.yy.hiyo.proto.callback.k<BatchGetStageInfoRes> {
        final /* synthetic */ Function1<List<StageLv>, Unit> g;

        /* JADX WARN: Multi-variable type inference failed */
        f(Function1<? super List<StageLv>, Unit> r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((BatchGetStageInfoRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            super.u(r3, r4);
            com.yy.base.logger.m.d("FTPK_PkData", "reqBatchGetStageInfo fail, code:" + r4 + ", msg:" + r3, new Object[0]);
            this.g.invoke(null);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((BatchGetStageInfoRes) r1, r2, r4);
        }

        public void x(@NotNull BatchGetStageInfoRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, "res");
            super.w(r2, r3, r5);
            if (r.u(r3) == false) goto L5;
            this.g.invoke(r2.stages);
            return;
        L5:
            com.yy.base.logger.m.d("FTPK_PkData", "reqBatchGetStageInfo fail, code:" + r3 + ", msg:" + r5, new Object[0]);
            this.g.invoke(null);
        }
    }

    public static final class g extends com.yy.hiyo.proto.callback.k<MatchRes> {
        final /* synthetic */ com.yy.appbase.callback.b<Long> g;

        g(com.yy.appbase.callback.b<Long> r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((MatchRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r4, int r5) {
            super.u(r4, r5);
            this.g.W8(r5, r4, new Object[0]);
            com.yy.base.logger.m.d("FTPK_PkData", "reqMatch error code=" + r5 + ", reason=" + r4, new Object[0]);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((MatchRes) r1, r2, r4);
        }

        public void x(@NotNull MatchRes r4, long r5, @Nullable String r7) {
            Intrinsics.checkNotNullParameter(r4, "res");
            super.w(r4, r5, r7);
            if (r.u(r5) == true) goto L5;
            com.yy.base.logger.m.d("FTPK_PkData", "reqMatch error code=" + r5 + ", reason=" + r7, new Object[0]);
            this.g.W8((int) r5, r7, new Object[0]);
            return;
        L5:
            this.g.O1(r4.wait, new Object[0]);
        }
    }

    public static final class h extends com.yy.hiyo.proto.callback.k<PkExplainRes> {
        final /* synthetic */ Function1<List<Explain>, Unit> g;

        /* JADX WARN: Multi-variable type inference failed */
        h(Function1<? super List<Explain>, Unit> r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((PkExplainRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            super.u(r3, r4);
            com.yy.base.logger.m.d("FTPK_PkData", "reqPkExplain fail, code:" + r4 + ", msg:" + r3, new Object[0]);
            this.g.invoke(null);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((PkExplainRes) r1, r2, r4);
        }

        public void x(@NotNull PkExplainRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, "res");
            super.w(r2, r3, r5);
            if (r.u(r3) == false) goto L5;
            this.g.invoke(r2.texts);
            return;
        L5:
            com.yy.base.logger.m.d("FTPK_PkData", "reqPkExplain fail, code:" + r3 + ", msg:" + r5, new Object[0]);
            this.g.invoke(null);
        }
    }

    @SourceDebugExtension
    public static final class i extends com.yy.hiyo.proto.callback.k<PkRecordRes> {
        final /* synthetic */ Function2<com.yy.hiyo.pk.video.data.entity.i, List<com.yy.hiyo.pk.video.data.entity.j>, Unit> g;

        /* JADX WARN: Multi-variable type inference failed */
        i(Function2<? super com.yy.hiyo.pk.video.data.entity.i, ? super List<com.yy.hiyo.pk.video.data.entity.j>, Unit> r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((PkRecordRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            super.u(r3, r4);
            com.yy.base.logger.m.d("FTPK_PkData", "reqPkHistoryRecord fail, code:" + r4 + ", msg:" + r3, new Object[0]);
            this.g.invoke(null, null);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((PkRecordRes) r1, r2, r4);
        }

        public void x(@NotNull PkRecordRes r19, long r20, @Nullable String r22) {
            Intrinsics.checkNotNullParameter(r19, "res");
            super.w(r19, r20, r22);
            if (r.u(r20) == false) goto L9;
            Long r3 = r19.history_pk;
            Intrinsics.checkNotNullExpressionValue(r3, "res.history_pk");
            long r4 = r3.longValue();
            Float r5 = r19.history_rate;
            Intrinsics.checkNotNullExpressionValue(r5, "res.history_rate");
            float r6 = r5.floatValue();
            Long r7 = r19.cur_pk;
            Intrinsics.checkNotNullExpressionValue(r7, "res.cur_pk");
            long r8 = r7.longValue();
            Float r9 = r19.cur_rate;
            Intrinsics.checkNotNullExpressionValue(r9, "res.cur_rate");
            com.yy.hiyo.pk.video.data.entity.i r2 = new com.yy.hiyo.pk.video.data.entity.i(r4, r6, r8, r9.floatValue());
            ArrayList r10 = new ArrayList();
            List<Competitor> r11 = r19.records;
            Intrinsics.checkNotNullExpressionValue(r11, "res.records");
            Iterator<T> r12 = r11.iterator();
        L6:
            if (r12.hasNext() == false) goto L8;
            Competitor r13 = (Competitor) r12.next();
            UserInfo r14 = r19.my_info;
            Intrinsics.checkNotNullExpressionValue(r14, "res.my_info");
            UserInfo r15 = r13.user;
            Intrinsics.checkNotNullExpressionValue(r15, "it.user");
            Integer r16 = r13.res;
            Intrinsics.checkNotNullExpressionValue(r16, "it.res");
            int r17 = r16.intValue();
            Long r18 = r13.power;
            Intrinsics.checkNotNullExpressionValue(r18, "it.power");
            long r110 = r18.longValue();
            Long r21 = r13.extra;
            Intrinsics.checkNotNullExpressionValue(r21, "it.extra");
            long r111 = r21.longValue();
            Integer r23 = r13.typ;
            Intrinsics.checkNotNullExpressionValue(r23, "it.typ");
            int r112 = r23.intValue();
            Long r24 = r13.create_time;
            Intrinsics.checkNotNullExpressionValue(r24, "it.create_time");
            r10.add(new com.yy.hiyo.pk.video.data.entity.j(r14, r15, r17, r110, r111, r112, r24.longValue()));
            goto L6
        L8:
            this.g.invoke(r2, r10);
            return;
        L9:
            com.yy.base.logger.m.d("FTPK_PkData", "reqPkHistoryRecord fail, code:" + r20 + ", msg:" + r22, new Object[0]);
            this.g.invoke(null, null);
        }
    }

    @SourceDebugExtension
    public static final class j extends com.yy.hiyo.proto.callback.k<StageRewardsRes> {
        final /* synthetic */ PkPreviewModelImpl g;
        final /* synthetic */ Function1<List<n>, Unit> h;

        /* JADX WARN: Multi-variable type inference failed */
        j(PkPreviewModelImpl r1, Function1<? super List<n>, Unit> r2) {
            this.g = r1;
            this.h = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((StageRewardsRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            super.u(r3, r4);
            com.yy.base.logger.m.d("FTPK_PkData", "reqPkStageRewards fail, code:" + r4 + ", msg:" + r3, new Object[0]);
            this.h.invoke(null);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((StageRewardsRes) r1, r2, r4);
        }

        public void x(@NotNull StageRewardsRes r3, long r4, @Nullable String r6) {
            Intrinsics.checkNotNullParameter(r3, "res");
            super.w(r3, r4, r6);
            if (r.u(r4) == false) goto L15;
            ArrayMap r5 = new ArrayMap();
            ArrayList r7 = new ArrayList();
            List<StageReward> r8 = r3.stage_rewards;
            Intrinsics.checkNotNullExpressionValue(r8, "res.stage_rewards");
            Iterator<T> r9 = r8.iterator();
        L6:
            if (r9.hasNext() == false) goto L14;
            StageReward r10 = (StageReward) r9.next();
            if (r5.containsKey(r10.stage) == true) goto L10;
            r5.put(r10.stage, new ArrayList());
        L10:
            List r0 = (List) r5.get(r10.stage);
            if (r0 == null) goto L13;
            Intrinsics.checkNotNullExpressionValue(r10, "it");
            r0.add(r10);
        L13:
            List<Reward> r11 = r10.reward;
            Intrinsics.checkNotNullExpressionValue(r11, "it.reward");
            r7.addAll(r11);
            goto L6
        L14:
            PkPreviewModelImpl.a0(this.g, r5, r7, this.h);
            return;
        L15:
            com.yy.base.logger.m.d("FTPK_PkData", "reqPkStageRewards fail, code:" + r4 + ", msg:" + r6, new Object[0]);
            this.h.invoke(null);
        }
    }

    public static final class k extends com.yy.hiyo.proto.callback.k<GetPkConfigRes> {
        final /* synthetic */ PkPreviewModelImpl g;
        final /* synthetic */ t<com.yy.hiyo.pk.video.data.entity.h> h;
        final /* synthetic */ boolean i;
        final /* synthetic */ boolean j;
        final /* synthetic */ long k;

        k(PkPreviewModelImpl r1, t<com.yy.hiyo.pk.video.data.entity.h> r2, boolean r3, boolean r4, long r5) {
            this.g = r1;
            this.h = r2;
            this.i = r3;
            this.j = r4;
            this.k = r5;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetPkConfigRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r10, int r11) {
            super.u(r10, r11);
            t<com.yy.hiyo.pk.video.data.entity.h> r0 = this.h;
            r0.q(PkPreviewModelImpl.e0(this.g, r0.f(), null, null, this.i, this.j));
            com.yy.base.logger.m.l("FTPK_PkData", "getPkConfigInfo error code=" + r11 + ", reason=" + r10, new Object[0]);
            com.yy.appbase.h.a.a("showpk/getPkConfig", System.currentTimeMillis() - this.k, false, (long) r11);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetPkConfigRes) r1, r2, r4);
        }

        public void x(@NotNull GetPkConfigRes r9, long r10, @Nullable String r12) {
            Intrinsics.checkNotNullParameter(r9, CrashHianalyticsData.MESSAGE);
            super.w(r9, r10, r12);
            PkPreviewModelImpl.d0(this.g, this.h, r9, this.i, this.j);
            if (((int) r10) == RetCode.ERR_Ok.getValue()) goto L5;
            com.yy.base.logger.m.l("FTPK_PkData", "getPkConfigInfo error code=" + r10 + ", reason=" + r12, new Object[0]);
        L5:
            com.yy.appbase.h.a.a("showpk/getPkConfig", System.currentTimeMillis() - this.k, q(r10), r10);
        }
    }

    public static final class l extends com.yy.hiyo.proto.callback.k<GetPkInfoRes> {
        final /* synthetic */ PkPreviewModelImpl g;
        final /* synthetic */ com.yy.hiyo.pk.video.data.model.g h;
        final /* synthetic */ long i;

        l(PkPreviewModelImpl r1, com.yy.hiyo.pk.video.data.model.g r2, long r3) {
            this.g = r1;
            this.h = r2;
            this.i = r3;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetPkInfoRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r10, int r11) {
            super.u(r10, r11);
            com.yy.base.logger.m.l("FTPK_PkData", "sendPkRoomInfoRequest error code=" + r11 + ", reason=" + r10, new Object[0]);
            com.yy.appbase.h.a.a("showpk/getPkInfo", System.currentTimeMillis() - this.i, false, (long) r11);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetPkInfoRes) r1, r2, r4);
        }

        public void x(@NotNull GetPkInfoRes r11, long r12, @Nullable String r14) {
            Intrinsics.checkNotNullParameter(r11, CrashHianalyticsData.MESSAGE);
            super.w(r11, r12, r14);
            if (((int) r12) != RetCode.ERR_Ok.getValue()) goto L32;
            String r15 = r11.pk_phase_info.pk_id;
            if (PkPreviewModelImpl.b0(this.g) != null) goto L7;
        L9:
            Integer r0 = r11.connect_info.status;
            int r5 = ConnectStatus.CONNECT_STATUS_CONNECTING.getValue();
            if (r0 != null) goto L13;
        L29:
            com.yy.hiyo.pk.video.data.model.g r13 = this.h;
            if (r13 == null) goto L36;
            r13.a(r12, false);
        L36:
            com.yy.appbase.h.a.a("showpk/getPkInfo", System.currentTimeMillis() - this.i, q(r12), r12);
            return;
        L13:
            if (r0.intValue() != r5) goto L29;
            Long r1 = r11.connect_info.uid;
            Intrinsics.checkNotNullExpressionValue(r1, "message.connect_info.uid");
            if (r1.longValue() <= 0) goto L29;
            Long r2 = r11.connect_info.other_uid;
            Intrinsics.checkNotNullExpressionValue(r2, "message.connect_info.other_uid");
            if (r2.longValue() <= 0) goto L29;
            com.yy.base.logger.m.l("FTPK_PkData", "sendPkRoomInfoRequest 模拟单播数据变化 pkId " + r15 + "，phase=" + r11.pk_phase_info.phase, new Object[0]);
            if (TextUtils.isEmpty(r15) == false) goto L25;
            Integer r3 = r11.pk_phase_info.phase;
            int r4 = EPhase.EPHASE_PK_NOSTART.getValue();
            if (r3 != null) goto L24;
        L26:
            com.yy.hiyo.pk.video.data.model.g r16 = this.h;
            if (r16 == null) goto L36;
            r16.a(r12, true);
            goto L36
        L24:
            if (r3.intValue() != r4) goto L26;
        L25:
            PkPreviewModelImpl r6 = this.g;
            Intrinsics.checkNotNullExpressionValue(r15, "pkId");
            ConnectInfo r17 = r11.connect_info;
            Intrinsics.checkNotNullExpressionValue(r17, "message.connect_info");
            r6.e(PkPreviewModelImpl.Z(r6, r15, r17));
            goto L26
        L7:
            if (TextUtils.isEmpty(r15) == true) goto L9;
            com.yy.hiyo.pk.video.data.model.d r7 = PkPreviewModelImpl.b0(this.g);
            Intrinsics.e(r7);
            Intrinsics.checkNotNullExpressionValue(r15, "pkId");
            PkPhaseInfo r8 = r11.pk_phase_info;
            Intrinsics.checkNotNullExpressionValue(r8, "message.pk_phase_info");
            ConnectInfo r9 = r11.connect_info;
            Intrinsics.checkNotNullExpressionValue(r9, "message.connect_info");
            r7.a(r15, r8, r9);
            goto L9
        L32:
            com.yy.hiyo.pk.video.data.model.g r18 = this.h;
            if (r18 == null) goto L35;
            r18.a(r12, false);
        L35:
            com.yy.base.logger.m.l("FTPK_PkData", "sendPkRoomInfoRequest error code=" + r12 + ", reason=" + r14, new Object[0]);
            goto L36
        }
    }

    public static final class m extends com.yy.hiyo.proto.callback.k<SwitchMatchInviteRes> {
        m() {
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((SwitchMatchInviteRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            super.u(r3, r4);
            com.yy.base.logger.m.d("FTPK_PkData", "switchMatchStatus error code=" + r4 + ", reason=" + r3, new Object[0]);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((SwitchMatchInviteRes) r1, r2, r4);
        }

        public void x(@NotNull SwitchMatchInviteRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, "res");
            super.w(r2, r3, r5);
            if (r.u(r3) == true) goto L6;
            com.yy.base.logger.m.d("FTPK_PkData", "switchMatchStatus error code=" + r3 + ", reason=" + r5, new Object[0]);
            return;
        }
    }

    public PkPreviewModelImpl() {
        this.a = kotlin.k.b(PkPreviewModelImpl$mInviteNotifyData$2.INSTANCE);
        this.b = kotlin.k.b(PkPreviewModelImpl$mPkPreviewConfig$2.INSTANCE);
        this.c = kotlin.k.b(PkPreviewModelImpl$mPkSearchConfig$2.INSTANCE);
        this.d = kotlin.k.b(PkPreviewModelImpl$mConnectStatusData$2.INSTANCE);
        this.e = kotlin.k.b(PkPreviewModelImpl$mActivityData$2.INSTANCE);
        this.f = kotlin.k.b(PkPreviewModelImpl$mLinkMicStatusData$2.INSTANCE);
        this.g = kotlin.k.b(PkPreviewModelImpl$mAnchorActData$2.INSTANCE);
        this.h = kotlin.k.b(PkPreviewModelImpl$mPkLevelData$2.INSTANCE);
        this.i = kotlin.k.b(PkPreviewModelImpl$mPkLevelUpgradeData$2.INSTANCE);
        this.m = kotlin.k.b(PkPreviewModelImpl$mCachePkPreviewConfigs$2.INSTANCE);
    }

    public static final /* synthetic */ ConnectNotify Z(PkPreviewModelImpl r0, String r1, ConnectInfo r2) {
        return r0.f0(r1, r2);
    }

    public static final /* synthetic */ void a0(PkPreviewModelImpl r0, ArrayMap r1, List r2, Function1 r3) {
        r0.g0(r1, r2, r3);
    }

    public static final /* synthetic */ com.yy.hiyo.pk.video.data.model.d b0(PkPreviewModelImpl r0) {
        return r0.l;
    }

    public static final /* synthetic */ t c0(PkPreviewModelImpl r0) {
        return r0.n0();
    }

    public static final /* synthetic */ void d0(PkPreviewModelImpl r0, t r1, GetPkConfigRes r2, boolean r3, boolean r4) {
        r0.r0(r1, r2, r3, r4);
    }

    public static final /* synthetic */ com.yy.hiyo.pk.video.data.entity.h e0(PkPreviewModelImpl r0, com.yy.hiyo.pk.video.data.entity.h r1, GetPkConfigRes r2, List r3, boolean r4, boolean r5) {
        return r0.t0(r1, r2, r3, r4, r5);
    }

    private final ConnectNotify f0(String r4, ConnectInfo r5) {
        ConnectNotify r6 = new ConnectNotify.Builder().uid(r5.uid).cid(r5.cid).otherUID(r5.other_uid).otherCID(r5.other_cid).connected(Boolean.TRUE).timestamp(Long.valueOf(System.currentTimeMillis())).trigger_cid(r5.cid).pkID(r4).build();
        Intrinsics.checkNotNullExpressionValue(r6, "Builder()\n            .u…kId)\n            .build()");
        return r6;
    }

    private final void g0(final ArrayMap<Long, List<StageReward>> r3, List<Reward> r4, final Function1<? super List<n>, Unit> r5) {
        PkDataManager.f.b().d(r4, new PkPreviewModelImpl$fetchRewards$1(r3, r5));
    }

    private final t<ActivityEntry> h0() {
        return (t) this.e.getValue();
    }

    private final t<PKAnchorEntranceNotify> i0() {
        return (t) this.g.getValue();
    }

    private final Map<Long, com.yy.hiyo.pk.video.data.entity.h> j0() {
        return (Map) this.m.getValue();
    }

    private final t<com.yy.hiyo.pk.video.data.entity.b> k0() {
        return (t) this.d.getValue();
    }

    private final t<com.yy.hiyo.pk.video.data.entity.c> l0() {
        return (t) this.a.getValue();
    }

    private final t<ConnectNotify> m0() {
        return (t) this.f.getValue();
    }

    private final t<com.yy.hiyo.pk.video.data.entity.d> n0() {
        return (t) this.h.getValue();
    }

    private final t<com.yy.hiyo.pk.video.data.entity.e> o0() {
        return (t) this.i.getValue();
    }

    private final t<com.yy.hiyo.pk.video.data.entity.h> p0() {
        return (t) this.b.getValue();
    }

    private final t<com.yy.hiyo.pk.video.data.entity.h> q0() {
        return (t) this.c.getValue();
    }

    private final void r0(t<com.yy.hiyo.pk.video.data.entity.h> r10, GetPkConfigRes r11, boolean r12, boolean r13) {
        if (com.yy.base.utils.r.f(r11.users) == false) goto L6;
        r10.q(t0(r10.f(), r11, null, r12, r13));
        return;
    L6:
        ArrayList r0 = new ArrayList();
        List<PkUserInfo> r1 = r11.users;
        Intrinsics.checkNotNullExpressionValue(r1, "pkConfigRes.users");
        Iterator<T> r2 = r1.iterator();
    L8:
        if (r2.hasNext() == false) goto L12;
        PkUserInfo r3 = (PkUserInfo) r2.next();
        if (r3 == null) goto L8;
        Long r4 = r3.uid;
        Intrinsics.checkNotNullExpressionValue(r4, "pkUserInfo.uid");
        r0.add(r4);
        goto L8
    L12:
        ((com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class)).z(r0, new d(r10, this, r11, r12, r13));
    }

    private final int s0(long r5, List<PkUserInfo> r7) {
        Iterator<T> r8 = r7.iterator();
    L4:
        if (r8.hasNext() == false) goto L15;
        PkUserInfo r0 = (PkUserInfo) r8.next();
        if (r0 == null) goto L4;
        Long r1 = r0.uid;
        if (r1 == null) goto L4;
        if (r5 != r1.longValue()) goto L4;
        Integer r6 = r0.pk_status;
        Intrinsics.checkNotNullExpressionValue(r6, "pkUserInfo.pk_status");
        return r6.intValue();
    L15:
        return UserPkStatus.USER_PKSTATUS_NONE.getValue();
    }

    private final com.yy.hiyo.pk.video.data.entity.h t0(com.yy.hiyo.pk.video.data.entity.h r24, GetPkConfigRes r25, List<UserInfoKS> r26, boolean r27, boolean r28) {
        if (r25 == null) goto L50;
        ArrayList r6 = new ArrayList();
        if (r26 == null) goto L21;
        Iterator<T> r3 = r26.iterator();
    L8:
        if (r3.hasNext() == false) goto L21;
        UserInfoKS r4 = (UserInfoKS) r3.next();
        long r7 = r4.uid;
        String r9 = r4.nick;
        if (r9 != null) goto L12;
        r9 = "";
    L12:
        Intrinsics.checkNotNullExpressionValue(r9, "it.nick ?: \"\"");
        String r11 = r4.avatar;
        if (r11 != null) goto L15;
        String r19 = "";
    L16:
        long r12 = r4.uid;
        List<PkUserInfo> r13 = r25.users;
        Intrinsics.checkNotNullExpressionValue(r13, "response.users");
        int r20 = s0(r12, r13);
        String r14 = r4.country;
        if (r14 != null) goto L19;
        String r21 = "";
    L20:
        String r18 = r9;
        r6.add(new PkUserData(r7, r18, r19, r20, r21, String.valueOf(r4.vid)));
        goto L8
    L19:
        Intrinsics.checkNotNullExpressionValue(r14, "it.country ?: \"\"");
        r21 = r14;
        goto L20
    L15:
        Intrinsics.checkNotNullExpressionValue(r11, "it.avatar ?: \"\"");
        r19 = r11;
    L21:
        if (r28 == false) goto L41;
        List<PkUserInfo> r5 = r25.users;
        Intrinsics.checkNotNullExpressionValue(r5, "pkConfigRes.users");
        Iterator<T> r8 = r5.iterator();
    L24:
        if (r8.hasNext() == false) goto L41;
        PkUserInfo r10 = (PkUserInfo) r8.next();
        Iterator r15 = r6.iterator();
    L27:
        if (r15.hasNext() == false) goto L37;
        Object r16 = r15.next();
        Long r17 = r10.uid;
        long r110 = ((PkUserData) r16).getUid();
        if (r17 != null) goto L32;
    L34:
        boolean r22 = false;
    L35:
        if (r22 == false) goto L27;
    L38:
        PkUserData r23 = (PkUserData) r16;
        if (r23 == null) goto L24;
        String r29 = r10.cid;
        Intrinsics.checkNotNullExpressionValue(r29, "pkUserInfo.cid");
        r23.setCid(r29);
        String r30 = r10.room_avatar;
        Intrinsics.checkNotNullExpressionValue(r30, "pkUserInfo.room_avatar");
        r23.setRoomAvatar(r30);
        String r31 = r10.room_name;
        Intrinsics.checkNotNullExpressionValue(r31, "pkUserInfo.room_name");
        r23.setName(r31);
        String r32 = r10.vcid;
        Intrinsics.checkNotNullExpressionValue(r32, "pkUserInfo.vcid");
        r23.setVcid(r32);
        r23.setCarousel(true);
        goto L24
    L32:
        if (r17.longValue() != r110) goto L34;
        r22 = true;
        goto L35
    L37:
        r16 = null;
    L41:
        if (r24 != null) goto L43;
        Long r1 = r25.duration;
        Intrinsics.checkNotNullExpressionValue(r1, "response.duration");
        long r33 = r1.longValue();
        List<String> r34 = r25.punish_text;
        Intrinsics.checkNotNullExpressionValue(r34, "response.punish_text");
        Boolean r2 = r25.show_match_invite_switch;
        Intrinsics.checkNotNullExpressionValue(r2, "response.show_match_invite_switch");
        boolean r35 = r2.booleanValue();
        Boolean r36 = r25.enable_match_invite;
        Intrinsics.checkNotNullExpressionValue(r36, "response.enable_match_invite");
        com.yy.hiyo.pk.video.data.entity.h r111 = new com.yy.hiyo.pk.video.data.entity.h(r33, "", r34, r6, false, null, r35, r36.booleanValue(), r28, 48, null);
    L44:
        r111.j(r28);
        if (TextUtils.isEmpty(this.j) == true) goto L47;
        String r37 = this.j;
        Intrinsics.e(r37);
        r111.k(r37);
    L47:
        long r38 = this.k;
        if (r38 <= 0) goto L51;
        r111.l(r38);
    L51:
        if (r111 != null) goto L53;
        r111 = new com.yy.hiyo.pk.video.data.entity.h(300, "", new ArrayList(), null, false, null, false, false, false, 496, null);
    L53:
        r111.n(r27);
        return r111;
    L43:
        r24.p(r6);
        r111 = r24;
        goto L44
    L50:
        r111 = r24;
        goto L51
    }

    private final void u0(t<com.yy.hiyo.pk.video.data.entity.h> r9, String r10, int r11, boolean r12, boolean r13) {
        GetPkConfigReq r14 = new GetPkConfigReq.Builder().offset(Integer.valueOf(r11)).carousel(Boolean.valueOf(r13)).limit(10).search(r10).build();
        long r5 = System.currentTimeMillis();
        r.o().M(r14, new k(this, r9, r12, r13, r5));
    }

    @Override // com.yy.hiyo.pk.video.data.model.i
    public void A(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "pkId");
        CancelInviteReq r6 = new CancelInviteReq.Builder().pk_id(r5).build();
        long r0 = System.currentTimeMillis();
        r.o().M(r6, new b(r0));
    }

    @Override // com.yy.hiyo.pk.video.data.model.c
    public void B(@NotNull u<com.yy.hiyo.pk.video.data.entity.h> r2) {
        Intrinsics.checkNotNullParameter(r2, "observer");
        q0().o(r2);
    }

    @Override // com.yy.hiyo.pk.video.data.model.i
    public void D(@NotNull String r8, int r9, boolean r10, boolean r11) {
        Intrinsics.checkNotNullParameter(r8, "keyword");
        u0(q0(), r8, r9, r10, r11);
    }

    @Override // com.yy.hiyo.pk.video.data.model.i
    public void E(@NotNull String r6, @Nullable com.yy.hiyo.pk.video.data.model.g r7) {
        Intrinsics.checkNotNullParameter(r6, "cid");
        GetPkInfoReq r0 = new GetPkInfoReq.Builder().build();
        long r1 = System.currentTimeMillis();
        r.o().N(r6, r0, new l(this, r7, r1));
    }

    @Override // com.yy.hiyo.pk.video.data.model.i
    public void F(@NotNull String r2, @NotNull String r3, @NotNull String r4, @NotNull com.yy.appbase.callback.b<Long> r5) {
        Intrinsics.checkNotNullParameter(r2, "roomId");
        Intrinsics.checkNotNullParameter(r3, "punishText");
        Intrinsics.checkNotNullParameter(r4, "activityId");
        Intrinsics.checkNotNullParameter(r5, "callback");
        MatchReq r6 = new MatchReq.Builder().activity(r4).punish(r3).build();
        r.o().N(r2, r6, new g(r5));
    }

    @Override // com.yy.hiyo.pk.video.data.model.i
    public void G(@NotNull String r3, @NotNull List<Long> r4, @NotNull Function1<? super List<StageLv>, Unit> r5) {
        Intrinsics.checkNotNullParameter(r3, "cid");
        Intrinsics.checkNotNullParameter(r4, "uids");
        Intrinsics.checkNotNullParameter(r5, "callback");
        BatchGetStageInfoReq r6 = new BatchGetStageInfoReq.Builder().uids(r4).build();
        r.o().N(r3, r6, new f(r5));
    }

    @Override // com.yy.hiyo.pk.video.data.model.c
    public void H(@NotNull u<com.yy.hiyo.pk.video.data.entity.e> r3) {
        Intrinsics.checkNotNullParameter(r3, "observer");
        o0().j(PkDataManager.f.c(), r3);
    }

    @Override // com.yy.hiyo.pk.video.data.model.c
    public void I(@NotNull u<com.yy.hiyo.pk.video.data.entity.h> r3) {
        Intrinsics.checkNotNullParameter(r3, "observer");
        q0().j(PkDataManager.f.c(), r3);
    }

    @Override // com.yy.hiyo.pk.video.data.model.c
    public void J(@NotNull u<com.yy.hiyo.pk.video.data.entity.h> r2) {
        Intrinsics.checkNotNullParameter(r2, "observer");
        p0().o(r2);
    }

    @Override // com.yy.hiyo.pk.video.data.model.c
    @NotNull
    public t<com.yy.hiyo.pk.video.data.entity.h> L() {
        return p0();
    }

    @Override // com.yy.hiyo.pk.video.data.model.i
    public void M(long r2, @NotNull String r4, @NotNull String r5, long r6, @NotNull String r8, @NotNull com.yy.hiyo.pk.video.data.model.e r9) {
        Intrinsics.checkNotNullParameter(r4, "fromCid");
        Intrinsics.checkNotNullParameter(r5, "txt");
        Intrinsics.checkNotNullParameter(r8, "toCid");
        Intrinsics.checkNotNullParameter(r9, "callback");
        InvitePkReq.Builder r3 = new InvitePkReq.Builder().to_uid(Long.valueOf(r2)).from_cid(r4).to_cid(r8).punish_text(r5);
        if (r6 <= 0) goto L5;
        r3.duration(Long.valueOf(r6));
    L5:
        long r7 = System.currentTimeMillis();
        r.o().M(r3.build(), new e(r9, r7));
    }

    @Override // com.yy.hiyo.pk.video.data.model.i
    public void N(int r7, boolean r8, boolean r9) {
        u0(p0(), "", r7, r8, r9);
    }

    @Override // com.yy.hiyo.pk.video.data.model.c
    @NotNull
    public t<com.yy.hiyo.pk.video.data.entity.e> O() {
        return o0();
    }

    @Override // com.yy.hiyo.pk.video.data.model.i
    public void Q(@NotNull String r4, @NotNull final Function2<? super Boolean, ? super com.yy.hiyo.pk.video.data.entity.d, Unit> r5) {
        Intrinsics.checkNotNullParameter(r4, "cid");
        Intrinsics.checkNotNullParameter(r5, "callback");
        AnchorInfoReq r0 = new AnchorInfoReq.Builder().build();
        r.o().N(r4, r0, new PkPreviewModelImpl$reqAnchorPkLevelInfo$1(this, r5));
    }

    @Override // com.yy.hiyo.pk.video.data.model.c
    public void R(@NotNull u<com.yy.hiyo.pk.video.data.entity.c> r3) {
        Intrinsics.checkNotNullParameter(r3, "observer");
        l0().j(PkDataManager.f.c(), r3);
    }

    @Override // com.yy.hiyo.pk.video.data.model.c
    @NotNull
    public t<com.yy.hiyo.pk.video.data.entity.c> S() {
        return l0();
    }

    @Override // com.yy.hiyo.pk.video.data.model.c
    public void T(@NotNull u<ActivityEntry> r3) {
        Intrinsics.checkNotNullParameter(r3, "observer");
        h0().j(PkDataManager.f.c(), r3);
    }

    @Override // com.yy.hiyo.pk.video.data.model.c
    public void U(@NotNull String r2, long r3) {
        Intrinsics.checkNotNullParameter(r2, "txt");
        this.j = r2;
        this.k = r3;
    }

    @Override // com.yy.hiyo.pk.video.data.model.c
    @NotNull
    public t<PKAnchorEntranceNotify> W() {
        return i0();
    }

    @Override // com.yy.hiyo.pk.video.data.model.i
    public void X(boolean r3) {
        SwitchMatchInviteReq r4 = new SwitchMatchInviteReq.Builder().enable(Boolean.valueOf(r3)).build();
        r.o().M(r4, new m());
    }

    @Override // com.yy.hiyo.pk.video.data.model.a
    public void a() {
        t<com.yy.hiyo.pk.video.data.entity.c> r0 = l0();
        PkDataManager.a r1 = PkDataManager.f;
        r0.p(r1.c());
        p0().p(r1.c());
        k0().p(r1.c());
        h0().p(r1.c());
        m0().p(r1.c());
        n0().p(r1.c());
        o0().p(r1.c());
    }

    @Override // com.yy.hiyo.pk.video.data.model.i
    public void b(@NotNull PKAnchorEntranceNotify r2) {
        Intrinsics.checkNotNullParameter(r2, "pkAnchorEntrance");
        i0().n(r2);
    }

    @Override // com.yy.hiyo.pk.video.data.model.c
    @NotNull
    public t<ConnectNotify> c() {
        return m0();
    }

    @Override // com.yy.hiyo.pk.video.data.model.i
    public void d(@NotNull com.yy.hiyo.pk.video.data.entity.c r2) {
        Intrinsics.checkNotNullParameter(r2, "entity");
        l0().n(r2);
    }

    @Override // com.yy.hiyo.pk.video.data.model.i
    public void e(@NotNull ConnectNotify r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        m0().n(r2);
    }

    @Override // com.yy.hiyo.pk.video.data.model.c
    public void f(@NotNull u<com.yy.hiyo.pk.video.data.entity.d> r3) {
        Intrinsics.checkNotNullParameter(r3, "observer");
        n0().j(PkDataManager.f.c(), r3);
    }

    @Override // com.yy.hiyo.pk.video.data.model.i
    public void g(@NotNull ActivityEntry r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        h0().n(r2);
    }

    @Override // com.yy.hiyo.pk.video.data.model.c
    public void h(@NotNull u<com.yy.hiyo.pk.video.data.entity.d> r2) {
        Intrinsics.checkNotNullParameter(r2, "observer");
        n0().o(r2);
    }

    @Override // com.yy.hiyo.pk.video.data.model.c
    public void i(@NotNull u<ActivityEntry> r2) {
        Intrinsics.checkNotNullParameter(r2, "observer");
        h0().o(r2);
    }

    @Override // com.yy.hiyo.pk.video.data.model.i
    public void k(@NotNull String r4, @NotNull Function2<? super com.yy.hiyo.pk.video.data.entity.i, ? super List<com.yy.hiyo.pk.video.data.entity.j>, Unit> r5) {
        Intrinsics.checkNotNullParameter(r4, "cid");
        Intrinsics.checkNotNullParameter(r5, "callback");
        PkRecordReq r0 = new PkRecordReq.Builder().build();
        r.o().N(r4, r0, new i(r5));
    }

    @Override // com.yy.hiyo.pk.video.data.model.i
    public void n(@NotNull String r4, @NotNull ConnectInfo r5) {
        Intrinsics.checkNotNullParameter(r4, "pkId");
        Intrinsics.checkNotNullParameter(r5, "status");
        com.yy.hiyo.pk.video.data.entity.b r0 = k0().f();
        if (r0 != null) goto L5;
    L8:
        k0().q(new com.yy.hiyo.pk.video.data.entity.b(r4, r5));
        return;
    L5:
        if (Intrinsics.c(r0.a().status, r5.status) == false) goto L8;
        if (Intrinsics.c(r4, r0.b()) == false) goto L8;
    }

    @Override // com.yy.hiyo.pk.video.data.model.c
    @NotNull
    public t<ActivityEntry> o() {
        return h0();
    }

    @Override // com.yy.hiyo.pk.video.data.model.i
    public void q(@NotNull String r4, @NotNull Function1<? super List<Explain>, Unit> r5) {
        Intrinsics.checkNotNullParameter(r4, "cid");
        Intrinsics.checkNotNullParameter(r5, "callback");
        PkExplainReq r0 = new PkExplainReq.Builder().build();
        r.o().N(r4, r0, new h(r5));
    }

    @Override // com.yy.hiyo.pk.video.data.model.c
    @NotNull
    public t<com.yy.hiyo.pk.video.data.entity.d> r() {
        return n0();
    }

    @Override // com.yy.hiyo.pk.video.data.model.i
    public void s(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "roomId");
        CancelMatchReq r0 = new CancelMatchReq.Builder().build();
        r.o().N(r4, r0, new a());
    }

    @Override // com.yy.hiyo.pk.video.data.model.c
    public void t(@NotNull u<com.yy.hiyo.pk.video.data.entity.h> r3) {
        Intrinsics.checkNotNullParameter(r3, "observer");
        p0().j(PkDataManager.f.c(), r3);
    }

    @Override // com.yy.hiyo.pk.video.data.model.i
    public void u(@NotNull String r4, @NotNull Function1<? super List<n>, Unit> r5) {
        Intrinsics.checkNotNullParameter(r4, "cid");
        Intrinsics.checkNotNullParameter(r5, "callback");
        StageRewardsReq r0 = new StageRewardsReq.Builder().build();
        r.o().N(r4, r0, new j(this, r5));
    }

    @Override // com.yy.hiyo.pk.video.data.model.c
    @NotNull
    public t<com.yy.hiyo.pk.video.data.entity.h> v() {
        return q0();
    }

    public void v0(@NotNull com.yy.hiyo.pk.video.data.model.d r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        this.l = r2;
    }

    @Override // com.yy.hiyo.pk.video.data.model.i
    public void w(@NotNull String r5, @Nullable String r6, @Nullable com.yy.appbase.callback.b<Boolean> r7) {
        Intrinsics.checkNotNullParameter(r5, "roomId");
        ExitPkReq r8 = new ExitPkReq.Builder().pk_id(r6).build();
        long r0 = System.currentTimeMillis();
        r.o().N(r5, r8, new c(r7, r0));
    }

    @Override // com.yy.hiyo.pk.video.data.model.c
    @Nullable
    public synchronized com.yy.hiyo.pk.video.data.entity.h y(long r3) {
        monitor-enter(this);
    L11:
        th = move-exception;
        throw th;
    L4:
        if (j0().containsKey(Long.valueOf(r3)) == true) goto L6;
        com.yy.hiyo.pk.video.data.entity.h r4 = j0().remove(Long.valueOf(r3));     // Catch: Throwable -> L11
        monitor-exit(this);
        return r4;
    L6:
        monitor-exit(this);
        return null;
    }

    @Override // com.yy.hiyo.pk.video.data.model.c
    public void z(@NotNull u<com.yy.hiyo.pk.video.data.entity.c> r2) {
        Intrinsics.checkNotNullParameter(r2, "observer");
        l0().o(r2);
    }
}
