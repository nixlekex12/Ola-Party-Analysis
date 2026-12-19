package com.yy.appbase.pagechange;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.account.b;
import com.yy.appbase.cevent.CEventName;
import com.yy.appbase.cevent.CEventReportService;
import com.yy.base.env.l;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.r;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.collections.j0;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import kotlin.o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class PageStateReportService {

    @NotNull
    public static final PageStateReportService a = null;

    @NotNull
    private static String b;

    @NotNull
    private static String c;
    private static long d;
    private static int e;

    @NotNull
    private static CopyOnWriteArrayList<Integer> f;

    @NotNull
    private static final j g = null;

    @NotNull
    private static HashMap<String, String> h;

    @Nullable
    private static HashMap<String, List<Integer>> i;

    static {
        a = new PageStateReportService();
        b = "";
        c = "";
        f = new CopyOnWriteArrayList();
        g = k.b(PageStateReportService$mDurationTask$2.INSTANCE);
        h = j0.j(new Pair[]{o.a("HomePageNew#Channel", "HomePageNew#Channel"), o.a("HomePage", "HomePage"), o.a("ChatSession", "ChatSession")});
    }

    private PageStateReportService() {
    }

    public static final /* synthetic */ com.yy.appbase.cevent.a a(PageStateReportService r0, String r1, int r2) {
        return r0.h(r1, r2);
    }

    public static final /* synthetic */ CopyOnWriteArrayList b() {
        return f;
    }

    public static final /* synthetic */ String c() {
        return c;
    }

    public static final /* synthetic */ Runnable d(PageStateReportService r0) {
        return r0.i();
    }

    public static final /* synthetic */ int e() {
        return e;
    }

    public static final /* synthetic */ void f(int r0) {
        e = r0;
    }

    private final com.yy.appbase.cevent.a g(String r4, String r5, int r6) {
        JSONObject r0 = com.yy.base.utils.json.a.e();     // Catch: Exception -> L4
        r0.put(RemoteMessageConst.FROM, r4);     // Catch: Exception -> L4
        r0.put(RemoteMessageConst.TO, r5);     // Catch: Exception -> L4
        r0.put("uid", b.n());     // Catch: Exception -> L4
        r0.put("duration", r6);     // Catch: Exception -> L4
        CEventName r7 = CEventName.PAGE_CHANGED;     // Catch: Exception -> L4
        String r8 = r0.toString();     // Catch: Exception -> L4
        Intrinsics.checkNotNullExpressionValue(r8, "dataJs.toString()");     // Catch: Exception -> L4
        return new com.yy.appbase.cevent.a(r7, r8);
    L4:
        e = move-exception;
        e.printStackTrace();
        return null;
    }

    private final com.yy.appbase.cevent.a h(String r3, int r4) {
        JSONObject r0 = com.yy.base.utils.json.a.e();     // Catch: Exception -> L4
        r0.put("stay", r3);     // Catch: Exception -> L4
        r0.put("duration", r4);     // Catch: Exception -> L4
        CEventName r5 = CEventName.PAGE_STAY;     // Catch: Exception -> L4
        String r1 = r0.toString();     // Catch: Exception -> L4
        Intrinsics.checkNotNullExpressionValue(r1, "dataJs.toString()");     // Catch: Exception -> L4
        return new com.yy.appbase.cevent.a(r5, r1);
    L4:
        e = move-exception;
        e.printStackTrace();
        return null;
    }

    private final Runnable i() {
        return (Runnable) g.getValue();
    }

    private final void k(String r6) {
        if (r6 != null) goto L4;
        return;
    L4:
        if (r.g(i) == true) goto L16;
        HashMap<String, List<Integer>> r0 = i;
        Intrinsics.e(r0);
        if (r.f(r0.get(r6)) == true) goto L18;
        HashMap<String, List<Integer>> r1 = i;
        Intrinsics.e(r1);
        CopyOnWriteArrayList<Integer> r2 = new CopyOnWriteArrayList(r1.get(r6));
        f = r2;
        if (r2.isEmpty() == false) goto L11;
        boolean r7 = true;
    L12:
        if (r7 == true) goto L17;
        Integer r8 = f.remove(0);
        u.X(i(), ((long) r8.intValue()) * 1000);
        Intrinsics.checkNotNullExpressionValue(r8, "duration");
        e = r8.intValue();
        return;
    L17:
        return;
    L11:
        r7 = false;
        goto L12
    L18:
        return;
    }

    public final void j(@Nullable String r8) {
        l.E();
        if (r8 != null) goto L5;
        String r0 = "";
    L7:
        if (Intrinsics.c(r0, c) == false) goto L9;
        return;
    L9:
        b = c;
        long r3 = 0;
        if (d == 0) goto L13;
        r3 = (System.currentTimeMillis() - d) / ((long) 1000);
    L13:
        String r1 = c;
        c = r0;
        d = System.currentTimeMillis();
        HashMap<String, List<Integer>> r2 = i;
        boolean r5 = true;
        if (r2 != null) goto L16;
    L18:
        r5 = false;
    L19:
        if (r5 == false) goto L22;
        e = 0;
        k(r8);
    L22:
        if (h.containsKey(r1) == false) goto L24;
    L26:
        com.yy.appbase.cevent.a r9 = g(r1, r0, (int) r3);
        if (r9 == null) goto L30;
        CEventReportService.a.j(r9);
        return;
    L30:
        return;
    L24:
        if (h.containsKey(r0) == true) goto L26;
        return;
    L16:
        if (r2.containsKey(r0) != true) goto L18;
    L5:
        r0 = r8;
        goto L7
    }

    public final void l(@NotNull List<String> r3, @NotNull HashMap<String, List<Integer>> r4) {
        Intrinsics.checkNotNullParameter(r3, "pageArr");
        Intrinsics.checkNotNullParameter(r4, "pageStateMap");
        h.clear();
        Iterator<T> r5 = r3.iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        String r0 = (String) r5.next();
        h.put(r0, r0);
        goto L4
    L6:
        i = r4;
    }
}
