package com.yy.hiyo.channel.service.paidlive;

import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.squareup.wire.AndroidMessage;
import com.yy.base.logger.m;
import com.yy.hiyo.channel.base.bean.b1;
import com.yy.hiyo.channel.base.bean.c1;
import com.yy.hiyo.channel.base.bean.d1;
import com.yy.hiyo.channel.base.service.PaidLiveData;
import com.yy.hiyo.channel.base.service.a1;
import com.yy.hiyo.proto.callback.k;
import com.yy.hiyo.proto.l;
import com.yy.hiyo.proto.p0;
import com.yy.hiyo.proto.r;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.paidshow.ConfigInfo;
import net.ihago.channel.srv.paidshow.GetPaidStatusReq;
import net.ihago.channel.srv.paidshow.GetPaidStatusRes;
import net.ihago.channel.srv.paidshow.GetPermitReq;
import net.ihago.channel.srv.paidshow.PayTicketReq;
import net.ihago.channel.srv.paidshow.PayTicketRes;
import net.ihago.channel.srv.paidshow.SetConfigReq;
import net.ihago.channel.srv.paidshow.SetConfigRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class PaidLiveService implements a1 {

    @NotNull
    public static final a c = null;

    @NotNull
    private final net.ihago.channel.srv.paidshow.a a;

    @NotNull
    private final ConcurrentHashMap<String, PaidLiveData> b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends k<SetConfigRes> {
        final /* synthetic */ PaidLiveService g;
        final /* synthetic */ String h;
        final /* synthetic */ c1 i;
        final /* synthetic */ com.yy.appbase.callback.b<Unit> j;

        b(PaidLiveService r1, String r2, c1 r3, com.yy.appbase.callback.b<Unit> r4) {
            this.g = r1;
            this.h = r2;
            this.i = r3;
            this.j = r4;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((SetConfigRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r5, int r6) {
            super.u(r5, r6);
            m.l("PaidLiveService", "changePaidLiveSetting onError code=" + r6 + ", reason=" + r5, new Object[0]);
            com.yy.appbase.callback.b<Unit> r0 = this.j;
            if (r0 == null) goto L6;
            r0.W8(r6, r5, new Object[0]);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((SetConfigRes) r1, r2, r4);
        }

        public void x(@NotNull SetConfigRes r11, long r12, @Nullable String r14) {
            Intrinsics.checkNotNullParameter(r11, "res");
            m.l("PaidLiveService", "changePaidLiveSetting code=" + r12 + ", res=" + r11, new Object[0]);
            super.w(r11, r12, r14);
            if (r.u(r12) == false) goto L7;
            this.g.zI(this.h).setConfig(b1.b(this.g.zI(this.h).getConfig(), null, null, 0, this.i.a(), 7, null));
            com.yy.appbase.callback.b<Unit> r13 = this.j;
            if (r13 == null) goto L11;
            r13.O1(null, new Object[0]);
            return;
        L11:
            return;
        L7:
            com.yy.appbase.callback.b<Unit> r15 = this.j;
            if (r15 == null) goto L13;
            r15.W8((int) r12, r14, new Object[0]);
            return;
        }
    }

    public static final class c extends k<PayTicketRes> {
        final /* synthetic */ com.yy.appbase.callback.b<Unit> g;

        c(com.yy.appbase.callback.b<Unit> r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((PayTicketRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r5, int r6) {
            super.u(r5, r6);
            m.l("PaidLiveService", "payForLive onError code=" + r6 + ", reason=" + r5, new Object[0]);
            com.yy.appbase.callback.b<Unit> r0 = this.g;
            if (r0 == null) goto L6;
            r0.W8(r6, r5, new Object[0]);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((PayTicketRes) r1, r2, r4);
        }

        public void x(@NotNull PayTicketRes r5, long r6, @Nullable String r8) {
            Intrinsics.checkNotNullParameter(r5, "res");
            m.l("PaidLiveService", "payForLive code=" + r6 + ", res=" + r5, new Object[0]);
            super.w(r5, r6, r8);
            if (r.u(r6) == false) goto L7;
            com.yy.appbase.callback.b<Unit> r7 = this.g;
            if (r7 == null) goto L11;
            r7.O1(null, new Object[0]);
            return;
        L11:
            return;
        L7:
            com.yy.appbase.callback.b<Unit> r9 = this.g;
            if (r9 == null) goto L13;
            r9.W8((int) r6, String.valueOf(r5.ticket), new Object[0]);
            return;
        }
    }

    public static final class d extends k<GetPaidStatusRes> {
        final /* synthetic */ Function1<d1, Unit> g;

        /* JADX WARN: Multi-variable type inference failed */
        d(Function1<? super d1, Unit> r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetPaidStatusRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r12, int r13) {
            super.u(r12, r13);
            m.l("PaidLiveService", "requestStreamRemainTime onError code=" + r13 + ", reason=" + r12, new Object[0]);
            this.g.invoke(new d1(-1, -1, 0, 0, 8, null));
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetPaidStatusRes) r1, r2, r4);
        }

        public void x(@NotNull GetPaidStatusRes r12, long r13, @Nullable String r15) {
            Intrinsics.checkNotNullParameter(r12, "res");
            super.w(r12, r13, r15);
            m.l("PaidLiveService", "requestStreamRemainTime code=" + r13 + ", res=" + r12, new Object[0]);
            if (r.u(r13) == true) goto L5;
        L7:
            this.g.invoke(new d1(-1, -1, 0, 0, 8, null));
            return;
        L5:
            if (r12.status.is_paid.booleanValue() == true) goto L7;
            Function1<d1, Unit> r14 = this.g;
            Long r16 = r12.status.remain_free_time;
            Intrinsics.checkNotNullExpressionValue(r16, "res.status.remain_free_time");
            long r1 = r16.longValue();
            Long r17 = r12.status.viewer_free_time;
            Intrinsics.checkNotNullExpressionValue(r17, "res.status.viewer_free_time");
            long r3 = r17.longValue();
            Long r18 = r12.status.ticket;
            Intrinsics.checkNotNullExpressionValue(r18, "res.status.ticket");
            long r5 = r18.longValue();
            Long r19 = r12.status.show_elapsed;
            Intrinsics.checkNotNullExpressionValue(r19, "res.status.show_elapsed");
            r14.invoke(new d1(r1, r3, r5, r19.longValue()));
        }
    }

    static {
        c = new a(null);
    }

    public PaidLiveService() {
        p0.a r0 = p0.a;
        Object r1 = net.ihago.channel.srv.paidshow.a.class.newInstance();
        Intrinsics.checkNotNullExpressionValue(r1, "T::class.java.newInstance()");
        this.a = (net.ihago.channel.srv.paidshow.a) ((l) r1);
        this.b = new ConcurrentHashMap();
    }

    @Override // com.yy.hiyo.channel.base.service.a1
    public void DC(@NotNull String r5, @NotNull c1 r6, @Nullable com.yy.appbase.callback.b<Unit> r7) {
        Intrinsics.checkNotNullParameter(r5, "cid");
        Intrinsics.checkNotNullParameter(r6, "setting");
        m.l("PaidLiveService", "requestStreamRemainTime setting=" + r6, new Object[0]);
        r.o().N(r5, new SetConfigReq.Builder().cid(r5).config_info(new ConfigInfo.Builder().ticket(Long.valueOf(r6.c())).viewer(Long.valueOf(r6.b())).disable_ticket_remind(Boolean.valueOf(r6.a() ^ true)).build()).build(), new b(this, r5, r6, r7));
    }

    @Override // com.yy.hiyo.channel.base.service.a1
    public void LK(@NotNull String r4, long r5, @Nullable com.yy.appbase.callback.b<Unit> r7) {
        Intrinsics.checkNotNullParameter(r4, "cid");
        m.l("PaidLiveService", "payForLive cid=" + r4 + ", price=" + r5, new Object[0]);
        r.o().N(r4, new PayTicketReq.Builder().cid(r4).ticket(Long.valueOf(r5)).build(), new c(r7));
    }

    @Override // com.yy.hiyo.channel.base.service.a1
    public void c7(@NotNull final String r4, @NotNull final com.yy.appbase.callback.b<b1> r5) {
        Intrinsics.checkNotNullParameter(r4, "cid");
        Intrinsics.checkNotNullParameter(r5, "callback");
        m.l("PaidLiveService", "requestConfig cid=" + r4, new Object[0]);
        GetPermitReq r0 = new GetPermitReq.Builder().build();
        net.ihago.channel.srv.paidshow.a r1 = this.a;
        Intrinsics.checkNotNullExpressionValue(r0, HiAnalyticsConstant.Direction.REQUEST);
        r1.a(r0).d(r4).a().a(new PaidLiveService$requestConfig$1(this, r4, r5)).a(new PaidLiveService$requestConfig$2(r5));
    }

    @Override // com.yy.hiyo.channel.base.service.a1
    @NotNull
    public PaidLiveData zI(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "cid");
        if (r3.length() != 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L8;
        r3 = "uid_" + com.yy.appbase.account.b.n();
    L8:
        ConcurrentHashMap<String, PaidLiveData> r1 = this.b;
        PaidLiveData r2 = r1.get(r3);
        if (r2 != null) goto L14;
        r2 = new PaidLiveData();
        PaidLiveData r4 = r1.putIfAbsent(r3, r2);
        if (r4 == null) goto L14;
        r2 = r4;
    L14:
        Intrinsics.checkNotNullExpressionValue(r2, "dataMap.getOrPut(key) { PaidLiveData() }");
        return r2;
    L5:
        r0 = false;
        goto L6
    }

    @Override // com.yy.hiyo.channel.base.service.a1
    public void zs(@NotNull String r4, @NotNull Function1<? super d1, Unit> r5) {
        Intrinsics.checkNotNullParameter(r4, "cid");
        Intrinsics.checkNotNullParameter(r5, "callback");
        GetPaidStatusReq r0 = new GetPaidStatusReq.Builder().cid(r4).build();
        r.o().N(r4, r0, new d(r5));
    }
}
