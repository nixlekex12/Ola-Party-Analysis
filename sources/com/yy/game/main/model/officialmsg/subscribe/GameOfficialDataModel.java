package com.yy.game.main.model.officialmsg.subscribe;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yy.appbase.data.SubAccountDBBean;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.proto.l;
import com.yy.hiyo.proto.p0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.o;
import net.ihago.base.api.subaccount.BatchGetSAInfoReq;
import net.ihago.base.api.subaccount.DoNotDisturbReq;
import net.ihago.base.api.subaccount.DoNotDisturbResp;
import net.ihago.base.api.subaccount.GetMySubAccountInfoReq;
import net.ihago.base.api.subaccount.GetMySubAccountInfoResp;
import net.ihago.base.api.subaccount.GetMySubAccountsReq;
import net.ihago.base.api.subaccount.GetMySubAccountsResp;
import net.ihago.base.api.subaccount.SubReq;
import net.ihago.base.api.subaccount.SubResp;
import net.ihago.base.api.subaccount.UnSubReq;
import net.ihago.base.api.subaccount.UnSubResp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class GameOfficialDataModel {

    @NotNull
    public static final GameOfficialDataModel a = null;

    @NotNull
    private static final Map<String, SubAccountDBBean> b = null;

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ com.yy.appbase.callback.b a;
        final /* synthetic */ List b;

        public a(com.yy.appbase.callback.b r1, List r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.yy.appbase.callback.b r0 = this.a;
            if (r0 == null) goto L11;
            List r1 = this.b;
            ArrayList r2 = new ArrayList(r.w(r1, 10));
            Iterator r3 = r1.iterator();
        L6:
            if (r3.hasNext() == false) goto L8;
            Object r4 = ((Pair) r3.next()).getSecond();
            Intrinsics.e(r4);
            r2.add((SubAccountDBBean) r4);
            goto L6
        L8:
            r0.O1(r2, new Object[]{""});
            return;
        }
    }

    public static final class b extends com.yy.hiyo.proto.callback.d<DoNotDisturbResp> {
        b() {
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r2, @Nullable String r3, int r4) {
            m.l(com.yy.appbase.extensions.b.a(this), "doNotDisturb retryWhenError", new Object[0]);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r4) {
            m.l(com.yy.appbase.extensions.b.a(this), "doNotDisturb retryWhenTimeout", new Object[0]);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(DoNotDisturbResp r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull DoNotDisturbResp r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, CrashHianalyticsData.MESSAGE);
            super.l(r2, r3, r5);
            m.l(com.yy.appbase.extensions.b.a(this), "doNotDisturb code=%s, msg=%s", new Object[]{Long.valueOf(r3), r5});
        }
    }

    public static final class c extends com.yy.hiyo.proto.callback.d<GetMySubAccountInfoResp> {
        final /* synthetic */ com.yy.appbase.callback.b<GetMySubAccountInfoResp> d;

        c(com.yy.appbase.callback.b<GetMySubAccountInfoResp> r1) {
            this.d = r1;
        }

        public static /* synthetic */ void m(com.yy.appbase.callback.b r0) {
            q(r0);
        }

        public static /* synthetic */ void n(com.yy.appbase.callback.b r0, int r1, String r2) {
            p(r0, r1, r2);
        }

        private static final void p(com.yy.appbase.callback.b r1, int r2, String r3) {
            Intrinsics.checkNotNullParameter(r1, "$callback");
            r1.W8(r2, r3, new Object[0]);
        }

        private static final void q(com.yy.appbase.callback.b r3) {
            Intrinsics.checkNotNullParameter(r3, "$callback");
            r3.W8(-1, "time out", new Object[0]);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r2, @Nullable final String r3, final int r4) {
            final com.yy.appbase.callback.b<GetMySubAccountInfoResp> r5 = this.d;
            u.W(new com.yy.game.main.model.officialmsg.subscribe.a(r5, r4, r3));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r2) {
            final com.yy.appbase.callback.b<GetMySubAccountInfoResp> r3 = this.d;
            u.W(new com.yy.game.main.model.officialmsg.subscribe.b(r3));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(GetMySubAccountInfoResp r1, long r2, String r4) {
            o(r1, r2, r4);
        }

        public void o(@NotNull GetMySubAccountInfoResp r3, long r4, @Nullable String r6) {
            Intrinsics.checkNotNullParameter(r3, CrashHianalyticsData.MESSAGE);
            super.l(r3, r4, r6);
            if (com.yy.hiyo.proto.r.u(r4) == false) goto L5;
            this.d.O1(r3, new Object[0]);
            return;
        L5:
            this.d.W8((int) r4, r6, new Object[0]);
        }
    }

    public static final class d extends com.yy.hiyo.proto.callback.d<SubResp> {
        final /* synthetic */ com.yy.appbase.callback.b<SubResp> d;

        d(com.yy.appbase.callback.b<SubResp> r1) {
            this.d = r1;
        }

        public static /* synthetic */ void m(com.yy.appbase.callback.b r0) {
            q(r0);
        }

        public static /* synthetic */ void n(com.yy.appbase.callback.b r0, int r1, String r2) {
            p(r0, r1, r2);
        }

        private static final void p(com.yy.appbase.callback.b r1, int r2, String r3) {
            Intrinsics.checkNotNullParameter(r1, "$callback");
            r1.W8(r2, r3, new Object[0]);
        }

        private static final void q(com.yy.appbase.callback.b r3) {
            Intrinsics.checkNotNullParameter(r3, "$callback");
            r3.W8(-1, "time out", new Object[0]);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r2, @Nullable final String r3, final int r4) {
            final com.yy.appbase.callback.b<SubResp> r5 = this.d;
            u.W(new com.yy.game.main.model.officialmsg.subscribe.d(r5, r4, r3));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r2) {
            final com.yy.appbase.callback.b<SubResp> r3 = this.d;
            u.W(new com.yy.game.main.model.officialmsg.subscribe.c(r3));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(SubResp r1, long r2, String r4) {
            o(r1, r2, r4);
        }

        public void o(@NotNull SubResp r3, long r4, @Nullable String r6) {
            Intrinsics.checkNotNullParameter(r3, CrashHianalyticsData.MESSAGE);
            super.l(r3, r4, r6);
            if (com.yy.hiyo.proto.r.u(r4) == false) goto L5;
            this.d.O1(r3, new Object[0]);
            return;
        L5:
            this.d.W8((int) r4, r6, new Object[0]);
        }
    }

    public static final class e extends com.yy.hiyo.proto.callback.d<UnSubResp> {
        final /* synthetic */ com.yy.appbase.callback.b<UnSubResp> d;

        e(com.yy.appbase.callback.b<UnSubResp> r1) {
            this.d = r1;
        }

        public static /* synthetic */ void m(com.yy.appbase.callback.b r0) {
            q(r0);
        }

        public static /* synthetic */ void n(com.yy.appbase.callback.b r0, int r1, String r2) {
            p(r0, r1, r2);
        }

        private static final void p(com.yy.appbase.callback.b r1, int r2, String r3) {
            Intrinsics.checkNotNullParameter(r1, "$callback");
            r1.W8(r2, r3, new Object[0]);
        }

        private static final void q(com.yy.appbase.callback.b r3) {
            Intrinsics.checkNotNullParameter(r3, "$callback");
            r3.W8(-1, "time out", new Object[0]);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r2, @Nullable final String r3, final int r4) {
            final com.yy.appbase.callback.b<UnSubResp> r5 = this.d;
            u.W(new f(r5, r4, r3));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r2) {
            final com.yy.appbase.callback.b<UnSubResp> r3 = this.d;
            u.W(new com.yy.game.main.model.officialmsg.subscribe.e(r3));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(UnSubResp r1, long r2, String r4) {
            o(r1, r2, r4);
        }

        public void o(@NotNull UnSubResp r3, long r4, @Nullable String r6) {
            Intrinsics.checkNotNullParameter(r3, CrashHianalyticsData.MESSAGE);
            super.l(r3, r4, r6);
            if (com.yy.hiyo.proto.r.u(r4) == false) goto L5;
            this.d.O1(r3, new Object[0]);
            return;
        L5:
            this.d.W8((int) r4, r6, new Object[0]);
        }
    }

    static {
        a = new GameOfficialDataModel();
        b = new LinkedHashMap();
    }

    private GameOfficialDataModel() {
    }

    public static final /* synthetic */ Map a() {
        return b;
    }

    public final void b(@NotNull List<String> r6, @Nullable final com.yy.appbase.callback.b<List<SubAccountDBBean>> r7) {
        Intrinsics.checkNotNullParameter(r6, "ids");
        ArrayList r0 = new ArrayList(r.w(r6, 10));
        Iterator<T> r1 = r6.iterator();
    L4:
        if (r1.hasNext() == false) goto L6;
        String r2 = (String) r1.next();
        r0.add(o.a(r2, b.get(r2)));
        goto L4
    L6:
        boolean r3 = true;
        if (r0.isEmpty() == true) goto L18;
        Iterator r4 = r0.iterator();
    L11:
        if (r4.hasNext() == false) goto L18;
        if (((Pair) r4.next()).getSecond() == null) goto L15;
        boolean r5 = true;
    L16:
        if (r5 == true) goto L11;
        r3 = false;
        goto L18
    L15:
        r5 = false;
    L18:
        if (r3 == false) goto L21;
        m.l(com.yy.appbase.extensions.b.a(this), "batchGetSubAccountInfo all cache", new Object[0]);
        u.X(new a(r7, r0), 0);
        return;
    L21:
        BatchGetSAInfoReq r8 = new BatchGetSAInfoReq.Builder().sub_account_ids(r6).build();
        p0.a r9 = p0.a;
        Object r10 = net.ihago.base.api.subaccount.a.class.newInstance();
        Intrinsics.checkNotNullExpressionValue(r10, "T::class.java.newInstance()");
        Intrinsics.checkNotNullExpressionValue(r8, HiAnalyticsConstant.Direction.REQUEST);
        ((net.ihago.base.api.subaccount.a) ((l) r10)).a(r8).a().a(new GameOfficialDataModel$batchGetSubAccountInfo$2(r7)).a(new GameOfficialDataModel$batchGetSubAccountInfo$3(r7));
    }

    public final void c(@NotNull String r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "subAccountId");
        DoNotDisturbReq r4 = new DoNotDisturbReq.Builder().sub_account_id(r2).notify(Boolean.valueOf(r3)).build();
        com.yy.hiyo.proto.r.o().M(r4, new b());
    }

    public final void d(@Nullable final com.yy.appbase.callback.b<GetMySubAccountsResp> r4) {
        GetMySubAccountsReq r0 = new GetMySubAccountsReq.Builder().build();
        p0.a r1 = p0.a;
        Object r2 = net.ihago.base.api.subaccount.a.class.newInstance();
        Intrinsics.checkNotNullExpressionValue(r2, "T::class.java.newInstance()");
        Intrinsics.checkNotNullExpressionValue(r0, HiAnalyticsConstant.Direction.REQUEST);
        ((net.ihago.base.api.subaccount.a) ((l) r2)).b(r0).a().a(new GameOfficialDataModel$getMySubAccounts$1(r4)).a(GameOfficialDataModel$getMySubAccounts$2.INSTANCE);
    }

    public final void e(@NotNull String r3, @NotNull com.yy.appbase.callback.b<GetMySubAccountInfoResp> r4) {
        Intrinsics.checkNotNullParameter(r3, "ownerId");
        Intrinsics.checkNotNullParameter(r4, "callback");
        GetMySubAccountInfoReq r5 = new GetMySubAccountInfoReq.Builder().owner_id(r3).build();
        com.yy.hiyo.proto.r.o().M(r5, new c(r4));
    }

    public final void f(@NotNull String r3, @NotNull com.yy.appbase.callback.b<SubResp> r4) {
        Intrinsics.checkNotNullParameter(r3, "subAccountId");
        Intrinsics.checkNotNullParameter(r4, "callback");
        SubReq r5 = new SubReq.Builder().sub_account_id(r3).build();
        Intrinsics.checkNotNullExpressionValue(r5, "Builder().sub_account_id(subAccountId).build()");
        com.yy.hiyo.proto.r.o().M(r5, new d(r4));
    }

    public final void g(@NotNull String r3, @NotNull com.yy.appbase.callback.b<UnSubResp> r4) {
        Intrinsics.checkNotNullParameter(r3, "subAccountId");
        Intrinsics.checkNotNullParameter(r4, "callback");
        UnSubReq r5 = new UnSubReq.Builder().sub_account_id(r3).build();
        Intrinsics.checkNotNullExpressionValue(r5, "Builder().sub_account_id(subAccountId).build()");
        com.yy.hiyo.proto.r.o().M(r5, new e(r4));
    }
}
