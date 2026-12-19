package com.yy.hiyo.matchlist.record;

import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yy.appbase.data.MatchRecord;
import com.yy.appbase.data.b;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.o;
import com.yy.base.cache.h;
import com.yy.base.logger.m;
import com.yy.framework.core.e;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import net.ihago.ymicro.api.hmmatch.CheckUsersMatchHistoryReq;
import net.ihago.ymicro.api.hmmatch.GetUserTwoWayMatchHistoryReq;
import net.ihago.ymicro.api.hmmatch.MatchHistoryItem;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class MatchRecordService implements com.yy.hiyo.matchlistbase.record.a, t {

    @NotNull
    public static final a h = null;

    @NotNull
    private final j a;

    @NotNull
    private final j b;
    private boolean c;
    private boolean d;
    private boolean f;
    private long g;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        h = new a(null);
    }

    public MatchRecordService() {
        this.a = k.b(MatchRecordService$recordCache$2.INSTANCE);
        this.b = k.b(MatchRecordService$rpcService$2.INSTANCE);
        z.i().p(e.r, this);
    }

    public static final /* synthetic */ void b(MatchRecordService r0, MatchRecord r1) {
        r0.n(r1);
    }

    public static final /* synthetic */ long c(MatchRecordService r2) {
        return r2.g;
    }

    private final void clear() {
        this.c = false;
        this.d = false;
        this.f = false;
        p().k();
    }

    public static final /* synthetic */ void d(MatchRecordService r0) {
        r0.t();
    }

    public static final /* synthetic */ void e(MatchRecordService r0, boolean r1) {
        r0.c = r1;
    }

    public static final /* synthetic */ void f(MatchRecordService r0, long r1) {
        r0.g = r1;
    }

    public static final /* synthetic */ void h(MatchRecordService r0, boolean r1) {
        r0.d = r1;
    }

    public static final /* synthetic */ void i(MatchRecordService r0, List r1) {
        r0.v(r1);
    }

    private final h l(long r2) {
        h r3 = h.a(new Object[]{Long.valueOf(r2)});
        Intrinsics.checkNotNullExpressionValue(r3, "buildCacheKey(targetUid)");
        return r3;
    }

    private final void n(MatchRecord r3) {
        if (this.c == true) goto L5;
        t();
        return;
    L5:
        if (r3 == null) goto L9;
        u(r3.getTargetUid());
        return;
    }

    private final com.yy.base.cache.e<MatchRecord> p() {
        Object r0 = this.a.getValue();
        Intrinsics.checkNotNullExpressionValue(r0, "<get-recordCache>(...)");
        return (com.yy.base.cache.e) r0;
    }

    private final com.yy.appbase.data.j<b> q() {
        return ((o) ServiceManagerProxy.getService(o.class)).Pk(MatchRecord.class);
    }

    private final net.ihago.ymicro.api.hmmatch.a s() {
        return (net.ihago.ymicro.api.hmmatch.a) this.b.getValue();
    }

    private final void t() {
        if (com.yy.base.env.a.e() == false) goto L6;
        return;
    L6:
        if (this.d == false) goto L8;
        return;
    L8:
        this.d = true;
        long r0 = com.yy.appbase.account.a.a().getLong("LAST_REQ_ALL_MATCH_RECORD", 0);
        GetUserTwoWayMatchHistoryReq r1 = new GetUserTwoWayMatchHistoryReq.Builder().cursor_time(Long.valueOf(r0)).build();
        net.ihago.ymicro.api.hmmatch.a r2 = s();
        Intrinsics.checkNotNullExpressionValue(r1, HiAnalyticsConstant.Direction.REQUEST);
        r2.b(r1).a().a(new MatchRecordService$reqAllMatchRecord$1(this)).a(new MatchRecordService$reqAllMatchRecord$2(this));
    }

    private final void u(final long r4) {
        if (com.yy.base.env.a.e() == false) goto L6;
        return;
    L6:
        if (r4 > 0) goto L9;
        m.d("MatchRecordService", "reqMatchRecord targetUid: " + r4, new Object[0]);
        return;
    L9:
        CheckUsersMatchHistoryReq r0 = new CheckUsersMatchHistoryReq.Builder().target(Long.valueOf(r4)).build();
        net.ihago.ymicro.api.hmmatch.a r1 = s();
        Intrinsics.checkNotNullExpressionValue(r0, HiAnalyticsConstant.Direction.REQUEST);
        r1.a(r0).a().a(new MatchRecordService$reqMatchRecord$1(r4, this)).a(MatchRecordService$reqMatchRecord$2.INSTANCE);
    }

    private final void v(List<MatchHistoryItem> r7) {
        if (com.yy.appbase.account.b.n() > 0) goto L6;
        m.d("MatchRecordService", "updateRecord had login out", new Object[0]);
        return;
    L6:
        ArrayList r0 = new ArrayList();
        Iterator<T> r8 = r7.iterator();
    L7:
        boolean r3 = true;
        if (r8.hasNext() == false) goto L15;
        Object r1 = r8.next();
        Integer r4 = ((MatchHistoryItem) r1).mtype;
        Intrinsics.checkNotNullExpressionValue(r4, "it.mtype");
        if (r4.intValue() > 0) goto L13;
        r3 = false;
    L13:
        if (r3 == false) goto L7;
        r0.add(r1);
        goto L7
    L15:
        ArrayList r9 = new ArrayList(r.w(r0, 10));
        Iterator r2 = r0.iterator();
    L17:
        if (r2.hasNext() == false) goto L20;
        MatchHistoryItem r5 = (MatchHistoryItem) r2.next();
        MatchRecord r6 = p().m(l(com.yy.hiyo.matchlist.record.a.a(r5)));
        Integer r10 = r5.mtype;
        Intrinsics.checkNotNullExpressionValue(r10, "item.mtype");
        r6.setMatchType(r10.intValue());
        Boolean r11 = r5.is_free;
        Intrinsics.checkNotNullExpressionValue(r11, "item.is_free");
        r6.setFree(r11.booleanValue());
        Long r12 = r5.create_at;
        Intrinsics.checkNotNullExpressionValue(r12, "item.create_at");
        r6.setCreateAt(r12.longValue());
        r6.setNetWork(true);
        r9.add(r6);
        goto L17
    L20:
        if ((!r9.isEmpty()) == false) goto L31;
        com.yy.appbase.data.j<b> r13 = q();
        if (r13 == null) goto L32;
        r13.V(r9, true);
        return;
    L32:
        return;
    }

    @Override // com.yy.framework.core.t
    public void notify(@Nullable y r2) {
        if (r2 == null) goto L4;
        Integer r3 = Integer.valueOf(r2.a);
    L5:
        int r0 = e.r;
        if (r3 != null) goto L9;
        return;
    L9:
        if (r3.intValue() != r0) goto L12;
        clear();
        return;
    L12:
        return;
    L4:
        r3 = null;
        goto L5
    }
}
