package com.yy.hiyo.channel.plugins.radio.service;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.h0;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.channel.anchorfansclub.FansClubServiceData;
import com.yy.hiyo.channel.base.bean.fansgroup.FansBadgeBean;
import com.yy.hiyo.proto.r;
import com.yy.webservice.WebEnvSettings;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.fans_club.Badge;
import net.ihago.money.api.fans_club.BadgeAttachReq;
import net.ihago.money.api.fans_club.BadgeAttachRsp;
import net.ihago.money.api.fans_club.BadgeConfigReq;
import net.ihago.money.api.fans_club.BadgeConfigRsp;
import net.ihago.money.api.fans_club.Club;
import net.ihago.money.api.fans_club.ECode;
import net.ihago.money.api.fans_club.Fans;
import net.ihago.money.api.fans_club.FansClubPushMsg;
import net.ihago.money.api.fans_club.FansInfoReq;
import net.ihago.money.api.fans_club.FansInfoRsp;
import net.ihago.money.api.fans_club.GetAllBadgesByUIDV2Req;
import net.ihago.money.api.fans_club.GetAllBadgesByUIDV2Rsp;
import net.ihago.money.api.fans_club.GetBadgesAttachedReq;
import net.ihago.money.api.fans_club.GetBadgesAttachedRsp;
import net.ihago.money.api.fans_club.LiveInfoReq;
import net.ihago.money.api.fans_club.LiveInfoRsp;
import net.ihago.money.api.fans_club.LvConfigReq;
import net.ihago.money.api.fans_club.LvConfigRsp;
import net.ihago.money.api.fans_club.ProfileReq;
import net.ihago.money.api.fans_club.ProfileRsp;
import net.ihago.money.api.fans_club.StarBadgeConf;
import net.ihago.money.api.fans_club.UCenterReq;
import net.ihago.money.api.fans_club.UCenterRsp;
import net.ihago.money.api.fans_club.Uri;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class FansClubServiceImpl implements com.yy.hiyo.channel.anchorfansclub.b, t {

    @NotNull
    public static final a k = null;

    @NotNull
    private final kotlin.j a;

    @Nullable
    private com.yy.hiyo.channel.plugins.radio.service.a b;

    @NotNull
    private final androidx.collection.f<Long, com.yy.hiyo.channel.base.bean.fansgroup.a> c;

    @NotNull
    private final HashMap<Integer, com.yy.hiyo.channel.base.bean.fansgroup.b> d;

    @NotNull
    private final HashMap<Integer, com.yy.hiyo.channel.base.bean.fansgroup.d> f;
    private boolean g;
    private boolean h;

    @Nullable
    private com.yy.hiyo.channel.plugins.radio.service.j i;

    @NotNull
    private final c j;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.appbase.callback.b<UCenterRsp> {
        final /* synthetic */ Function1<Boolean, Unit> a;
        final /* synthetic */ FansClubServiceImpl b;

        /* JADX WARN: Multi-variable type inference failed */
        b(Function1<? super Boolean, Unit> r1, FansClubServiceImpl r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(UCenterRsp r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            this.a.invoke(Boolean.FALSE);
        }

        public void a(@Nullable UCenterRsp r1, @NotNull Object... r2) {
            Intrinsics.checkNotNullParameter(r2, "ext");
            Function1<Boolean, Unit> r3 = this.a;
            com.yy.hiyo.channel.plugins.radio.service.a r4 = FansClubServiceImpl.e(this.b);
            if (r4 == null) goto L5;
            boolean r5 = r4.a();
        L6:
            r3.invoke(Boolean.valueOf(r5));
            return;
        L5:
            r5 = false;
            goto L6
        }
    }

    @SourceDebugExtension
    public static final class c implements com.yy.hiyo.proto.callback.f<FansClubPushMsg> {
        final /* synthetic */ FansClubServiceImpl a;

        c(FansClubServiceImpl r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ long Yz() {
            return com.yy.hiyo.proto.notify.a.c(this);
        }

        public void a(@NotNull FansClubPushMsg r12) {
            Intrinsics.checkNotNullParameter(r12, "notify");
            Integer r0 = r12.uri;
            int r1 = Uri.UriFansClubJoin.getValue();
            if (r0 != null) goto L6;
        L10:
            int r2 = Uri.UriFansClubQuit.getValue();
            if (r0 != null) goto L14;
            return;
        L14:
            if (r0.intValue() != r2) goto L39;
            Club r13 = r12.fansClubQuit.club;
            if (r13 == null) goto L40;
            Iterator<com.yy.hiyo.channel.base.bean.fansgroup.a> r3 = FansClubServiceImpl.f(this.a).getJoinedClubs().iterator();
            int r4 = 0;
        L19:
            if (r3.hasNext() == false) goto L30;
            long r7 = r3.next().a().a();
            Long r5 = r13.anchor.uid;
            if (r5 != null) goto L24;
        L26:
            boolean r6 = false;
        L27:
            if (r6 == true) goto L31;
            r4 = r4 + 1;
        L31:
            if (r4 == (-1)) goto L33;
            FansClubServiceImpl.f(this.a).getJoinedClubs().remove(r4);
        L33:
            m.l("FansClubServiceImpl", "notify quit club, anchorUid: " + r13.anchor + " name: " + r13.name, new Object[0]);
            return;
        L24:
            if (r7 != r5.longValue()) goto L26;
            r6 = true;
            goto L27
        L30:
            r4 = -1;
            goto L31
        L40:
            return;
        L39:
            return;
        L6:
            if (r0.intValue() != r1) goto L10;
            Club r14 = r12.fansClubJoin.club;
            if (r14 == null) goto L37;
            com.yy.base.event.kvo.list.a<com.yy.hiyo.channel.base.bean.fansgroup.a> r8 = FansClubServiceImpl.f(this.a).getJoinedClubs();
            com.yy.hiyo.channel.base.bean.fansgroup.a.b r9 = com.yy.hiyo.channel.base.bean.fansgroup.a.e;
            Intrinsics.checkNotNullExpressionValue(r14, "club");
            r8.add(r9.a(r14));
            m.l("FansClubServiceImpl", "notify joined club, anchorUid: " + r14.anchor + " name: " + r14.name, new Object[0]);
            return;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean g0() {
            return com.yy.hiyo.proto.callback.e.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        @NotNull
        public String h1() {
            return "net.ihago.money.api.fans_club";
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean od() {
            return com.yy.hiyo.proto.notify.a.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* bridge */ /* synthetic */ void u(Object r1) {
            a((FansClubPushMsg) r1);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ Class zJ() {
            return com.yy.hiyo.proto.notify.a.b(this);
        }
    }

    @SourceDebugExtension
    public static final class d extends com.yy.hiyo.proto.callback.d<BadgeConfigRsp> {
        final /* synthetic */ FansClubServiceImpl d;

        d(FansClubServiceImpl r1) {
            this.d = r1;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r2, @Nullable String r3, int r4) {
            m.d("FansClubServiceImpl", "requestAllFansBadgeConfig retryWhenError: " + r3 + " code: " + r4, new Object[0]);
            return true;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r3) {
            m.d("FansClubServiceImpl", "requestAllFansBadgeConfig retryWhenTimeout", new Object[0]);
            return true;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(BadgeConfigRsp r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull BadgeConfigRsp r5, long r6, @Nullable String r8) {
            Intrinsics.checkNotNullParameter(r5, CrashHianalyticsData.MESSAGE);
            super.l(r5, r6, r8);
            if (r6 != ECode.OK.getValue()) goto L12;
            List<BadgeConfigRsp.BadgeConf> r7 = r5.badge_conf;
            Intrinsics.checkNotNullExpressionValue(r7, "message.badge_conf");
            FansClubServiceImpl r9 = this.d;
            Iterator<T> r10 = r7.iterator();
        L6:
            if (r10.hasNext() == false) goto L8;
            BadgeConfigRsp.BadgeConf r11 = (BadgeConfigRsp.BadgeConf) r10.next();
            HashMap r2 = FansClubServiceImpl.b(r9);
            Integer r3 = r11.lv;
            Intrinsics.checkNotNullExpressionValue(r3, "it.lv");
            com.yy.hiyo.channel.base.bean.fansgroup.b.a r1 = com.yy.hiyo.channel.base.bean.fansgroup.b.e;
            Intrinsics.checkNotNullExpressionValue(r11, "it");
            r2.put(r3, r1.a(r11));
            goto L6
        L8:
            List<StarBadgeConf> r12 = r5.star_badge_conf;
            Intrinsics.checkNotNullExpressionValue(r12, "message.star_badge_conf");
            FansClubServiceImpl r13 = this.d;
            Iterator<T> r14 = r12.iterator();
        L10:
            if (r14.hasNext() == false) goto L16;
            StarBadgeConf r15 = (StarBadgeConf) r14.next();
            HashMap r16 = FansClubServiceImpl.c(r13);
            Integer r4 = r15.lv;
            Intrinsics.checkNotNullExpressionValue(r4, "it.lv");
            com.yy.hiyo.channel.base.bean.fansgroup.d.a r17 = com.yy.hiyo.channel.base.bean.fansgroup.d.e;
            Intrinsics.checkNotNullExpressionValue(r15, "it");
            r16.put(r4, r17.a(r15));
            goto L10
        L16:
            return;
        L12:
            m.d("FansClubServiceImpl", "requestAllFansBadgeConfig code: " + r6, new Object[0]);
        }
    }

    public static final class e extends com.yy.hiyo.proto.callback.d<ProfileRsp> {
        final /* synthetic */ FansClubServiceImpl d;
        final /* synthetic */ long f;
        final /* synthetic */ Function1<com.yy.hiyo.channel.base.bean.fansgroup.a, Unit> g;

        /* JADX WARN: Multi-variable type inference failed */
        e(FansClubServiceImpl r1, long r2, Function1<? super com.yy.hiyo.channel.base.bean.fansgroup.a, Unit> r4) {
            this.d = r1;
            this.f = r2;
            this.g = r4;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r2, @Nullable String r3, int r4) {
            m.d("FansClubServiceImpl", "requestAnchorFansClubInfo retryWhenError: " + r3 + " code: " + r4, new Object[0]);
            return true;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r3) {
            m.d("FansClubServiceImpl", "requestAnchorFansClubInfo retryWhenTimeout", new Object[0]);
            return true;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(ProfileRsp r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull ProfileRsp r3, long r4, @Nullable String r6) {
            Intrinsics.checkNotNullParameter(r3, CrashHianalyticsData.MESSAGE);
            super.l(r3, r4, r6);
            if (r4 != ECode.OK.getValue()) goto L5;
            com.yy.hiyo.channel.base.bean.fansgroup.a.b r5 = com.yy.hiyo.channel.base.bean.fansgroup.a.e;
            Club r7 = r3.club;
            Intrinsics.checkNotNullExpressionValue(r7, "message.club");
            com.yy.hiyo.channel.base.bean.fansgroup.a r8 = r5.a(r7);
            FansClubServiceImpl.d(this.d).put(Long.valueOf(this.f), r8);
            this.g.invoke(r8);
            return;
        L5:
            m.d("FansClubServiceImpl", "requestAnchorFansClubInfo code: " + r4, new Object[0]);
        }
    }

    public static final class f extends com.yy.hiyo.proto.callback.d<GetBadgesAttachedRsp> {
        final /* synthetic */ long d;
        final /* synthetic */ Function1<FansBadgeBean, Unit> f;

        /* JADX WARN: Multi-variable type inference failed */
        f(long r1, Function1<? super FansBadgeBean, Unit> r3) {
            this.d = r1;
            this.f = r3;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r2, @Nullable String r3, int r4) {
            m.d("FansClubServiceImpl", "requestFansBadgeByUid retryWhenError: " + r3 + " code: " + r4, new Object[0]);
            return true;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r3) {
            m.d("FansClubServiceImpl", "requestFansBadgeByUid retryWhenTimeout", new Object[0]);
            return true;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(GetBadgesAttachedRsp r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull GetBadgesAttachedRsp r3, long r4, @Nullable String r6) {
            Intrinsics.checkNotNullParameter(r3, CrashHianalyticsData.MESSAGE);
            super.l(r3, r4, r6);
            if (r4 != ECode.OK.getValue()) goto L7;
            Badge r5 = r3.data.get(Long.valueOf(this.d));
            if (r5 == null) goto L9;
            this.f.invoke(FansBadgeBean.f.a(r5, true));
            return;
        L9:
            return;
        L7:
            m.d("FansClubServiceImpl", "requestFansBadgeByUid code: " + r4, new Object[0]);
        }
    }

    public static final class g extends com.yy.hiyo.proto.callback.d<FansInfoRsp> {
        final /* synthetic */ Function1<com.yy.hiyo.channel.base.bean.fansgroup.c, Unit> d;

        /* JADX WARN: Multi-variable type inference failed */
        g(Function1<? super com.yy.hiyo.channel.base.bean.fansgroup.c, Unit> r1) {
            this.d = r1;
        }

        public static /* synthetic */ void m(Function1 r0) {
            p(r0);
        }

        public static /* synthetic */ void n(Function1 r0) {
            q(r0);
        }

        private static final void p(Function1 r1) {
            Intrinsics.checkNotNullParameter(r1, "$callback");
            r1.invoke(null);
        }

        private static final void q(Function1 r1) {
            Intrinsics.checkNotNullParameter(r1, "$callback");
            r1.invoke(null);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r2, @Nullable String r3, int r4) {
            final Function1<com.yy.hiyo.channel.base.bean.fansgroup.c, Unit> r5 = this.d;
            u.W(new com.yy.hiyo.channel.plugins.radio.service.b(r5));
            m.l("FansClubServiceImpl", "requestFansInfo error code: " + r4, new Object[0]);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r4) {
            final Function1<com.yy.hiyo.channel.base.bean.fansgroup.c, Unit> r5 = this.d;
            u.W(new com.yy.hiyo.channel.plugins.radio.service.c(r5));
            m.l("FansClubServiceImpl", "requestFansInfo timeout", new Object[0]);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(FansInfoRsp r1, long r2, String r4) {
            o(r1, r2, r4);
        }

        public void o(@NotNull FansInfoRsp r3, long r4, @Nullable String r6) {
            Intrinsics.checkNotNullParameter(r3, CrashHianalyticsData.MESSAGE);
            super.l(r3, r4, r6);
            if (r4 != ECode.OK.getValue()) goto L5;
            Function1<com.yy.hiyo.channel.base.bean.fansgroup.c, Unit> r5 = this.d;
            com.yy.hiyo.channel.base.bean.fansgroup.c.a r7 = com.yy.hiyo.channel.base.bean.fansgroup.c.g;
            Fans r8 = r3.fans;
            Intrinsics.checkNotNullExpressionValue(r8, "message.fans");
            r5.invoke(r7.a(r8));
            return;
        L5:
            this.d.invoke(null);
            m.d("FansClubServiceImpl", "requestFansInfo code: " + r4, new Object[0]);
        }
    }

    public static final class h extends com.yy.hiyo.proto.callback.d<LvConfigRsp> {
        final /* synthetic */ Function1<LvConfigRsp.JoinCondition, Unit> d;

        /* JADX WARN: Multi-variable type inference failed */
        h(Function1<? super LvConfigRsp.JoinCondition, Unit> r1) {
            this.d = r1;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r2, @Nullable String r3, int r4) {
            m.l("FansClubServiceImpl", "requestJoinCondition error code: " + r4, new Object[0]);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r4) {
            m.d("FansClubServiceImpl", "requestJoinCondition timeout", new Object[0]);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(LvConfigRsp r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull LvConfigRsp r3, long r4, @Nullable String r6) {
            Intrinsics.checkNotNullParameter(r3, CrashHianalyticsData.MESSAGE);
            super.l(r3, r4, r6);
            if (r4 != ECode.OK.getValue()) goto L5;
            this.d.invoke(r3.condition);
            return;
        L5:
            this.d.invoke(null);
            m.d("FansClubServiceImpl", "requestJoinCondition code: " + r4, new Object[0]);
        }
    }

    @SourceDebugExtension
    public static final class i extends com.yy.hiyo.proto.callback.d<UCenterRsp> {
        final /* synthetic */ FansClubServiceImpl d;
        final /* synthetic */ com.yy.appbase.callback.b<UCenterRsp> f;

        i(FansClubServiceImpl r1, com.yy.appbase.callback.b<UCenterRsp> r2) {
            this.d = r1;
            this.f = r2;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r1, @Nullable String r2, int r3) {
            m.d("FansClubServiceImpl", "requestJoinedFansClubs, error: " + r3, new Object[0]);
            return true;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r3) {
            m.d("FansClubServiceImpl", "requestJoinedFansClubs retryWhenTimeout", new Object[0]);
            return true;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(UCenterRsp r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull UCenterRsp r8, long r9, @Nullable String r11) {
            Intrinsics.checkNotNullParameter(r8, CrashHianalyticsData.MESSAGE);
            super.l(r8, r9, r11);
            if (r.u(r9) == false) goto L26;
            List<UCenterRsp.ClubItem> r0 = r8.joined;
            ArrayList r1 = new ArrayList();
            List<UCenterRsp.ClubItem> r3 = r8.joined;
            if (r3 == null) goto L10;
            Iterator<T> r4 = r3.iterator();
        L8:
            if (r4.hasNext() == false) goto L10;
            UCenterRsp.ClubItem r5 = (UCenterRsp.ClubItem) r4.next();
            com.yy.hiyo.channel.base.bean.fansgroup.a.b r6 = com.yy.hiyo.channel.base.bean.fansgroup.a.e;
            Club r7 = r5.club;
            Intrinsics.checkNotNullExpressionValue(r7, "it.club");
            r1.add(r6.a(r7));
        L10:
            FansClubServiceImpl.f(this.d).getJoinedClubs().d(r1);
            FansClubServiceImpl r2 = this.d;
            Boolean r10 = r8.is_allow_to_create;
            Intrinsics.checkNotNullExpressionValue(r10, "message.is_allow_to_create");
            if (r10.booleanValue() == false) goto L21;
            String r12 = r8.mine.club.name;
            if (r12 != null) goto L15;
        L18:
            boolean r13 = true;
        L19:
            if (r13 == false) goto L21;
            boolean r14 = true;
        L22:
            FansClubServiceImpl.h(r2, new com.yy.hiyo.channel.plugins.radio.service.a(r14));
            com.yy.appbase.callback.b<UCenterRsp> r15 = this.f;
            if (r15 == null) goto L25;
            r15.O1(r8, new Object[]{Long.valueOf(r9), r11});
        L25:
            m.l("FansClubServiceImpl", "requestJoinedFansClubs: " + r8.is_allow_to_create, new Object[0]);
            return;
        L15:
            if (r12.length() == 0) goto L18;
            r13 = false;
        L21:
            r14 = false;
            goto L22
        L26:
            com.yy.appbase.callback.b<UCenterRsp> r16 = this.f;
            if (r16 == null) goto L29;
            r16.W8((int) r9, r11, new Object[0]);
        L29:
            m.d("FansClubServiceImpl", "requestJoinedFansClubs, code: " + r9, new Object[0]);
        }
    }

    public static final class j extends com.yy.hiyo.proto.callback.k<LiveInfoRsp> {
        final /* synthetic */ Function1<Long, Unit> g;

        /* JADX WARN: Multi-variable type inference failed */
        j(Function1<? super Long, Unit> r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((LiveInfoRsp) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            super.u(r3, r4);
            this.g.invoke(0L);
            m.d("FansClubServiceImpl", "requestLiveInfoReq error: " + r4, new Object[0]);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((LiveInfoRsp) r1, r2, r4);
        }

        public void x(@NotNull LiveInfoRsp r3, long r4, @Nullable String r6) {
            Intrinsics.checkNotNullParameter(r3, "res");
            super.w(r3, r4, r6);
            if (r.u(r4) == false) goto L5;
            Function1<Long, Unit> r5 = this.g;
            Long r7 = r3.page.total;
            Intrinsics.checkNotNullExpressionValue(r7, "res.page.total");
            r5.invoke(r7);
            return;
        L5:
            this.g.invoke(0L);
            m.d("FansClubServiceImpl", "requestLiveInfoReq error: " + r4, new Object[0]);
        }
    }

    @SourceDebugExtension
    public static final class k extends com.yy.hiyo.proto.callback.d<GetAllBadgesByUIDV2Rsp> {
        final /* synthetic */ Function1<List<FansBadgeBean>, Unit> d;

        /* JADX WARN: Multi-variable type inference failed */
        k(Function1<? super List<FansBadgeBean>, Unit> r1) {
            this.d = r1;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r1, @Nullable String r2, int r3) {
            m.l("FansClubServiceImpl", "requestMyFansBadgeList error code: " + r3, new Object[0]);
            return true;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r3) {
            m.l("FansClubServiceImpl", "requestMyFansBadgeList timeout", new Object[0]);
            return true;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(GetAllBadgesByUIDV2Rsp r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull GetAllBadgesByUIDV2Rsp r6, long r7, @Nullable String r9) {
            Intrinsics.checkNotNullParameter(r6, CrashHianalyticsData.MESSAGE);
            super.l(r6, r7, r9);
            if (r7 != ECode.OK.getValue()) goto L9;
            ArrayList r10 = new ArrayList();
            List<GetAllBadgesByUIDV2Rsp.Item> r0 = r6.items;
            Intrinsics.checkNotNullExpressionValue(r0, "message.items");
            Iterator<T> r1 = r0.iterator();
        L6:
            if (r1.hasNext() == false) goto L8;
            GetAllBadgesByUIDV2Rsp.Item r2 = (GetAllBadgesByUIDV2Rsp.Item) r1.next();
            FansBadgeBean.a r3 = FansBadgeBean.f;
            Badge r4 = r2.badges;
            Intrinsics.checkNotNullExpressionValue(r4, "it.badges");
            Boolean r5 = r2.is_attached;
            Intrinsics.checkNotNullExpressionValue(r5, "it.is_attached");
            r10.add(r3.a(r4, r5.booleanValue()));
            goto L6
        L8:
            this.d.invoke(r10);
        L9:
            StringBuilder r11 = new StringBuilder();
            r11.append("requestMyFansBadgeList code: ");
            r11.append(r7);
            r11.append(" items: ");
            List<GetAllBadgesByUIDV2Rsp.Item> r8 = r6.items;
            if (r8 == null) goto L12;
            Integer r12 = Integer.valueOf(r8.size());
        L13:
            r11.append(r12);
            m.l("FansClubServiceImpl", r11.toString(), new Object[0]);
            return;
        L12:
            r12 = null;
            goto L13
        }
    }

    public static final class l extends com.yy.hiyo.proto.callback.d<BadgeAttachRsp> {
        final /* synthetic */ Function1<Boolean, Unit> d;

        /* JADX WARN: Multi-variable type inference failed */
        l(Function1<? super Boolean, Unit> r1) {
            this.d = r1;
        }

        public static /* synthetic */ void m(Function1 r0) {
            q(r0);
        }

        public static /* synthetic */ void n(Function1 r0) {
            p(r0);
        }

        private static final void p(Function1 r1) {
            Intrinsics.checkNotNullParameter(r1, "$callback");
            r1.invoke(Boolean.FALSE);
        }

        private static final void q(Function1 r1) {
            Intrinsics.checkNotNullParameter(r1, "$callback");
            r1.invoke(Boolean.FALSE);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r1, @Nullable String r2, int r3) {
            final Function1<Boolean, Unit> r4 = this.d;
            u.W(new com.yy.hiyo.channel.plugins.radio.service.e(r4));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r2) {
            final Function1<Boolean, Unit> r3 = this.d;
            u.W(new com.yy.hiyo.channel.plugins.radio.service.d(r3));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(BadgeAttachRsp r1, long r2, String r4) {
            o(r1, r2, r4);
        }

        public void o(@NotNull BadgeAttachRsp r3, long r4, @Nullable String r6) {
            Intrinsics.checkNotNullParameter(r3, CrashHianalyticsData.MESSAGE);
            super.l(r3, r4, r6);
            Function1<Boolean, Unit> r5 = this.d;
            if (r4 != ECode.OK.getValue()) goto L5;
            boolean r7 = true;
        L6:
            r5.invoke(Boolean.valueOf(r7));
            return;
        L5:
            r7 = false;
            goto L6
        }
    }

    static {
        k = new a(null);
    }

    public FansClubServiceImpl() {
        this.a = kotlin.k.b(FansClubServiceImpl$mData$2.INSTANCE);
        this.c = new androidx.collection.f(50);
        this.d = new HashMap();
        this.f = new HashMap();
        c r0 = new c(this);
        this.j = r0;
        z.i().p(com.yy.framework.core.e.q, this);
        r.o().B(r0);
    }

    public static final /* synthetic */ HashMap b(FansClubServiceImpl r0) {
        return r0.d;
    }

    public static final /* synthetic */ HashMap c(FansClubServiceImpl r0) {
        return r0.f;
    }

    public static final /* synthetic */ androidx.collection.f d(FansClubServiceImpl r0) {
        return r0.c;
    }

    public static final /* synthetic */ com.yy.hiyo.channel.plugins.radio.service.a e(FansClubServiceImpl r0) {
        return r0.b;
    }

    public static final /* synthetic */ FansClubServiceData f(FansClubServiceImpl r0) {
        return r0.i();
    }

    public static final /* synthetic */ void h(FansClubServiceImpl r0, com.yy.hiyo.channel.plugins.radio.service.a r1) {
        r0.b = r1;
    }

    private final FansClubServiceData i() {
        return (FansClubServiceData) this.a.getValue();
    }

    @Override // com.yy.hiyo.channel.anchorfansclub.b
    public void Ak() {
        BadgeConfigReq r0 = new BadgeConfigReq.Builder().build();
        r.o().M(r0, new d(this));
    }

    @Override // com.yy.hiyo.channel.anchorfansclub.b
    public void C6(long r2, @NotNull Function1<? super Long, Unit> r4) {
        Intrinsics.checkNotNullParameter(r4, "callback");
        LiveInfoReq r3 = new LiveInfoReq.Builder().anchor_uid(Long.valueOf(r2)).page(r.z(new r.d())).build();
        r.o().M(r3, new j(r4));
    }

    @Override // com.yy.hiyo.channel.anchorfansclub.b
    @Nullable
    public com.yy.hiyo.channel.base.bean.fansgroup.d Do(int r2) {
        return this.f.get(Integer.valueOf(r2));
    }

    @Override // com.yy.hiyo.channel.anchorfansclub.b
    public void Gn(long r3, @NotNull Function1<? super com.yy.hiyo.channel.base.bean.fansgroup.c, Unit> r5) {
        Intrinsics.checkNotNullParameter(r5, "callback");
        FansInfoReq r4 = new FansInfoReq.Builder().anchor_uid(Long.valueOf(r3)).uid(Long.valueOf(com.yy.appbase.account.b.n())).build();
        r.o().M(r4, new g(r5));
    }

    @Override // com.yy.hiyo.channel.anchorfansclub.b
    public void I5(@NotNull String r2, int r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r2, "cid");
        if (r4 == true) goto L5;
        this.i = new com.yy.hiyo.channel.plugins.radio.service.j(r2, r3);
        return;
    L5:
        com.yy.hiyo.channel.plugins.radio.service.j r5 = this.i;
        if (r5 == null) goto L12;
        Intrinsics.e(r5);
        if (p1.k(r5.a(), r2) == false) goto L12;
        com.yy.hiyo.channel.plugins.radio.service.j r6 = this.i;
        Intrinsics.e(r6);
        if (r6.b() != r3) goto L12;
        boolean r7 = true;
    L13:
        this.h = r7;
        return;
    L12:
        r7 = false;
        goto L13
    }

    @Override // com.yy.hiyo.channel.anchorfansclub.b
    public void PJ(@NotNull Function1<? super List<FansBadgeBean>, Unit> r4) {
        Intrinsics.checkNotNullParameter(r4, "callback");
        GetAllBadgesByUIDV2Req r0 = new GetAllBadgesByUIDV2Req.Builder().uid(Long.valueOf(com.yy.appbase.account.b.n())).build();
        r.o().M(r0, new k(r4));
    }

    @Override // com.yy.hiyo.channel.anchorfansclub.b
    public void Vj(long r2, @NotNull FansBadgeBean.Type r4, @NotNull Function1<? super Boolean, Unit> r5) {
        Intrinsics.checkNotNullParameter(r4, "type");
        Intrinsics.checkNotNullParameter(r5, "callback");
        BadgeAttachReq r3 = new BadgeAttachReq.Builder().anchor_uid(Long.valueOf(r2)).type(Long.valueOf(FansBadgeBean.Type.Companion.b(r4))).build();
        r.o().M(r3, new l(r5));
    }

    @Override // com.yy.hiyo.channel.anchorfansclub.b
    public void Vs() {
        a().setValue("disable_create_fans_club", Boolean.TRUE);
        this.b = new com.yy.hiyo.channel.plugins.radio.service.a(false);
    }

    @Override // com.yy.hiyo.channel.anchorfansclub.b
    public void Zf(@Nullable com.yy.appbase.callback.b<UCenterRsp> r4) {
        UCenterReq r0 = new UCenterReq.Builder().build();
        r.o().H(r0, new i(this, r4));
    }

    @Override // com.yy.hiyo.channel.anchorfansclub.b
    public void Zm(boolean r1) {
        this.g = r1;
    }

    @Override // com.yy.hiyo.channel.anchorfansclub.b
    @NotNull
    public FansClubServiceData a() {
        return i();
    }

    @Override // com.yy.hiyo.channel.anchorfansclub.b
    public void bk(@NotNull Function1<? super LvConfigRsp.JoinCondition, Unit> r4) {
        Intrinsics.checkNotNullParameter(r4, "callback");
        LvConfigReq r0 = new LvConfigReq.Builder().build();
        r.o().M(r0, new h(r4));
    }

    @Override // com.yy.hiyo.channel.anchorfansclub.b
    public void eH(long r4, @NotNull Function1<? super com.yy.hiyo.channel.base.bean.fansgroup.a, Unit> r6) {
        Intrinsics.checkNotNullParameter(r6, "callback");
        com.yy.hiyo.channel.base.bean.fansgroup.a r0 = this.c.get(Long.valueOf(r4));
        if (r0 == null) goto L5;
        r6.invoke(r0);
    L5:
        ProfileReq r1 = new ProfileReq.Builder().anchor_uid(Long.valueOf(r4)).build();
        r.o().M(r1, new e(this, r4, r6));
    }

    @Override // com.yy.hiyo.channel.anchorfansclub.b
    public void ip(long r4, @NotNull Function1<? super FansBadgeBean, Unit> r6) {
        Intrinsics.checkNotNullParameter(r6, "callback");
        GetBadgesAttachedReq r0 = new GetBadgesAttachedReq.Builder().uids(kotlin.collections.r.e(Long.valueOf(r4))).build();
        r.o().M(r0, new f(r4, r6));
    }

    @Override // com.yy.hiyo.channel.anchorfansclub.b
    public void is(@NotNull Function1<? super Boolean, Unit> r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        com.yy.hiyo.channel.plugins.radio.service.a r0 = this.b;
        if (r0 == null) goto L5;
        Intrinsics.e(r0);
        r2.invoke(Boolean.valueOf(r0.a()));
        return;
    L5:
        i().getJoinedClubs().clear();
        Zf(new b(r2, this));
    }

    @Override // com.yy.hiyo.channel.anchorfansclub.b
    public boolean ko() {
        return this.h;
    }

    @Override // com.yy.hiyo.channel.anchorfansclub.b
    public void mt(long r3) {
        WebEnvSettings r0 = new WebEnvSettings();
        r0.usePageTitle = true;
        r0.disablePullRefresh = true;
        r0.url = UriProvider.i(r3);
        ((h0) ServiceManagerProxy.getService(h0.class)).loadUrl(r0);
    }

    @Override // com.yy.hiyo.channel.anchorfansclub.b
    public void no() {
        this.i = null;
        this.h = false;
    }

    @Override // com.yy.framework.core.t
    public void notify(@Nullable y r4) {
        if (r4 == null) goto L5;
        Integer r5 = Integer.valueOf(r4.a);
    L6:
        int r1 = com.yy.framework.core.e.q;
        if (r5 != null) goto L10;
        return;
    L10:
        if (r5.intValue() != r1) goto L13;
        i().setValue("disable_create_fans_club", Boolean.FALSE);
        i().getJoinedClubs().clear();
        Zf(null);
        return;
    L13:
        return;
    L5:
        r5 = null;
        goto L6
    }

    @Override // com.yy.hiyo.channel.anchorfansclub.b
    @Nullable
    public com.yy.hiyo.channel.base.bean.fansgroup.b so(int r2) {
        return this.d.get(Integer.valueOf(r2));
    }

    @Override // com.yy.hiyo.channel.anchorfansclub.b
    public void yq(long r4) {
        WebEnvSettings r0 = new WebEnvSettings();
        r0.isShowBackBtn = false;
        r0.isFullScreen = true;
        r0.disablePullRefresh = true;
        r0.hideTitleBar = true;
        r0.usePageTitle = false;
        r0.webViewBackgroundColor = 0;
        r0.webWindowAnimator = false;
        r0.hideLastWindow = false;
        r0.url = UriProvider.g(r4);
        ((h0) ServiceManagerProxy.getService(h0.class)).loadUrl(r0);
    }

    @Override // com.yy.hiyo.channel.anchorfansclub.b
    public boolean ys() {
        return this.g;
    }
}
