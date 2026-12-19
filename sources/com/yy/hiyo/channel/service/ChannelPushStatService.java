package com.yy.hiyo.channel.service;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.yy.appbase.data.ChannelPushFlagDBBean;
import com.yy.appbase.data.ChannelPushStatDBBean;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.config.ChannelPushConfig;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.mgr.DoNotDisturbReq;
import net.ihago.channel.srv.mgr.DoNotDisturbRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class ChannelPushStatService implements com.yy.appbase.service.k {

    @NotNull
    private final String a;

    @NotNull
    private final kotlin.j b;

    @Nullable
    private com.yy.appbase.data.j<com.yy.appbase.data.b> c;

    @NotNull
    private final kotlin.j d;

    public static final class a extends com.yy.hiyo.proto.callback.d<DoNotDisturbRes> {
        final /* synthetic */ com.yy.base.callback.a<Boolean> d;

        a(com.yy.base.callback.a<Boolean> r1) {
            this.d = r1;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r1, @Nullable String r2, int r3) {
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r1) {
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(DoNotDisturbRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull DoNotDisturbRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, CrashHianalyticsData.MESSAGE);
            super.l(r2, r3, r5);
            if (com.yy.hiyo.proto.r.u(r3) == false) goto L5;
            com.yy.base.callback.a<Boolean> r4 = this.d;
            Boolean r6 = Boolean.TRUE;
        L6:
            r4.onResponse(r6);
            return;
        L5:
            r4 = this.d;
            r6 = Boolean.FALSE;
            goto L6
        }
    }

    @SourceDebugExtension
    public static final class b implements com.yy.base.callback.a<Boolean> {
        final /* synthetic */ ArrayList<Object> a;
        final /* synthetic */ ChannelPushStatService b;
        final /* synthetic */ String c;

        b(ArrayList<Object> r1, ChannelPushStatService r2, String r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        public void a(@Nullable Boolean r3) {
            ArrayList<Object> r4 = this.a;
            Intrinsics.checkNotNullExpressionValue(r4, "flag");
            Object r5 = kotlin.collections.r.k0(r4, 0);
            if ((r5 instanceof ChannelPushFlagDBBean) == false) goto L5;
            ChannelPushFlagDBBean r6 = (ChannelPushFlagDBBean) r5;
        L6:
            if (r6 != null) goto L8;
            r6 = new ChannelPushFlagDBBean();
            r6.setCid(this.c);
        L8:
            r6.setFlag(1);
            com.yy.appbase.data.j r1 = ChannelPushStatService.l(this.b);
            if (r1 == null) goto L12;
            r1.U(r6, true);
            return;
        L12:
            return;
        L5:
            r6 = null;
            goto L6
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(Boolean r1) {
            a(r1);
        }
    }

    public ChannelPushStatService() {
        this.a = "ChannelPushStatisService";
        this.b = kotlin.k.b(ChannelPushStatService$statCache$2.INSTANCE);
        this.d = kotlin.k.b(ChannelPushStatService$config$2.INSTANCE);
    }

    private static final void A(ChannelPushStatService r8, String r9, int r10, int r11, ArrayList r12, ArrayList r13) {
        Intrinsics.checkNotNullParameter(r8, "this$0");
        Intrinsics.checkNotNullParameter(r9, "$cid");
        ArrayList r0 = new ArrayList();
        Intrinsics.checkNotNullExpressionValue(r13, "all");
        ArrayList r1 = new ArrayList();
        Iterator r14 = r13.iterator();
    L4:
        if (r14.hasNext() == false) goto L8;
        Object r2 = r14.next();
        if (Intrinsics.c(((ChannelPushStatDBBean) r2).getCid(), r9) == false) goto L4;
        r1.add(r2);
        goto L4
    L8:
        Iterator r15 = r1.iterator();
        ChannelPushStatDBBean r3 = null;
        int r4 = 0;
        int r5 = 0;
        int r6 = 0;
    L10:
        if (r15.hasNext() == false) goto L19;
        ChannelPushStatDBBean r7 = (ChannelPushStatDBBean) r15.next();
        if (r7.getDate() >= r11) goto L13;
        Intrinsics.checkNotNullExpressionValue(r7, "it");
        r0.add(r7);
        goto L10
    L13:
        r6 = r6 + 1;
        if (r7.getDate() == r10) goto L15;
        r4 = r4 + r7.getRecCount();
        r5 = r5 + r7.getClickCount();
        goto L10
    L15:
        r3 = r7;
        goto L10
    L19:
        if (r4 > r8.t().getRecPushThreshold()) goto L21;
    L25:
        com.yy.appbase.data.j<ChannelPushStatDBBean> r16 = r8.v();
        if (r16 == null) goto L28;
        r16.A(r0);
    L28:
        if (r3 != null) goto L30;
        r3 = new ChannelPushStatDBBean();
        r3.setItemId(r9 + '#' + r10);
        r3.setCid(r9);
        r3.setRecCount(0);
        r3.setClickCount(0);
        r3.setDate(r10);
    L30:
        r3.setRecCount(r3.getRecCount() + 1);
        com.yy.appbase.data.j<ChannelPushStatDBBean> r17 = r8.v();
        if (r17 == null) goto L48;
        r17.U(r3, true);
        return;
    L48:
        return;
    L21:
        if (r5 >= r8.t().getClickPushThreshold()) goto L25;
        if (r6 <= 3) goto L25;
        r8.s(r9, true, new b(r12, r8, r9));
        goto L25
    }

    private static final void C(com.yy.base.callback.a r4, ChannelPushStatService r5, String r6, ArrayList r7) {
        Intrinsics.checkNotNullParameter(r4, "$callback");
        Intrinsics.checkNotNullParameter(r5, "this$0");
        Intrinsics.checkNotNullParameter(r6, "$cid");
        Intrinsics.checkNotNullExpressionValue(r7, "it");
        Object r1 = kotlin.collections.r.k0(r7, 0);
        ChannelPushFlagDBBean r3 = null;
        if ((r1 instanceof ChannelPushFlagDBBean) == false) goto L5;
        ChannelPushFlagDBBean r2 = (ChannelPushFlagDBBean) r1;
    L6:
        if (r2 == null) goto L8;
        int r8 = r2.getFlag();
    L9:
        r4.onResponse(Integer.valueOf(r8));
        if (r8 != 1) goto L21;
        Object r9 = kotlin.collections.r.k0(r7, 0);
        if ((r9 instanceof ChannelPushFlagDBBean) == false) goto L14;
        r3 = (ChannelPushFlagDBBean) r9;
    L14:
        if (r3 != null) goto L16;
        r3 = new ChannelPushFlagDBBean();
        r3.setCid(r6);
    L16:
        r3.setFlag(2);
        com.yy.appbase.data.j<com.yy.appbase.data.b> r10 = r5.u();
        if (r10 == null) goto L19;
        r10.U(r3, true);
    L19:
        r5.n(r6);
        return;
    L21:
        return;
    L8:
        r8 = 0;
        goto L9
    L5:
        r2 = null;
        goto L6
    }

    public static /* synthetic */ void b(ChannelPushStatService r0, String r1, ArrayList r2) {
        x(r0, r1, r2);
    }

    public static /* synthetic */ void c(ChannelPushStatService r0, String r1, ArrayList r2) {
        y(r0, r1, r2);
    }

    public static /* synthetic */ void d(ChannelPushStatService r0, String r1, ArrayList r2) {
        z(r0, r1, r2);
    }

    public static /* synthetic */ void e(com.yy.base.callback.a r0, ChannelPushStatService r1, String r2, ArrayList r3) {
        C(r0, r1, r2, r3);
    }

    public static /* synthetic */ void f(Boolean r0) {
        q(r0);
    }

    public static /* synthetic */ void h(ChannelPushStatService r0, String r1, int r2, int r3, ArrayList r4, ArrayList r5) {
        A(r0, r1, r2, r3, r4, r5);
    }

    public static /* synthetic */ void i(String r0, ChannelPushStatService r1, ArrayList r2) {
        p(r0, r1, r2);
    }

    public static final /* synthetic */ com.yy.appbase.data.j l(ChannelPushStatService r0) {
        return r0.u();
    }

    private final void n(final String r3) {
        com.yy.appbase.data.j<ChannelPushStatDBBean> r0 = v();
        if (r0 == null) goto L6;
        r0.F(new m(r3, this));
        return;
    }

    private static final void p(String r3, ChannelPushStatService r4, ArrayList r5) {
        Intrinsics.checkNotNullParameter(r3, "$cid");
        Intrinsics.checkNotNullParameter(r4, "this$0");
        Intrinsics.checkNotNullExpressionValue(r5, "statBeans");
        ArrayList r0 = new ArrayList();
        Iterator r6 = r5.iterator();
    L4:
        if (r6.hasNext() == false) goto L8;
        Object r1 = r6.next();
        if (Intrinsics.c(((ChannelPushStatDBBean) r1).getCid(), r3) == false) goto L4;
        r0.add(r1);
        goto L4
    L8:
        com.yy.appbase.data.j<ChannelPushStatDBBean> r7 = r4.v();
        if (r7 == null) goto L17;
        r7.A(r0);
        return;
    }

    private static final void q(Boolean r0) {
    }

    private final void s(String r3, boolean r4, com.yy.base.callback.a<Boolean> r5) {
        com.yy.hiyo.proto.r.o().N(r3, new DoNotDisturbReq.Builder().cid(r3).notify(Boolean.valueOf(!r4)).build(), new a(r5));
    }

    private final ChannelPushConfig.ChannelPushConfigBean t() {
        return (ChannelPushConfig.ChannelPushConfigBean) this.d.getValue();
    }

    private final com.yy.appbase.data.j<com.yy.appbase.data.b> u() {
        if (this.c != null) goto L6;
        this.c = ((com.yy.appbase.service.o) ServiceManagerProxy.c().U(com.yy.appbase.service.o.class)).Pk(ChannelPushFlagDBBean.class);
    L6:
        return this.c;
    }

    private final com.yy.appbase.data.j<ChannelPushStatDBBean> v() {
        return (com.yy.appbase.data.j) this.b.getValue();
    }

    private static final void x(final ChannelPushStatService r3, final String r4, ArrayList r5) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullParameter(r4, "$cid");
        Intrinsics.checkNotNullExpressionValue(r5, "flag");
        int r0 = 0;
        Object r6 = kotlin.collections.r.k0(r5, 0);
        if ((r6 instanceof ChannelPushFlagDBBean) == false) goto L5;
        ChannelPushFlagDBBean r7 = (ChannelPushFlagDBBean) r6;
    L6:
        if (r7 == null) goto L8;
        r0 = r7.getFlag();
    L8:
        if (r0 != 0) goto L13;
        String r8 = com.yy.base.utils.m.b(System.currentTimeMillis(), "yyyyMMdd");
        com.yy.appbase.data.j<ChannelPushStatDBBean> r1 = r3.v();
        if (r1 == null) goto L14;
        r1.H(r4 + '#' + r8, new n(r3, r4));
        return;
    L14:
        return;
    L13:
        return;
    L5:
        r7 = null;
        goto L6
    }

    private static final void y(ChannelPushStatService r1, String r2, ArrayList r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$cid");
        Intrinsics.checkNotNullExpressionValue(r3, "it");
        Object r4 = kotlin.collections.r.k0(r3, 0);
        if ((r4 instanceof ChannelPushStatDBBean) == false) goto L5;
        ChannelPushStatDBBean r5 = (ChannelPushStatDBBean) r4;
    L6:
        if (r5 == null) goto L11;
        r5.setClickCount(r5.getClickCount() + 1);
        com.yy.appbase.data.j<ChannelPushStatDBBean> r6 = r1.v();
        if (r6 == null) goto L12;
        r6.U(r5, true);
        return;
    L12:
        return;
    L11:
        return;
    L5:
        r5 = null;
        goto L6
    }

    private static final void z(final ChannelPushStatService r9, final String r10, final ArrayList r11) {
        Intrinsics.checkNotNullParameter(r9, "this$0");
        Intrinsics.checkNotNullParameter(r10, "$cid");
        Intrinsics.checkNotNullExpressionValue(r11, "flag");
        int r0 = 0;
        Object r1 = kotlin.collections.r.k0(r11, 0);
        if ((r1 instanceof ChannelPushFlagDBBean) == false) goto L5;
        ChannelPushFlagDBBean r2 = (ChannelPushFlagDBBean) r1;
    L6:
        if (r2 == null) goto L8;
        r0 = r2.getFlag();
    L8:
        if (r0 != 0) goto L13;
        String r3 = com.yy.base.utils.m.b(System.currentTimeMillis(), "yyyyMMdd");
        Intrinsics.checkNotNullExpressionValue(r3, "dateToString(System.curr…TimeMillis(), \"yyyyMMdd\")");
        final int r6 = Integer.parseInt(r3);
        String r4 = com.yy.base.utils.m.b(System.currentTimeMillis() - (com.yy.base.utils.m.a * ((long) 3)), "yyyyMMdd");
        Intrinsics.checkNotNullExpressionValue(r4, "dateToString(System.curr…Y_MILLIS * 3, \"yyyyMMdd\")");
        final int r7 = Integer.parseInt(r4);
        com.yy.appbase.data.j<ChannelPushStatDBBean> r5 = r9.v();
        if (r5 == null) goto L14;
        r5.F(new k(r9, r10, r6, r7, r11));
        return;
    L14:
        return;
    L13:
        return;
    L5:
        r2 = null;
        goto L6
    }

    @Override // com.yy.appbase.service.k
    public void Bw(@NotNull String r4, boolean r5) {
        Intrinsics.checkNotNullParameter(r4, "cid");
        com.yy.base.logger.m.l(this.a, "disableDoNotDisturb " + r4 + ", " + r5, new Object[0]);
        s(r4, false, new j());
    }

    @Override // com.yy.appbase.service.k
    public void Hu(@NotNull final String r4) {
        Intrinsics.checkNotNullParameter(r4, "cid");
        if (t().getAutoEnableDnd() == true) goto L5;
        return;
    L5:
        com.yy.base.logger.m.l(this.a, "onPushClick " + r4, new Object[0]);
        com.yy.appbase.data.j<com.yy.appbase.data.b> r0 = u();
        if (r0 == null) goto L9;
        r0.H(r4, new l(this, r4));
        return;
    }

    @Override // com.yy.appbase.service.k
    public void bq(@NotNull final String r4) {
        Intrinsics.checkNotNullParameter(r4, "cid");
        if (t().getAutoEnableDnd() == true) goto L5;
        return;
    L5:
        com.yy.base.logger.m.l(this.a, "onPushReceive " + r4, new Object[0]);
        com.yy.appbase.data.j<com.yy.appbase.data.b> r0 = u();
        if (r0 == null) goto L9;
        r0.H(r4, new h(this, r4));
        return;
    }

    @Override // com.yy.appbase.service.k
    public void gv(@NotNull final String r3, @NotNull final com.yy.base.callback.a<Integer> r4) {
        Intrinsics.checkNotNullParameter(r3, "cid");
        Intrinsics.checkNotNullParameter(r4, "callback");
        com.yy.appbase.data.j<com.yy.appbase.data.b> r0 = u();
        if (r0 == null) goto L6;
        r0.H(r3, new i(r4, this, r3));
        return;
    }
}
