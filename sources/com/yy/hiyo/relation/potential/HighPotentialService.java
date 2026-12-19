package com.yy.hiyo.relation.potential;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.unifyconfig.config.l5;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.framework.core.e;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.proto.callback.k;
import com.yy.hiyo.proto.l;
import com.yy.hiyo.proto.p0;
import com.yy.hiyo.proto.r;
import com.yy.hiyo.relation.base.potential.PotentialData;
import com.yy.hiyo.relation.base.potential.UserLabel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.edge.BatchGetUserLabelReq;
import net.ihago.channel.srv.edge.BatchGetUserLabelRes;
import net.ihago.channel.srv.edge.GetConfigReq;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class HighPotentialService implements com.yy.hiyo.relation.base.potential.a, t {

    @NotNull
    private static final a d = null;

    @NotNull
    private final net.ihago.channel.srv.edge.b a;

    @NotNull
    private final j b;
    private boolean c;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends k<BatchGetUserLabelRes> {
        final /* synthetic */ long g;
        final /* synthetic */ com.yy.base.callback.a<UserLabel> h;
        final /* synthetic */ UserLabel i;
        final /* synthetic */ HighPotentialService j;

        b(long r1, com.yy.base.callback.a<UserLabel> r3, UserLabel r4, HighPotentialService r5) {
            this.g = r1;
            this.h = r3;
            this.i = r4;
            this.j = r5;
            super("HighPotentialService");
        }

        public static /* synthetic */ void x(BatchGetUserLabelRes r0, HighPotentialService r1, long r2, com.yy.base.callback.a r4, UserLabel r5) {
            z(r0, r1, r2, r4, r5);
        }

        private static final void z(BatchGetUserLabelRes r1, HighPotentialService r2, long r3, com.yy.base.callback.a r5, UserLabel r6) {
            Intrinsics.checkNotNullParameter(r1, "$message");
            Intrinsics.checkNotNullParameter(r2, "this$0");
            Intrinsics.checkNotNullParameter(r6, "$label");
            if (r1.user_labels.size() <= 0) goto L7;
            UserLabel r4 = r2.Dh(r3);
            Boolean r7 = r1.user_labels.get(0).cafe_shop;
            Intrinsics.checkNotNullExpressionValue(r7, "message.user_labels[0].cafe_shop");
            r4.setCafe(r7.booleanValue());
            Boolean r8 = r1.user_labels.get(0).high_device;
            Intrinsics.checkNotNullExpressionValue(r8, "message.user_labels[0].high_device");
            r4.setHighDevice(r8.booleanValue());
            r4.getAcList().d(r1.user_labels.get(0).act_emoji);
            r4.setCurTime(System.currentTimeMillis());
            if (r5 == null) goto L11;
            r5.onResponse(r4);
            return;
        L11:
            return;
        L7:
            r6.setCurTime(System.currentTimeMillis());
            if (r5 == null) goto L13;
            r5.onResponse(r6);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            y((BatchGetUserLabelRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@NotNull String r3, int r4) {
            Intrinsics.checkNotNullParameter(r3, "reason");
            super.u(r3, r4);
            m.l("HighPotentialService", "getUidLabel onError reason: " + r3 + " code:" + r4, new Object[0]);
            this.i.setCurTime(System.currentTimeMillis());
            com.yy.base.callback.a<UserLabel> r5 = this.h;
            if (r5 == null) goto L5;
            r5.onResponse(this.i);
        L5:
            this.i.setRequestStatus(-1);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            y((BatchGetUserLabelRes) r1, r2, r4);
        }

        public void y(@NotNull final BatchGetUserLabelRes r8, long r9, @NotNull String r11) {
            Intrinsics.checkNotNullParameter(r8, CrashHianalyticsData.MESSAGE);
            Intrinsics.checkNotNullParameter(r11, RemoteMessageConst.MessageBody.MSG);
            super.w(r8, r9, r11);
            m.l("HighPotentialService", "uid:" + this.g + " getUidLabel message: " + r8 + " code:" + r9, new Object[0]);
            if (r.u(r9) == false) goto L5;
            final HighPotentialService r2 = this.j;
            final long r3 = this.g;
            final com.yy.base.callback.a<UserLabel> r5 = this.h;
            final UserLabel r6 = this.i;
            u.W(new com.yy.hiyo.relation.potential.a(r8, r2, r3, r5, r6));
        L8:
            this.i.setRequestStatus(1);
            return;
        L5:
            com.yy.base.callback.a<UserLabel> r10 = this.h;
            if (r10 == null) goto L8;
            r10.onResponse(this.i);
            goto L8
        }
    }

    @SourceDebugExtension
    public static final class c extends k<BatchGetUserLabelRes> {
        final /* synthetic */ List<Long> g;
        final /* synthetic */ HighPotentialService h;

        c(List<Long> r1, HighPotentialService r2) {
            this.g = r1;
            this.h = r2;
            super("HighPotentialService");
        }

        public static /* synthetic */ void x(List r0, BatchGetUserLabelRes r1, HighPotentialService r2) {
            z(r0, r1, r2);
        }

        private static final void z(List r5, BatchGetUserLabelRes r6, HighPotentialService r7) {
            Intrinsics.checkNotNullParameter(r5, "$uidList");
            Intrinsics.checkNotNullParameter(r6, "$message");
            Intrinsics.checkNotNullParameter(r7, "this$0");
            Iterator r8 = r5.iterator();
            int r0 = 0;
        L4:
            if (r8.hasNext() == false) goto L12;
            Object r1 = r8.next();
            int r2 = r0 + 1;
            if (r0 >= 0) goto L8;
            kotlin.collections.r.v();
        L8:
            long r3 = ((Number) r1).longValue();
            if (r0 >= r6.user_labels.size()) goto L11;
            UserLabel r4 = r7.Dh(r3);
            Boolean r9 = r6.user_labels.get(r0).cafe_shop;
            Intrinsics.checkNotNullExpressionValue(r9, "message.user_labels[index].cafe_shop");
            r4.setCafe(r9.booleanValue());
            Boolean r10 = r6.user_labels.get(r0).high_device;
            Intrinsics.checkNotNullExpressionValue(r10, "message.user_labels[index].high_device");
            r4.setHighDevice(r10.booleanValue());
            r4.getAcList().d(r6.user_labels.get(r0).act_emoji);
            r4.setCurTime(System.currentTimeMillis());
            r4.setRequestStatus(1);
        L11:
            r0 = r2;
            goto L4
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            y((BatchGetUserLabelRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@NotNull String r5, int r6) {
            Intrinsics.checkNotNullParameter(r5, "reason");
            super.u(r5, r6);
            List<Long> r0 = this.g;
            HighPotentialService r1 = this.h;
            Iterator<T> r2 = r0.iterator();
        L4:
            if (r2.hasNext() == false) goto L6;
            r1.Dh(((Number) r2.next()).longValue()).setRequestStatus(-1);
            goto L4
        L6:
            m.l("HighPotentialService", "getUidsLabel onError reason: " + r5 + " code:" + r6, new Object[0]);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            y((BatchGetUserLabelRes) r1, r2, r4);
        }

        public void y(@NotNull final BatchGetUserLabelRes r3, long r4, @NotNull String r6) {
            Intrinsics.checkNotNullParameter(r3, CrashHianalyticsData.MESSAGE);
            Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.MessageBody.MSG);
            super.w(r3, r4, r6);
            m.l("HighPotentialService", "getUidsLabel message: " + r3 + " code:" + r4, new Object[0]);
            if (r.u(r4) == false) goto L5;
            final List<Long> r5 = this.g;
            final HighPotentialService r7 = this.h;
            u.W(new com.yy.hiyo.relation.potential.b(r5, r3, r7));
        L5:
            List<Long> r8 = this.g;
            HighPotentialService r9 = this.h;
            Iterator<T> r10 = r8.iterator();
        L7:
            if (r10.hasNext() == false) goto L9;
            r9.Dh(((Number) r10.next()).longValue()).setRequestStatus(1);
            goto L7
        }
    }

    static {
        d = new a(null);
    }

    public HighPotentialService() {
        p0.a r0 = p0.a;
        Object r1 = net.ihago.channel.srv.edge.b.class.newInstance();
        Intrinsics.checkNotNullExpressionValue(r1, "T::class.java.newInstance()");
        this.a = (net.ihago.channel.srv.edge.b) ((l) r1);
        z.i().p(e.r, this);
        this.b = kotlin.k.b(HighPotentialService$mData$2.INSTANCE);
    }

    public static final /* synthetic */ PotentialData b(HighPotentialService r0) {
        return r0.c();
    }

    private final PotentialData c() {
        return (PotentialData) this.b.getValue();
    }

    @Override // com.yy.hiyo.relation.base.potential.a
    @NotNull
    public UserLabel Dh(long r4) {
        if (c().getUserLabel().get(Long.valueOf(r4)) != null) goto L5;
        Long r0 = Long.valueOf(r4);
        c().getUserLabel().put(r0, new UserLabel());
    L5:
        UserLabel r5 = c().getUserLabel().get(Long.valueOf(r4));
        Intrinsics.e(r5);
        return r5;
    }

    @Override // com.yy.hiyo.relation.base.potential.a
    public void FM(@NotNull List<Long> r4) {
        Intrinsics.checkNotNullParameter(r4, "uidList");
        if (r4.isEmpty() == false) goto L5;
        return;
    L5:
        Iterator<T> r0 = r4.iterator();
    L7:
        if (r0.hasNext() == false) goto L9;
        Dh(((Number) r0.next()).longValue()).setRequestStatus(0);
        goto L7
    L9:
        BatchGetUserLabelReq r1 = new BatchGetUserLabelReq.Builder().uids(r4).build();
        r.o().M(r1, new c(r4, this));
    }

    @Override // com.yy.hiyo.relation.base.potential.a
    public void Qj(@Nullable final com.yy.base.callback.a<Integer> r7) {
        if (l5.b.a() == true) goto L7;
        if (r7 == null) goto L30;
        r7.onResponse(0);
        return;
    L30:
        return;
    L7:
        long r0 = com.yy.appbase.account.b.n();
        PotentialData r1 = c();
        if (r0 > 0) goto L14;
        r1.setMeInWhileListType(-1);
        if (r7 == null) goto L31;
        r7.onResponse(Integer.valueOf(c().getMeInWhileListType()));
        return;
    L31:
        return;
    L14:
        if (r1.getMeInWhileListType() == (-1)) goto L19;
        if (r7 == null) goto L32;
        r7.onResponse(Integer.valueOf(c().getMeInWhileListType()));
        return;
    L32:
        return;
    L19:
        if (c().hasUpdate() == false) goto L24;
        if (r7 == null) goto L33;
        r7.onResponse(Integer.valueOf(c().getMeInWhileListType()));
        return;
    L33:
        return;
    L24:
        if (this.c == false) goto L28;
        if (r7 == null) goto L34;
        r7.onResponse(Integer.valueOf(c().getMeInWhileListType()));
        return;
    L34:
        return;
    L28:
        this.c = true;
        GetConfigReq r2 = new GetConfigReq.Builder().build();
        net.ihago.channel.srv.edge.b r3 = this.a;
        Intrinsics.checkNotNullExpressionValue(r2, HiAnalyticsConstant.Direction.REQUEST);
        r3.a(r2).a().a(new HighPotentialService$getIsMeInWhileList$1(this, r7)).a(new HighPotentialService$getIsMeInWhileList$2(this, r7));
    }

    @Override // com.yy.hiyo.relation.base.potential.a
    public boolean UH(int r2) {
        if (((r2 >>> 2) & 1) != 1) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.yy.hiyo.relation.base.potential.a
    public void Xw(long r10, @Nullable com.yy.base.callback.a<UserLabel> r12) {
        UserLabel r4 = Dh(r10);
        if (r10 > 0) goto L5;
    L11:
        if (r12 == null) goto L14;
        r12.onResponse(r4);
        return;
    L14:
        return;
    L5:
        if (r4.hasUpdate() == true) goto L11;
        if (r4.getRequestStatus() == 0) goto L11;
        ArrayList r0 = new ArrayList();
        r0.add(Long.valueOf(r10));
        r4.setRequestStatus(0);
        m.l("HighPotentialService", "getUidLabel uid:" + r10 + " real request", new Object[0]);
        r.o().M(new BatchGetUserLabelReq.Builder().uids(r0).build(), new b(r10, r12, r4, this));
    }

    public boolean d(int r2) {
        if ((r2 & 1) != 1) goto L5;
        return true;
    L5:
        return false;
    }

    public final void e(boolean r1) {
        this.c = r1;
    }

    @Override // com.yy.hiyo.relation.base.potential.a
    public boolean fL(int r2) {
        if (d(r2) == false) goto L5;
    L8:
        return true;
    L5:
        if (z3(r2) == true) goto L8;
        return false;
    }

    @Override // com.yy.framework.core.t
    public void notify(@Nullable y r3) {
        boolean r0 = false;
        if (r3 != null) goto L5;
    L7:
        if (r0 == false) goto L10;
        c().setMeInWhileListType(-1);
        return;
    L10:
        return;
    L5:
        if (r3.a != e.r) goto L7;
        r0 = true;
        goto L7
    }

    @Override // com.yy.hiyo.relation.base.potential.a
    public boolean z3(int r2) {
        if (((r2 >>> 1) & 1) != 1) goto L5;
        return true;
    L5:
        return false;
    }
}
