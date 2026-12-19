package com.yy.appbase.cevent;

import biz.ShareEvent;
import biz.ShareEventType;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.j;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import net.ihago.money.api.cevent.BatchPublishRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class CEventReportService {

    @NotNull
    public static final CEventReportService a = null;
    private static int b;
    private static int c;
    private static long d;
    private static boolean e;

    @NotNull
    private static final j f = null;

    @NotNull
    private static final j g = null;

    @NotNull
    private static final Runnable h = null;

    public static final class a implements Function1<BatchPublishRes, Unit> {
        a() {
        }

        public void a(@Nullable BatchPublishRes r4) {
            StringBuilder r0 = new StringBuilder();
            r0.append("report result:(");
            Integer r1 = null;
            if (r4 == null) goto L5;
            Integer r2 = r4.batch_size;
        L6:
            r0.append(r2);
            r0.append('-');
            if (r4 == null) goto L9;
            r1 = r4.interval;
        L9:
            r0.append(r1);
            r0.append(')');
            m.b("CommonEventReportService", r0.toString(), new Object[0]);
            if (r4 == null) goto L12;
            CEventReportService r3 = CEventReportService.a;
            Integer r5 = r4.batch_size;
            Intrinsics.checkNotNullExpressionValue(r5, "it.batch_size");
            CEventReportService.c(r5.intValue());
            Integer r6 = r4.interval;
            Intrinsics.checkNotNullExpressionValue(r6, "it.interval");
            CEventReportService.b(r6.intValue());
        L12:
            CEventReportService.d(CEventReportService.a);
            return;
        L5:
            r2 = null;
            goto L6
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(BatchPublishRes r1) {
            a(r1);
            return Unit.a;
        }
    }

    static {
        a = new CEventReportService();
        b = 1;
        c = 10;
        f = k.b(CEventReportService$mQueue$2.INSTANCE);
        g = k.b(CEventReportService$mReportModel$2.INSTANCE);
        h = new b();
    }

    private CEventReportService() {
    }

    public static /* synthetic */ void a() {
        i();
    }

    public static final /* synthetic */ void b(int r0) {
        b = r0;
    }

    public static final /* synthetic */ void c(int r0) {
        c = r0;
    }

    public static final /* synthetic */ void d(CEventReportService r0) {
        r0.n();
    }

    private final void e() {
        ArrayList<com.yy.appbase.cevent.a> r0 = f().a(c);
        m.l("CommonEventReportService", "report event size=" + r0.size(), new Object[0]);
        r0.isEmpty();
        d = System.currentTimeMillis();
        a.g().b(r0, new a());
    }

    private final c f() {
        return (c) f.getValue();
    }

    private final EventReportModel g() {
        return (EventReportModel) g.getValue();
    }

    private final int h() {
        return b * 1000;
    }

    private static final void i() {
        a.e();
    }

    private final void n() {
        if (f().c() == true) goto L6;
        return;
    L6:
        if ((System.currentTimeMillis() - d) >= h()) goto L9;
        long r0 = ((long) h()) - (System.currentTimeMillis() - d);
        Runnable r2 = h;
        u.Z(r2);
        u.r(r2, r0);
        return;
    L9:
        e();
    }

    public final void j(@NotNull com.yy.appbase.cevent.a r3) {
        Intrinsics.checkNotNullParameter(r3, "event");
        if (h() >= 0) goto L7;
        m.l("CommonEventReportService", "server had close event report", new Object[0]);
        return;
    L7:
        if (e == false) goto L9;
        f().b(r3);
        n();
        return;
    L9:
        if (r3.a() == true) goto L14;
        f().b(r3);
        return;
    }

    public final void k(@NotNull com.yy.appbase.cevent.a r3) {
        Intrinsics.checkNotNullParameter(r3, "event");
        if (f().c() == true) goto L5;
    L7:
        g().a(r3);
        return;
    L5:
        if (f().d() >= (c - 2)) goto L7;
        f().b(r3);
        e();
    }

    public final void l(boolean r6, @Nullable String r7, @Nullable String r8) {
        CEventName r1 = CEventName.GAME_SHARE;
        String r9 = com.yy.base.utils.json.a.o(new ShareEvent.Builder().uid(Long.valueOf(com.yy.appbase.account.b.n())).event_type(Long.valueOf(ShareEventType.SHARE_GAME.getValue())).in_app(Boolean.valueOf(r6)).third_app(r8).app(g.m).content("{\"gid\":\"" + r7 + "\"}").build());
        Intrinsics.checkNotNullExpressionValue(r9, "toJson(\n                …build()\n                )");
        j(new com.yy.appbase.cevent.a(r1, r9));
    }

    public final void m(boolean r1) {
        e = r1;
        if (r1 == false) goto L6;
        n();
        return;
    }
}
