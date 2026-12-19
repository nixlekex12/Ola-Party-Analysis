package com.yy.hiyo.matchlist;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.live.party.R;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.appbase.service.h0;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.x0;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.matchlistbase.MatchInfoData;
import com.yy.hiyo.matchlistbase.ac.AcData;
import com.yy.hiyo.matchlistbase.card.MatchAuthTime;
import com.yy.hiyo.matchlistbase.card.MatchModuleCard;
import com.yy.hiyo.matchlistbase.card.MatchType;
import com.yy.hiyo.proto.r;
import com.yy.webservice.WebEnvSettings;
import com.yy.webservice.event.JsEvent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.appconfigcenter.GetActivityBannerInfoV2Req;
import net.ihago.ymicro.api.hmmatch.MatchByMaskRequest;
import net.ihago.ymicro.api.hmmatch.MatchByMaskResponse;
import net.ihago.ymicro.api.hmmatch.MatchByNearResponse;
import net.ihago.ymicro.api.hmmatch.MatchByNearbyRequest;
import net.ihago.ymicro.api.hmmatch.MatchBySoulRequest;
import net.ihago.ymicro.api.hmmatch.MatchBySoulResponse;
import net.ihago.ymicro.api.hmmatch.MatchCard;
import net.ihago.ymicro.api.hmmatch.Notify;
import net.ihago.ymicro.api.hmmatch.Uri;
import net.ihago.ymicro.api.hmmatch.UserInfo;
import net.ihago.ymicro.api.hmtagmgr.GetQuestionnaireResultReq;
import net.ihago.ymicro.api.hmtagmgr.GetQuestionnaireResultRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class MatchListService implements com.yy.hiyo.matchlistbase.b, com.yy.framework.core.t {

    @NotNull
    private static final a i = null;

    @NotNull
    private final kotlin.j a;

    @NotNull
    private final kotlin.j b;

    @NotNull
    private final kotlin.j c;

    @NotNull
    private final com.yy.hiyo.proto.callback.f<Notify> d;
    private volatile boolean f;

    @NotNull
    private final CopyOnWriteArrayList<com.yy.hiyo.matchlistbase.ac.a> g;

    @NotNull
    private final Object h;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[MatchType.values().length];
            r0[MatchType.MATCH_TYPE_SOUL.ordinal()] = 1;     // Catch: NoSuchFieldError -> L11
        L19:
            r0[MatchType.MATCH_TYPE_NEARBY.ordinal()] = 2;     // Catch: NoSuchFieldError -> L12
        L27:
            r0[MatchType.MATCH_TYPE_VOICE.ordinal()] = 3;     // Catch: NoSuchFieldError -> L13
        L21:
            r0[MatchType.MATCH_TYPE_DRIFT.ordinal()] = 4;     // Catch: NoSuchFieldError -> L14
        L23:
            r0[MatchType.MATCH_RECOMMEND.ordinal()] = 5;     // Catch: NoSuchFieldError -> L15
        L17:
            r0[MatchType.MATCH_TYPE_MASK.ordinal()] = 6;     // Catch: NoSuchFieldError -> L16
        L9:
            a = r0;
        }
    }

    @SourceDebugExtension
    public static final class c implements com.yy.hiyo.proto.callback.f<Notify> {
        c() {
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ long Yz() {
            return com.yy.hiyo.proto.notify.a.c(this);
        }

        public void a(@NotNull Notify r4) {
            Intrinsics.checkNotNullParameter(r4, "notify");
            List<Integer> r5 = r4.uris;
            Intrinsics.checkNotNullExpressionValue(r5, "notify.uris");
            Iterator<T> r6 = r5.iterator();
        L4:
            if (r6.hasNext() == false) goto L16;
            Integer r0 = (Integer) r6.next();
            int r1 = Uri.UriBuyGiftNotify.getValue();
            if (r0 != null) goto L9;
        L10:
            int r2 = Uri.UriBuyMatchCountNotify.getValue();
            if (r0 == null) goto L4;
            if (r0.intValue() != r2) goto L4;
        L15:
            com.yy.base.logger.m.l("MatchListService", "mBuyMatchCountNotify uri:" + r0, new Object[0]);
            goto L4
        L9:
            if (r0.intValue() == r1) goto L15;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean g0() {
            return com.yy.hiyo.proto.callback.e.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        @NotNull
        public String h1() {
            return "net.ihago.ymicro.api.hmmatch";
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean od() {
            return com.yy.hiyo.proto.notify.a.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* bridge */ /* synthetic */ void u(Object r1) {
            a((Notify) r1);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ Class zJ() {
            return com.yy.hiyo.proto.notify.a.b(this);
        }
    }

    @SourceDebugExtension
    public static final class d extends com.yy.hiyo.proto.callback.k<MatchByMaskResponse> {
        final /* synthetic */ MatchListService g;
        final /* synthetic */ com.yy.hiyo.matchlistbase.callback.b h;

        @SourceDebugExtension
        public static final class a implements com.yy.appbase.service.callback.t {
            final /* synthetic */ com.yy.hiyo.matchlistbase.callback.b a;
            final /* synthetic */ MatchListService b;

            a(com.yy.hiyo.matchlistbase.callback.b r1, MatchListService r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // com.yy.appbase.service.callback.t
            public void a(@Nullable String r1, long r2) {
                com.yy.hiyo.matchlistbase.callback.b r3 = this.a;
                if (r3 == null) goto L6;
                r3.a(MatchListService.d(this.b).getMaskMatchUser());
                return;
            }

            @Override // com.yy.appbase.service.callback.t
            public void b(@NotNull List<UserInfoKS> r5) {
                Intrinsics.checkNotNullParameter(r5, "userInfo");
                if ((!r5.isEmpty()) == true) goto L5;
            L7:
                com.yy.hiyo.matchlistbase.callback.b r6 = this.a;
                if (r6 == null) goto L11;
                r6.a(MatchListService.d(this.b).getMaskMatchUser());
                return;
            L11:
                return;
            L5:
                if (com.yy.appbase.extensions.f.d(r5.get(0)) == false) goto L7;
                ((com.yy.hiyo.matchlistbase.a) ServiceManagerProxy.getService(com.yy.hiyo.matchlistbase.a.class)).QA(r5.get(0).uid);
                goto L7
            }
        }

        d(MatchListService r1, com.yy.hiyo.matchlistbase.callback.b r2) {
            this.g = r1;
            this.h = r2;
            super("MatchListService matchByMask");
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((MatchByMaskResponse) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@NotNull String r4, int r5) {
            Intrinsics.checkNotNullParameter(r4, "reason");
            super.u(r4, r5);
            com.yy.base.logger.m.l("MatchListService", "matchByNearBy onError reason: " + r4 + " code:" + r5, new Object[0]);
            com.yy.hiyo.matchlistbase.callback.b r0 = this.h;
            if (r0 == null) goto L6;
            r0.b(r4, r5);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((MatchByMaskResponse) r1, r2, r4);
        }

        public void x(@NotNull MatchByMaskResponse r5, long r6, @NotNull String r8) {
            Intrinsics.checkNotNullParameter(r5, CrashHianalyticsData.MESSAGE);
            Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.MessageBody.MSG);
            super.w(r5, r6, r8);
            com.yy.base.logger.m.l("MatchListService", "matchByMask message: " + r5 + " code:" + r6, new Object[0]);
            if (r.u(r6) == false) goto L18;
            com.yy.hiyo.matchlistbase.user.a r7 = this.g.i(r5.user);
            MatchListService.d(this.g).setMaskMatchUser(r7);
            MatchAuthTime r9 = MatchListService.d(this.g).getMaskMatchCard().getAuthTime();
            Integer r10 = r5.remaining_free_times;
            Intrinsics.checkNotNullExpressionValue(r10, "message.remaining_free_times");
            r9.setFreeTime(r10.intValue());
            MatchAuthTime r11 = MatchListService.d(this.g).getMaskMatchCard().getAuthTime();
            Integer r12 = r5.remaining_payment_times;
            Intrinsics.checkNotNullExpressionValue(r12, "message.remaining_payment_times");
            r11.setPackageTimes(r12.intValue());
            MatchAuthTime r13 = MatchListService.d(this.g).getMaskMatchCard().getAuthTime();
            Integer r14 = r5.remaining_about_to_expire_times;
            Intrinsics.checkNotNullExpressionValue(r14, "message.remaining_about_to_expire_times");
            r13.setAboutToExpireTimes(r14.intValue());
            MatchAuthTime r15 = MatchListService.d(this.g).getMaskMatchCard().getAuthTime();
            Integer r16 = r5.next_match_pay_type;
            Intrinsics.checkNotNullExpressionValue(r16, "message.next_match_pay_type");
            r15.setNextPay(r16.intValue());
            if (r7 == null) goto L15;
            UserInfoKS r17 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(r7.c());
            Intrinsics.checkNotNullExpressionValue(r17, "serviceOf<IUserInfoServi…getUserInfo(userInfo.uid)");
            if (r17.ver > 0) goto L9;
            ((g0) ServiceManagerProxy.getService(g0.class)).EB(r7.c(), new a(this.h, this.g));
            return;
        L9:
            if (com.yy.appbase.extensions.f.d(r17) == false) goto L11;
            ((com.yy.hiyo.matchlistbase.a) ServiceManagerProxy.getService(com.yy.hiyo.matchlistbase.a.class)).QA(r17.uid);
        L11:
            com.yy.hiyo.matchlistbase.callback.b r18 = this.h;
            if (r18 == null) goto L25;
        L17:
            r18.a(MatchListService.d(this.g).getMaskMatchUser());
            return;
        L25:
            return;
        L15:
            r18 = this.h;
            if (r18 != null) goto L17;
            return;
        L18:
            MatchListService.d(this.g).setMaskMatchUser(null);
            com.yy.hiyo.matchlistbase.callback.b r19 = this.h;
            if (r19 == null) goto L22;
            r19.b(r8, r6);
        L22:
            if (com.yy.base.utils.g.e() == false) goto L29;
            ToastUtils.n(com.yy.base.g.b, r6 + " matchByMask msg:" + r8);
            return;
        }
    }

    public static final class e extends com.yy.hiyo.proto.callback.k<MatchByNearResponse> {
        final /* synthetic */ MatchListService g;
        final /* synthetic */ com.yy.hiyo.matchlistbase.callback.c h;

        e(MatchListService r1, com.yy.hiyo.matchlistbase.callback.c r2) {
            this.g = r1;
            this.h = r2;
            super("MatchListService matchByNearBy");
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((MatchByNearResponse) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@NotNull String r4, int r5) {
            Intrinsics.checkNotNullParameter(r4, "reason");
            super.u(r4, r5);
            com.yy.base.logger.m.l("MatchListService", "matchByNearBy onError reason: " + r4 + " code:" + r5, new Object[0]);
            com.yy.hiyo.matchlistbase.callback.c r0 = this.h;
            if (r0 == null) goto L6;
            r0.b(r4, r5);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((MatchByNearResponse) r1, r2, r4);
        }

        public void x(@NotNull MatchByNearResponse r4, long r5, @NotNull String r7) {
            Intrinsics.checkNotNullParameter(r4, CrashHianalyticsData.MESSAGE);
            Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.MessageBody.MSG);
            super.w(r4, r5, r7);
            com.yy.base.logger.m.l("MatchListService", "matchByNearBy message: " + r4 + " code:" + r5, new Object[0]);
            if (r.u(r5) == false) goto L7;
            MatchListService.d(this.g).setNearbyMatchUser(this.g.i(r4.user));
            MatchAuthTime r6 = MatchListService.d(this.g).getNearbyMatchCard().getAuthTime();
            Integer r8 = r4.remaining_free_times;
            Intrinsics.checkNotNullExpressionValue(r8, "message.remaining_free_times");
            r6.setFreeTime(r8.intValue());
            MatchAuthTime r9 = MatchListService.d(this.g).getNearbyMatchCard().getAuthTime();
            Integer r10 = r4.remaining_payment_times;
            Intrinsics.checkNotNullExpressionValue(r10, "message.remaining_payment_times");
            r9.setPackageTimes(r10.intValue());
            MatchAuthTime r11 = MatchListService.d(this.g).getNearbyMatchCard().getAuthTime();
            Integer r12 = r4.remaining_about_to_expire_times;
            Intrinsics.checkNotNullExpressionValue(r12, "message.remaining_about_to_expire_times");
            r11.setAboutToExpireTimes(r12.intValue());
            MatchAuthTime r13 = MatchListService.d(this.g).getNearbyMatchCard().getAuthTime();
            Integer r14 = r4.next_match_pay_type;
            Intrinsics.checkNotNullExpressionValue(r14, "message.next_match_pay_type");
            r13.setNextPay(r14.intValue());
            com.yy.hiyo.matchlistbase.callback.c r15 = this.h;
            if (r15 == null) goto L14;
            r15.a(MatchListService.d(this.g).getNearbyMatchUser());
            return;
        L14:
            return;
        L7:
            MatchListService.d(this.g).setNearbyMatchUser(null);
            com.yy.hiyo.matchlistbase.callback.c r16 = this.h;
            if (r16 == null) goto L11;
            r16.b(r7, r5);
        L11:
            if (com.yy.base.utils.g.e() == false) goto L16;
            ToastUtils.n(com.yy.base.g.b, r5 + " matchByNearBy msg:" + r7);
            return;
        }
    }

    public static final class f extends com.yy.hiyo.proto.callback.k<MatchBySoulResponse> {
        final /* synthetic */ MatchListService g;
        final /* synthetic */ com.yy.hiyo.matchlistbase.callback.d h;

        f(MatchListService r1, com.yy.hiyo.matchlistbase.callback.d r2) {
            this.g = r1;
            this.h = r2;
            super("MatchListService matchBySoul");
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((MatchBySoulResponse) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@NotNull String r4, int r5) {
            Intrinsics.checkNotNullParameter(r4, "reason");
            super.u(r4, r5);
            com.yy.base.logger.m.l("MatchListService", "matchBySoul onError reason: " + r4 + " code:" + r5, new Object[0]);
            com.yy.hiyo.matchlistbase.callback.d r0 = this.h;
            if (r0 == null) goto L6;
            r0.b(r4, r5);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((MatchBySoulResponse) r1, r2, r4);
        }

        public void x(@NotNull MatchBySoulResponse r4, long r5, @NotNull String r7) {
            Intrinsics.checkNotNullParameter(r4, CrashHianalyticsData.MESSAGE);
            Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.MessageBody.MSG);
            super.w(r4, r5, r7);
            com.yy.base.logger.m.l("MatchListService", "matchBySoul message: " + r4 + " code:" + r5, new Object[0]);
            if (r.u(r5) == false) goto L7;
            MatchListService.d(this.g).setSoulMatchUser(this.g.i(r4.user));
            MatchAuthTime r6 = MatchListService.d(this.g).getSoulMatchCard().getAuthTime();
            Integer r8 = r4.remaining_about_to_expire_times;
            Intrinsics.checkNotNullExpressionValue(r8, "message.remaining_about_to_expire_times");
            r6.setAboutToExpireTimes(r8.intValue());
            MatchAuthTime r9 = MatchListService.d(this.g).getSoulMatchCard().getAuthTime();
            Integer r10 = r4.remaining_free_times;
            Intrinsics.checkNotNullExpressionValue(r10, "message.remaining_free_times");
            r9.setFreeTime(r10.intValue());
            MatchAuthTime r11 = MatchListService.d(this.g).getSoulMatchCard().getAuthTime();
            Integer r12 = r4.remaining_payment_times;
            Intrinsics.checkNotNullExpressionValue(r12, "message.remaining_payment_times");
            r11.setPackageTimes(r12.intValue());
            MatchAuthTime r13 = MatchListService.d(this.g).getSoulMatchCard().getAuthTime();
            Integer r14 = r4.next_match_pay_type;
            Intrinsics.checkNotNullExpressionValue(r14, "message.next_match_pay_type");
            r13.setNextPay(r14.intValue());
            com.yy.hiyo.matchlistbase.callback.d r15 = this.h;
            if (r15 == null) goto L14;
            r15.a(MatchListService.d(this.g).getSoulMatchUser());
            return;
        L14:
            return;
        L7:
            MatchListService.d(this.g).setSoulMatchUser(null);
            com.yy.hiyo.matchlistbase.callback.d r16 = this.h;
            if (r16 == null) goto L11;
            r16.b(r7, r5);
        L11:
            if (com.yy.base.utils.g.e() == false) goto L16;
            ToastUtils.n(com.yy.base.g.b, r5 + " matchBySoul msg:" + r7);
            return;
        }
    }

    public static final class g extends com.yy.hiyo.proto.callback.k<GetQuestionnaireResultRes> {
        final /* synthetic */ MatchListService g;

        g(MatchListService r1) {
            this.g = r1;
            super("MatchListService queryQuestionResult");
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetQuestionnaireResultRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@NotNull String r3, int r4) {
            Intrinsics.checkNotNullParameter(r3, "reason");
            super.u(r3, r4);
            com.yy.base.logger.m.l("MatchListService", "queryQuestionResult onError reason: " + r3 + " code:" + r4, new Object[0]);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetQuestionnaireResultRes) r1, r2, r4);
        }

        public void x(@NotNull GetQuestionnaireResultRes r3, long r4, @NotNull String r6) {
            Intrinsics.checkNotNullParameter(r3, CrashHianalyticsData.MESSAGE);
            Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.MessageBody.MSG);
            super.w(r3, r4, r6);
            com.yy.base.logger.m.l("MatchListService", "queryQuestionResult message: " + r3 + " code:" + r4, new Object[0]);
            if (r.u(r4) == false) goto L6;
            MatchInfoData r5 = MatchListService.d(this.g);
            Boolean r7 = r3.has_finished;
            Intrinsics.checkNotNullExpressionValue(r7, "message.has_finished");
            r5.setQuestionHasFinish(r7.booleanValue());
            return;
        }
    }

    static {
        i = new a(null);
    }

    public MatchListService() {
        this.a = kotlin.k.b(MatchListService$mData$2.INSTANCE);
        this.b = kotlin.k.b(MatchListService$rpcService$2.INSTANCE);
        this.c = kotlin.k.b(MatchListService$activityService$2.INSTANCE);
        com.yy.base.logger.m.l("MatchListService", "MatchListService create", new Object[0]);
        z.i().p(com.yy.framework.core.e.r, this);
        z.i().p(com.yy.framework.core.e.q, this);
        this.d = new c();
        this.g = new CopyOnWriteArrayList();
        this.h = new Object();
    }

    public static final /* synthetic */ Object b(MatchListService r0) {
        return r0.h;
    }

    public static final /* synthetic */ CopyOnWriteArrayList c(MatchListService r0) {
        return r0.g;
    }

    public static final /* synthetic */ MatchInfoData d(MatchListService r0) {
        return r0.q();
    }

    public static final /* synthetic */ void e(MatchListService r0, MatchModuleCard r1, MatchCard r2) {
        r0.s(r1, r2);
    }

    public static final /* synthetic */ void f(MatchListService r0, boolean r1) {
        r0.f = r1;
    }

    public static final /* synthetic */ void h(MatchListService r0, List r1) {
        r0.t(r1);
    }

    private final List<com.yy.hiyo.matchlistbase.user.a> l(List<UserInfo> r3) {
        ArrayList r0 = new ArrayList();
        Iterator<T> r4 = r3.iterator();
    L4:
        if (r4.hasNext() == false) goto L8;
        com.yy.hiyo.matchlistbase.user.a r1 = i((UserInfo) r4.next());
        if (r1 == null) goto L4;
        r0.add(r1);
        goto L4
    L8:
        return r0;
    }

    private final void n(final com.yy.hiyo.matchlistbase.ac.a r7) {
        boolean r1 = true;
        if (this.f == false) goto L29;
        if (r7 == null) goto L28;
        Object r0 = this.h;
        monitor-enter(r0);
        Iterator<T> r2 = this.g.iterator();     // Catch: Throwable -> L25
    L9:
        if (r2.hasNext() == false) goto L18;
        Object r3 = r2.next();     // Catch: Throwable -> L25
        com.yy.hiyo.matchlistbase.ac.a r5 = (com.yy.hiyo.matchlistbase.ac.a) r3;     // Catch: Throwable -> L25
        if (r5 != null) goto L13;
    L15:
        boolean r6 = false;
    L16:
        if (r6 == false) goto L9;
    L19:
        if (r3 == null) goto L22;
        r1 = false;
    L22:
        CommonExtensionsKt.m(Boolean.valueOf(r1), new MatchListService$getActivityBanner$1$1$2(this, r7));     // Catch: Throwable -> L25
        Unit r8 = Unit.a;     // Catch: Throwable -> L25
        monitor-exit(r0);
        return;
    L13:
        if (Intrinsics.c(r5, r7) == false) goto L15;
        r6 = true;
        goto L16
    L18:
        r3 = null;
    L25:
        th = move-exception;
        throw th;
    L28:
        return;
    L29:
        this.f = true;
        GetActivityBannerInfoV2Req.Builder r4 = new GetActivityBannerInfoV2Req.Builder();
        r4.sequence = System.currentTimeMillis();
        r4.location = 37;
        r4.multi_infos = true;
        r4.app_filter_time = true;
        GetActivityBannerInfoV2Req r9 = r4.build();
        net.ihago.money.api.appconfigcenter.a r10 = p();
        Intrinsics.checkNotNullExpressionValue(r9, HiAnalyticsConstant.Direction.REQUEST);
        r10.b(r9).a().a(new MatchListService$getActivityBanner$2(this, r7)).a(new MatchListService$getActivityBanner$3(this, r7));
    }

    private final net.ihago.money.api.appconfigcenter.a p() {
        return (net.ihago.money.api.appconfigcenter.a) this.c.getValue();
    }

    private final MatchInfoData q() {
        return (MatchInfoData) this.a.getValue();
    }

    private final void resetData() {
        q().setQuestionHasFinish(true);
        q().setNewDiscoverAuth(false);
        q().getHistoryList().clear();
        q().getSoulMatchCard().resetData();
        q().getNearbyMatchCard().resetData();
        q().getSecretMatchCard().resetData();
        q().getDriftMatchCard().resetData();
        q().getRecommendModule().resetData();
        q().getMaskMatchCard().resetData();
        q().setCurShowMatchCard(d1.l("key_cur_display_match_card", MatchType.MATCH_TYPE_MASK.getType()));
        q().getAcData().resetData();
        q().setJumpInfo(null);
        q().setHasUpdateCardData(false);
        q().setMaskSoulSwitchVisible(false);
    }

    private final void s(MatchModuleCard r4, MatchCard r5) {
        String r0 = r5.title;
        Intrinsics.checkNotNullExpressionValue(r0, "matchCard.title");
        r4.setCardTitle(r0);
        String r1 = r5.background;
        Intrinsics.checkNotNullExpressionValue(r1, "matchCard.background");
        r4.setBg(r1);
        Boolean r2 = r5.has_auth;
        Intrinsics.checkNotNullExpressionValue(r2, "matchCard.has_auth");
        r4.setAuth(r2.booleanValue());
        List<UserInfo> r3 = r5.users;
        Intrinsics.checkNotNullExpressionValue(r3, "matchCard.users");
        List<com.yy.hiyo.matchlistbase.user.a> r6 = l(r3);
        r4.getMatchList().d(r6);
        String r7 = r5.color;
        Intrinsics.checkNotNullExpressionValue(r7, "matchCard.color");
        r4.setTextBgColor(r7);
        String r8 = r5.icon;
        Intrinsics.checkNotNullExpressionValue(r8, "matchCard.icon");
        r4.setIcon(r8);
        MatchAuthTime r9 = r4.getAuthTime();
        Integer r10 = r5.free_times;
        Intrinsics.checkNotNullExpressionValue(r10, "matchCard.free_times");
        r9.setFreeTime(r10.intValue());
        MatchAuthTime r11 = r4.getAuthTime();
        Integer r12 = r5.about_to_expire_times;
        Intrinsics.checkNotNullExpressionValue(r12, "matchCard.about_to_expire_times");
        r11.setAboutToExpireTimes(r12.intValue());
        MatchAuthTime r13 = r4.getAuthTime();
        Integer r14 = r5.package_times;
        Intrinsics.checkNotNullExpressionValue(r14, "matchCard.package_times");
        r13.setPackageTimes(r14.intValue());
        MatchAuthTime r15 = r4.getAuthTime();
        Integer r16 = r5.price;
        Intrinsics.checkNotNullExpressionValue(r16, "matchCard.price");
        r15.setPrice(r16.intValue());
        MatchAuthTime r17 = r4.getAuthTime();
        Integer r18 = r5.next_match_pay_type;
        Intrinsics.checkNotNullExpressionValue(r18, "matchCard.next_match_pay_type");
        r17.setNextPay(r18.intValue());
        MatchAuthTime r19 = r4.getAuthTime();
        Integer r20 = r5.tot_free_times;
        Intrinsics.checkNotNullExpressionValue(r20, "matchCard.tot_free_times");
        r19.setAllFreeTimes(r20.intValue());
        MatchAuthTime r21 = r4.getAuthTime();
        String r22 = r5.icon_for_price;
        Intrinsics.checkNotNullExpressionValue(r22, "matchCard.icon_for_price");
        r21.setPriceIcon(r22);
        r4.setAuthUpdate(new Object());
    }

    private final void t(List<MatchCard> r9) {
        Iterator<T> r0 = r9.iterator();
    L3:
        Object r2 = null;
        boolean r3 = false;
        if (r0.hasNext() == false) goto L14;
        Object r1 = r0.next();
        Integer r5 = ((MatchCard) r1).match_type;
        int r6 = net.ihago.ymicro.api.hmmatch.MatchType.MATCH_TYPE_SOUL.getValue();
        if (r5 != null) goto L9;
    L11:
        boolean r7 = false;
    L12:
        if (r7 == false) goto L3;
    L15:
        MatchCard r4 = (MatchCard) r1;
        MatchModuleCard r8 = q().getSoulMatchCard();
        if (r4 == null) goto L18;
        boolean r10 = true;
    L19:
        r8.setHasData(r10);
        Iterator<T> r11 = r9.iterator();
    L21:
        if (r11.hasNext() == false) goto L31;
        Object r12 = r11.next();
        Integer r13 = ((MatchCard) r12).match_type;
        int r14 = net.ihago.ymicro.api.hmmatch.MatchType.MATCH_TYPE_NEARBY.getValue();
        if (r13 != null) goto L26;
    L28:
        boolean r15 = false;
    L29:
        if (r15 == false) goto L21;
    L32:
        MatchCard r16 = (MatchCard) r12;
        MatchModuleCard r17 = q().getNearbyMatchCard();
        if (r16 == null) goto L35;
        boolean r18 = true;
    L36:
        r17.setHasData(r18);
        Iterator<T> r19 = r9.iterator();
    L38:
        if (r19.hasNext() == false) goto L48;
        Object r20 = r19.next();
        Integer r21 = ((MatchCard) r20).match_type;
        int r22 = net.ihago.ymicro.api.hmmatch.MatchType.MATCH_TYPE_VOICE.getValue();
        if (r21 != null) goto L43;
    L45:
        boolean r23 = false;
    L46:
        if (r23 == false) goto L38;
    L49:
        MatchCard r24 = (MatchCard) r20;
        MatchModuleCard r25 = q().getSecretMatchCard();
        if (r24 == null) goto L52;
        boolean r26 = true;
    L53:
        r25.setHasData(r26);
        Iterator<T> r27 = r9.iterator();
    L55:
        if (r27.hasNext() == false) goto L65;
        Object r28 = r27.next();
        Integer r29 = ((MatchCard) r28).match_type;
        int r30 = net.ihago.ymicro.api.hmmatch.MatchType.MATCH_TYPE_DRIFT.getValue();
        if (r29 != null) goto L60;
    L62:
        boolean r31 = false;
    L63:
        if (r31 == false) goto L55;
    L66:
        MatchCard r32 = (MatchCard) r28;
        MatchModuleCard r33 = q().getDriftMatchCard();
        if (r32 == null) goto L69;
        boolean r34 = true;
    L70:
        r33.setHasData(r34);
        Iterator<T> r35 = r9.iterator();
    L72:
        if (r35.hasNext() == false) goto L82;
        Object r36 = r35.next();
        Integer r37 = ((MatchCard) r36).match_type;
        int r38 = net.ihago.ymicro.api.hmmatch.MatchType.Match_TYPE_MASK.getValue();
        if (r37 != null) goto L77;
    L79:
        boolean r39 = false;
    L80:
        if (r39 == false) goto L72;
        r2 = r36;
        goto L82
    L77:
        if (r37.intValue() != r38) goto L79;
        r39 = true;
    L82:
        MatchCard r40 = (MatchCard) r2;
        MatchModuleCard r41 = q().getMaskMatchCard();
        if (r40 == null) goto L85;
        boolean r42 = true;
    L86:
        r41.setHasData(r42);
        MatchInfoData r43 = q();
        if (r4 == null) goto L90;
        if (r40 == null) goto L90;
        r3 = true;
    L90:
        r43.setMaskSoulSwitchVisible(r3);
        u();
        q().setHasUpdateCardData(true);
        return;
    L85:
        r42 = false;
        goto L86
    L69:
        r34 = false;
        goto L70
    L60:
        if (r29.intValue() != r30) goto L62;
        r31 = true;
        goto L63
    L65:
        r28 = null;
        goto L66
    L52:
        r26 = false;
        goto L53
    L43:
        if (r21.intValue() != r22) goto L45;
        r23 = true;
        goto L46
    L48:
        r20 = null;
        goto L49
    L35:
        r18 = false;
        goto L36
    L26:
        if (r13.intValue() != r14) goto L28;
        r15 = true;
        goto L29
    L31:
        r12 = null;
        goto L32
    L18:
        r10 = false;
        goto L19
    L9:
        if (r5.intValue() != r6) goto L11;
        r7 = true;
        goto L12
    L14:
        r1 = null;
        goto L15
    }

    private final void u() {
        com.yy.base.logger.m.l("MatchListService", "updateCurShowCard soul:" + q().getSoulMatchCard().getHasData() + " mask:" + q().getMaskMatchCard().getHasData(), new Object[0]);
        if (q().getSoulMatchCard().getHasData() == false) goto L10;
        if (q().getMaskMatchCard().getHasData() == false) goto L10;
        MatchInfoData r0 = q();
        int r1 = d1.l("key_cur_display_match_card", MatchType.MATCH_TYPE_MASK.getType());
    L7:
        r0.setCurShowMatchCard(r1);
        return;
    L10:
        if (q().getSoulMatchCard().getHasData() == false) goto L14;
    L11:
        r0 = q();
        MatchType r2 = MatchType.MATCH_TYPE_SOUL;
    L12:
        r1 = r2.getType();
        goto L7
    L14:
        if (q().getMaskMatchCard().getHasData() == false) goto L11;
        r0 = q();
        r2 = MatchType.MATCH_TYPE_MASK;
        goto L12
    }

    @Override // com.yy.hiyo.matchlistbase.b
    @NotNull
    public JsEvent[] F(@NotNull com.yy.framework.core.m r3) {
        Intrinsics.checkNotNullParameter(r3, "environment");
        return new JsEvent[]{new com.yy.hiyo.matchlist.js.a()};
    }

    @Override // com.yy.hiyo.matchlistbase.b
    public void KB(long r4, @Nullable com.yy.hiyo.matchlistbase.callback.d r6) {
        com.yy.base.logger.m.l("MatchListService", "matchBySoul", new Object[0]);
        MatchBySoulRequest r5 = new MatchBySoulRequest.Builder().select_sex(Long.valueOf(r4)).build();
        r.o().M(r5, new f(this, r6));
    }

    @Override // com.yy.hiyo.matchlistbase.b
    public void Kr(@NotNull MatchType r3, @NotNull com.yy.hiyo.matchlistbase.card.a r4) {
        Intrinsics.checkNotNullParameter(r3, "type");
        Intrinsics.checkNotNullParameter(r4, "timeBean");
        switch(b.a[r3.ordinal()]) {
            case 1: goto L10;
            case 2: goto L9;
            case 3: goto L8;
            case 4: goto L7;
            case 5: goto L6;
            case 6: goto L5;
            default: goto L4;
        };
    L4:
        MatchModuleCard r5 = null;
    L11:
        if (r5 == null) goto L14;
        r5.getAuthTime().setFreeTime(r4.b());
        r5.getAuthTime().setPackageTimes(r4.d());
        r5.getAuthTime().setAboutToExpireTimes(r4.a());
        r5.getAuthTime().setNextPay(r4.c());
        r5.setAuthUpdate(new Object());
        return;
    L14:
        return;
    L5:
        r5 = q().getMaskMatchCard();
        goto L11
    L6:
        r5 = q().getRecommendModule();
        goto L11
    L7:
        r5 = q().getDriftMatchCard();
        goto L11
    L8:
        r5 = q().getSecretMatchCard();
        goto L11
    L9:
        r5 = q().getNearbyMatchCard();
        goto L11
    L10:
        r5 = q().getSoulMatchCard();
        goto L11
    }

    @Override // com.yy.hiyo.matchlistbase.b
    public void Vr(long r4, @Nullable com.yy.hiyo.matchlistbase.callback.b r6) {
        com.yy.base.logger.m.l("MatchListService", "matchByMask", new Object[0]);
        MatchByMaskRequest r5 = new MatchByMaskRequest.Builder().select_sex(Long.valueOf(r4)).build();
        r.o().M(r5, new d(this, r6));
    }

    @Override // com.yy.hiyo.matchlistbase.b
    public boolean Y7() {
        return q().getAcData().getHasUpdate();
    }

    @Override // com.yy.hiyo.matchlistbase.b
    public void dB(@Nullable com.yy.hiyo.matchlistbase.ac.a r5) {
        if (q().getAcData().getHasUpdate() == false) goto L6;
        if (r5 == null) goto L8;
        r5.a(AcData.isActivity$default(q().getAcData(), false, 1, null));
        return;
    L8:
        return;
    L6:
        n(r5);
    }

    @Override // com.yy.hiyo.matchlistbase.b
    public void fJ(long r4, @Nullable com.yy.hiyo.matchlistbase.callback.c r6) {
        com.yy.base.logger.m.l("MatchListService", "matchByNearBy", new Object[0]);
        MatchByNearbyRequest r5 = new MatchByNearbyRequest.Builder().select_sex(Long.valueOf(r4)).build();
        r.o().M(r5, new e(this, r6));
    }

    @Override // com.yy.hiyo.matchlistbase.b
    @NotNull
    public MatchInfoData getData() {
        return q();
    }

    @Nullable
    public final com.yy.hiyo.matchlistbase.user.a i(@Nullable UserInfo r11) {
        if (r11 != null) goto L4;
        return null;
    L4:
        if (r11.rec_tags.isEmpty() == false) goto L8;
        Long r9 = r11.uid;
        Intrinsics.checkNotNullExpressionValue(r9, "userInfo.uid");
        com.yy.hiyo.matchlistbase.user.a r0 = new com.yy.hiyo.matchlistbase.user.c(r9.longValue());
        Integer r8 = r11.age;
        Intrinsics.checkNotNullExpressionValue(r8, "userInfo.age");
        r0.e(r8.intValue());
        String r7 = r11.avatar;
        Intrinsics.checkNotNullExpressionValue(r7, "userInfo.avatar");
        r0.f(r7);
        String r6 = r11.birth;
        Intrinsics.checkNotNullExpressionValue(r6, "userInfo.birth");
        r0.g(r6);
        String r5 = r11.location;
        Intrinsics.checkNotNullExpressionValue(r5, "userInfo.location");
        r0.h(r5);
        String r4 = r11.nickname;
        Intrinsics.checkNotNullExpressionValue(r4, "userInfo.nickname");
        r0.i(r4);
        Integer r3 = r11.sex;
        Intrinsics.checkNotNullExpressionValue(r3, "userInfo.sex");
        r0.j(r3.intValue());
    L6:
        Boolean r12 = r11.used_package;
        Intrinsics.checkNotNullExpressionValue(r12, "userInfo.used_package");
        r0.l(r12.booleanValue());
        return r0;
    L8:
        Long r10 = r11.uid;
        Intrinsics.checkNotNullExpressionValue(r10, "userInfo.uid");
        r0 = new com.yy.hiyo.matchlistbase.user.b(r10.longValue());
        Integer r13 = r11.age;
        Intrinsics.checkNotNullExpressionValue(r13, "userInfo.age");
        r0.e(r13.intValue());
        String r14 = r11.avatar;
        Intrinsics.checkNotNullExpressionValue(r14, "userInfo.avatar");
        r0.f(r14);
        String r15 = r11.birth;
        Intrinsics.checkNotNullExpressionValue(r15, "userInfo.birth");
        r0.g(r15);
        String r16 = r11.location;
        Intrinsics.checkNotNullExpressionValue(r16, "userInfo.location");
        r0.h(r16);
        String r17 = r11.nickname;
        Intrinsics.checkNotNullExpressionValue(r17, "userInfo.nickname");
        r0.i(r17);
        Integer r18 = r11.sex;
        Intrinsics.checkNotNullExpressionValue(r18, "userInfo.sex");
        r0.j(r18.intValue());
        List<Integer> r2 = r11.rec_tags;
        Intrinsics.checkNotNullExpressionValue(r2, "userInfo.rec_tags");
        r0.k(r2);
        goto L6
    }

    @Override // com.yy.hiyo.matchlistbase.b
    public void m() {
        com.yy.base.logger.m.l("MatchListService", "registerNotify", new Object[0]);
        r.o().B(this.d);
    }

    @Override // com.yy.framework.core.t
    public void notify(@Nullable y r3) {
        if (r3 == null) goto L4;
        Integer r4 = Integer.valueOf(r3.a);
    L5:
        int r0 = com.yy.framework.core.e.r;
        if (r4 != null) goto L9;
    L11:
        if (r4 == null) goto L16;
        r4.intValue();
        return;
    L16:
        return;
    L9:
        if (r4.intValue() != r0) goto L11;
        resetData();
        return;
    L4:
        r4 = null;
        goto L5
    }

    @Override // com.yy.hiyo.matchlistbase.b
    public void tn() {
        com.yy.base.logger.m.l("MatchListService", "queryQuestionResult", new Object[0]);
        GetQuestionnaireResultReq r0 = new GetQuestionnaireResultReq.Builder().build();
        r.o().M(r0, new g(this));
    }

    @Override // com.yy.hiyo.matchlistbase.b
    public void xz(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "source");
        WebEnvSettings r0 = new WebEnvSettings();
        r0.originUrl = UriProvider.f1(r3);
        r0.url = UriProvider.f1(r3);
        r0.isShowBackBtn = false;
        r0.isFullScreen = true;
        r0.disablePullRefresh = true;
        r0.usePageTitle = false;
        r0.webViewBackgroundColor = x0.b(R.color.transparent);
        r0.webWindowAnimator = false;
        r0.hideLastWindow = false;
        ((h0) ServiceManagerProxy.getService(h0.class)).loadUrl(r0);
    }
}
