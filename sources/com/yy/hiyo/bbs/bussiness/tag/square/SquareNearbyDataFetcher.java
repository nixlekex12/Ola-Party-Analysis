package com.yy.hiyo.bbs.bussiness.tag.square;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.data.BBSBlockBean;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import common.Page;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.bbs.srv.mgr.GetNearbyTabReq;
import net.ihago.bbs.srv.mgr.GetNearbyTabRes;
import net.ihago.bbs.srv.mgr.NearbyItem;
import net.ihago.bbs.srv.mgr.PostInfo;
import net.ihago.bbs.srv.mgr.TopicMarkType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class SquareNearbyDataFetcher {

    @NotNull
    public static final SquareNearbyDataFetcher a = null;

    @SourceDebugExtension
    public static final class a extends com.yy.hiyo.proto.callback.k<GetNearbyTabRes> {
        final /* synthetic */ TopicMarkType g;
        final /* synthetic */ com.yy.hiyo.bbs.bussiness.tag.bean.v h;
        final /* synthetic */ com.yy.appbase.common.f<Triple<com.yy.hiyo.bbs.bussiness.tag.square.v3.header.a, com.yy.hiyo.bbs.bussiness.tag.bean.u<com.yy.hiyo.bbs.base.bean.e0>, Boolean>> i;
        final /* synthetic */ com.yy.hiyo.bbs.g1 j;

        /* JADX INFO: renamed from: com.yy.hiyo.bbs.bussiness.tag.square.SquareNearbyDataFetcher$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class RunnableC1122a implements Runnable {
            final /* synthetic */ com.yy.appbase.common.f a;
            final /* synthetic */ int b;
            final /* synthetic */ String c;

            public RunnableC1122a(com.yy.appbase.common.f r1, int r2, String r3) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // java.lang.Runnable
            public final void run() {
                com.yy.appbase.common.f r0 = this.a;
                long r1 = this.b;
                String r3 = this.c;
                if (r3 != null) goto L6;
                r3 = "";
            L6:
                r0.a(r1, r3);
            }
        }

        @SourceDebugExtension
        public static final class b implements Runnable {
            final /* synthetic */ com.yy.appbase.common.f a;
            final /* synthetic */ long b;
            final /* synthetic */ String c;

            public b(com.yy.appbase.common.f r1, long r2, String r4) {
                this.a = r1;
                this.b = r2;
                this.c = r4;
            }

            @Override // java.lang.Runnable
            public final void run() {
                com.yy.appbase.common.f r0 = this.a;
                long r1 = this.b;
                String r3 = this.c;
                if (r3 != null) goto L6;
                r3 = "";
            L6:
                r0.a(r1, r3);
            }
        }

        a(TopicMarkType r1, com.yy.hiyo.bbs.bussiness.tag.bean.v r2, com.yy.appbase.common.f<Triple<com.yy.hiyo.bbs.bussiness.tag.square.v3.header.a, com.yy.hiyo.bbs.bussiness.tag.bean.u<com.yy.hiyo.bbs.base.bean.e0>, Boolean>> r3, com.yy.hiyo.bbs.g1 r4) {
            this.g = r1;
            this.h = r2;
            this.i = r3;
            this.j = r4;
            super("Ibbs.GetNearbyTabReq");
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetNearbyTabRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r6, int r7) {
            super.u(r6, r7);
            com.yy.base.logger.m.l("BbsSquareSquareNearbyDataFetcher", "fetchTopicTypeData(type=" + this.g + ", paging=" + this.h + ") error, code=" + r7 + ", msg=" + r6, new Object[0]);
            com.yy.base.taskexecutor.u.X(new RunnableC1122a(this.i, r7, r6), 0);
            this.j.a(false, (long) r7);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetNearbyTabRes) r1, r2, r4);
        }

        public void x(@NotNull GetNearbyTabRes r5, long r6, @Nullable String r8) {
            Intrinsics.checkNotNullParameter(r5, CrashHianalyticsData.MESSAGE);
            super.w(r5, r6, r8);
            StringBuilder r0 = new StringBuilder();
            r0.append("fetchTopicTypeData(type=");
            r0.append(this.g);
            r0.append(", paging=");
            r0.append(this.h);
            r0.append("), size=");
            List<NearbyItem> r1 = r5.items;
            if (r1 != null) goto L5;
            r1 = kotlin.collections.r.m();
        L5:
            r0.append(r1.size());
            r0.append(" code:");
            r0.append(r6);
            r0.append(" success");
            com.yy.base.logger.m.l("BbsSquareSquareNearbyDataFetcher", r0.toString(), new Object[0]);
            if (q(r6) == false) goto L8;
            SquareNearbyDataFetcher.d(SquareNearbyDataFetcher.a, r5, this.i);
            this.j.a(true, r6);
            return;
        L8:
            com.yy.base.taskexecutor.u.X(new b(this.i, r6, r8), 0);
            this.j.a(false, r6);
        }
    }

    static {
        a = new SquareNearbyDataFetcher();
    }

    private SquareNearbyDataFetcher() {
    }

    public static /* synthetic */ void a(TopicMarkType r0, com.yy.hiyo.bbs.bussiness.tag.bean.v r1, String r2, com.yy.appbase.common.f r3, boolean r4) {
        g(r0, r1, r2, r3, r4);
    }

    public static /* synthetic */ void b(Function1 r0, ArrayList r1) {
        j(r0, r1);
    }

    public static final /* synthetic */ List c(SquareNearbyDataFetcher r0, List r1, ArrayList r2) {
        return r0.e(r1, r2);
    }

    public static final /* synthetic */ void d(SquareNearbyDataFetcher r0, GetNearbyTabRes r1, com.yy.appbase.common.f r2) {
        r0.k(r1, r2);
    }

    private final List<com.yy.hiyo.bbs.base.bean.e0> e(List<NearbyItem> r8, ArrayList<BBSBlockBean> r9) {
        ArrayList r0 = new ArrayList();
        Iterator<T> r10 = r8.iterator();
    L4:
        if (r10.hasNext() == false) goto L19;
        NearbyItem r1 = (NearbyItem) r10.next();
        com.yy.hiyo.bbs.base.q r2 = com.yy.hiyo.bbs.base.q.a;
        PostInfo r3 = r1.post;
        Intrinsics.checkNotNullExpressionValue(r3, "it.post");
        BasePostInfo r4 = r2.f(r3, "");
        if (r4 == null) goto L4;
        Object r5 = null;
        if (r9 == null) goto L16;
        Iterator<T> r6 = r9.iterator();
    L11:
        if (r6.hasNext() == false) goto L15;
        Object r7 = r6.next();
        if (Intrinsics.c(((BBSBlockBean) r7).getPostId(), r4.getPostId()) == false) goto L11;
        r5 = r7;
    L15:
        r5 = (BBSBlockBean) r5;
    L16:
        if (r5 != null) goto L4;
        r0.add(r4);
        goto L4
    L19:
        if ((!r0.isEmpty()) == false) goto L21;
        r0.add(0, new com.yy.hiyo.bbs.base.bean.t0());
    L21:
        return r0;
    }

    private static final void g(TopicMarkType r7, com.yy.hiyo.bbs.bussiness.tag.bean.v r8, String r9, com.yy.appbase.common.f r10, boolean r11) {
        Intrinsics.checkNotNullParameter(r7, "$type");
        Intrinsics.checkNotNullParameter(r8, "$paging");
        Intrinsics.checkNotNullParameter(r10, "$callback");
        a.h(r7, r8, r9, r10, r11);
    }

    private final void h(TopicMarkType r7, com.yy.hiyo.bbs.bussiness.tag.bean.v r8, String r9, com.yy.appbase.common.f<Triple<com.yy.hiyo.bbs.bussiness.tag.square.v3.header.a, com.yy.hiyo.bbs.bussiness.tag.bean.u<com.yy.hiyo.bbs.base.bean.e0>, Boolean>> r10, boolean r11) {
        Page r12 = new Page.Builder().snap(Long.valueOf(r8.c())).offset(Long.valueOf(r8.b())).limit(Long.valueOf(r8.a())).build();
        com.yy.location.e r13 = com.yy.location.d.f(true);
        com.yy.appbase.service.g0 r0 = (com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class);
        Long r1 = null;
        if (r0 == null) goto L5;
        UserInfoKS r2 = r0.u3(com.yy.appbase.account.b.n());
    L6:
        if (r2 == null) goto L8;
        String r3 = r2.birthday;
    L9:
        int r4 = com.yy.base.utils.m.e(r3);
        Object r5 = com.yy.framework.core.v.r().i(com.yy.hiyo.login.base.k.b);
        GetNearbyTabReq.Builder r14 = new GetNearbyTabReq.Builder().page(r12);
        float r6 = 0.0f;
        if (r13 == null) goto L12;
        float r15 = (float) r13.e();
    L13:
        GetNearbyTabReq.Builder r16 = r14.lat(Float.valueOf(r15));
        if (r13 == null) goto L16;
        r6 = (float) r13.f();
    L16:
        GetNearbyTabReq.Builder r17 = r16.lng(Float.valueOf(r6));
        if ((r5 instanceof Long) == false) goto L19;
        r1 = (Long) r5;
    L19:
        if (r1 == null) goto L21;
        long r18 = r1.longValue();
    L22:
        GetNearbyTabReq r19 = r17.sex(Long.valueOf(r18)).age(Integer.valueOf(r4)).build();
        com.yy.base.logger.m.l("BbsSquareSquareNearbyDataFetcher", "fetchTopicTypeData(type=" + r7 + ", paging=" + r8 + ')', new Object[0]);
        com.yy.hiyo.proto.r.o().H(r19, new a(r7, r8, r10, com.yy.hiyo.bbs.b.a.a("BbsSquareSquareNearbyDataFetcher", "bbs/fetchTopicTypeData")));
        return;
    L21:
        r18 = 0;
        goto L22
    L12:
        r15 = 0.0f;
        goto L13
    L8:
        r3 = null;
        goto L9
    L5:
        r2 = null;
        goto L6
    }

    private final void i(final Function1<? super ArrayList<BBSBlockBean>, Unit> r4) {
        com.yy.appbase.service.o r0 = (com.yy.appbase.service.o) ServiceManagerProxy.getService(com.yy.appbase.service.o.class);
        if (r0 == null) goto L5;
        com.yy.appbase.data.j r1 = r0.Pk(BBSBlockBean.class);
    L6:
        if (r1 == null) goto L8;
        r1.F(new a1(r4));
        return;
    L8:
        r4.invoke(null);
        return;
    L5:
        r1 = null;
        goto L6
    }

    private static final void j(Function1 r1, ArrayList r2) {
        Intrinsics.checkNotNullParameter(r1, "$callback");
        r1.invoke(r2);
    }

    private final void k(final GetNearbyTabRes r2, final com.yy.appbase.common.f<Triple<com.yy.hiyo.bbs.bussiness.tag.square.v3.header.a, com.yy.hiyo.bbs.bussiness.tag.bean.u<com.yy.hiyo.bbs.base.bean.e0>, Boolean>> r3) {
        i(new SquareNearbyDataFetcher$onGetTabPageRes$1(r2, r3));
    }

    public final void f(@NotNull final TopicMarkType r8, @NotNull final com.yy.hiyo.bbs.bussiness.tag.bean.v r9, @Nullable final String r10, @NotNull final com.yy.appbase.common.f<Triple<com.yy.hiyo.bbs.bussiness.tag.square.v3.header.a, com.yy.hiyo.bbs.bussiness.tag.bean.u<com.yy.hiyo.bbs.base.bean.e0>, Boolean>> r11, final boolean r12) {
        Intrinsics.checkNotNullParameter(r8, "type");
        Intrinsics.checkNotNullParameter(r9, "paging");
        Intrinsics.checkNotNullParameter(r11, "callback");
        com.yy.base.taskexecutor.u.q(new z0(r8, r9, r10, r11, r12));
    }
}
