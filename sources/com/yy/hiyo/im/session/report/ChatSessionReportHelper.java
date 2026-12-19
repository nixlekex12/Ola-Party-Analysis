package com.yy.hiyo.im.session.report;

import android.text.TextUtils;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import java.io.File;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Pair;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class ChatSessionReportHelper implements t {

    @NotNull
    public static final ChatSessionReportHelper a = null;

    @NotNull
    private static final j b = null;

    @NotNull
    private static final j c = null;

    @NotNull
    private static final HashMap<String, Pair<Integer, String>> d = null;

    @NotNull
    private static final HashMap<String, com.yy.hiyo.im.session.report.data.a> f = null;

    @NotNull
    private static final ReentrantLock g = null;

    @NotNull
    private static final ReentrantLock h = null;
    private static long i;
    private static long j;

    static {
        ChatSessionReportHelper r0 = new ChatSessionReportHelper();
        a = r0;
        b = k.b(ChatSessionReportHelper$mJsonType$2.INSTANCE);
        c = k.b(ChatSessionReportHelper$mBeanJsonType$2.INSTANCE);
        d = new HashMap();
        f = new HashMap();
        g = new ReentrantLock();
        h = new ReentrantLock();
        z.i().p(com.yy.framework.core.e.l, r0);
    }

    private ChatSessionReportHelper() {
    }

    public static /* synthetic */ void a() {
        n();
    }

    public static /* synthetic */ void b() {
        s();
    }

    public static /* synthetic */ void c() {
        o();
    }

    public static /* synthetic */ void d() {
        l();
    }

    public static /* synthetic */ void e() {
        q();
    }

    private final String f(int r4) {
        String r0 = com.yy.base.utils.filestorage.b.l().h();
        if (r4 != 1) goto L5;
        StringBuilder r5 = new StringBuilder();
        r5.append(kotlin.text.h.q1(String.valueOf(com.yy.appbase.account.b.n())).toString());
        String r1 = "7891tada";
    L6:
        r5.append(r1);
        return r0 + File.separator + r5.toString();
    L5:
        r5 = new StringBuilder();
        r5.append(kotlin.text.h.q1(String.valueOf(com.yy.appbase.account.b.n())).toString());
        r1 = "1987tada";
        goto L6
    }

    private final Type g() {
        Object r0 = c.getValue();
        Intrinsics.checkNotNullExpressionValue(r0, "<get-mBeanJsonType>(...)");
        return (Type) r0;
    }

    private final Type h() {
        Object r0 = b.getValue();
        Intrinsics.checkNotNullExpressionValue(r0, "<get-mJsonType>(...)");
        return (Type) r0;
    }

    private final void k() {
        if (com.yy.appbase.account.b.n() >= 0) goto L6;
        m.l("ChatSessionReportController", "report not login", new Object[0]);
        return;
    L6:
        m(1);
        u.X(new e(), 5000);
    }

    private static final void l() {
        a.m(2);
    }

    private final void m(int r4) {
        m.l("ChatSessionReportController", "reportDataType type=" + r4, new Object[0]);
        if (r4 != 1) goto L5;
        Runnable r5 = new f();
    L9:
        u.q(r5);
        return;
    L5:
        if (r4 != 2) goto L11;
        r5 = new g();
        goto L9
    }

    private static final void n() {
        ChatSessionReportHelper r0 = a;
        String r1 = r0.f(1);
        g.lock();     // Catch: Throwable -> L16
        File r2 = new File(r1);     // Catch: Throwable -> L16
        if (r2.exists() == false) goto L14;
        Map r3 = (Map) com.yy.base.utils.json.a.h(r1, r0.h());     // Catch: Throwable -> L16
        if (r3 == null) goto L13;
        Iterator r4 = r3.entrySet().iterator();     // Catch: Throwable -> L16
    L9:
        if (r4.hasNext() == false) goto L13;
        Map.Entry r5 = (Map.Entry) r4.next();     // Catch: Throwable -> L16
        String r6 = (String) r5.getKey();     // Catch: Throwable -> L16
        Pair<Integer, String> r7 = (Pair) r5.getValue();     // Catch: Throwable -> L16
        if (TextUtils.isEmpty(r6) == true) goto L9;
        d.put(r6, r7);     // Catch: Throwable -> L16
    L13:
        r2.delete();     // Catch: Throwable -> L16
    L14:
        g.unlock();
        b r8 = b.a;
        HashMap<String, Pair<Integer, String>> r9 = d;
        r8.n(r9);
        r9.clear();
        return;
    L16:
        th = move-exception;
        g.unlock();
        throw th;
    }

    private static final void o() {
        ChatSessionReportHelper r0 = a;
        String r1 = r0.f(2);
        h.lock();     // Catch: Throwable -> L16
        File r2 = new File(r1);     // Catch: Throwable -> L16
        if (r2.exists() == false) goto L14;
        Map r3 = (Map) com.yy.base.utils.json.a.h(r1, r0.g());     // Catch: Throwable -> L16
        if (r3 == null) goto L13;
        Iterator r4 = r3.entrySet().iterator();     // Catch: Throwable -> L16
    L9:
        if (r4.hasNext() == false) goto L13;
        Map.Entry r5 = (Map.Entry) r4.next();     // Catch: Throwable -> L16
        String r6 = (String) r5.getKey();     // Catch: Throwable -> L16
        com.yy.hiyo.im.session.report.data.a r7 = (com.yy.hiyo.im.session.report.data.a) r5.getValue();     // Catch: Throwable -> L16
        if (TextUtils.isEmpty(r6) == true) goto L9;
        f.put(r6, r7);     // Catch: Throwable -> L16
    L13:
        r2.delete();     // Catch: Throwable -> L16
    L14:
        h.unlock();
        b r8 = b.a;
        HashMap<String, com.yy.hiyo.im.session.report.data.a> r9 = f;
        r8.l(r9);
        r9.clear();
        return;
    L16:
        th = move-exception;
        h.unlock();
        throw th;
    }

    private final void p() {
        if ((System.currentTimeMillis() - i) <= 10000) goto L6;
        u.q(new d());
        i = System.currentTimeMillis();
        return;
    }

    private static final void q() {
        b r0 = b.a;
        int r1 = r0.e().size();
        if (r1 > 0) goto L10;
        return;
    L10:
        ReentrantLock r2 = g;     // Catch: Throwable -> L6
        r2.lock();     // Catch: Throwable -> L6
        HashMap r3 = new HashMap(r1);     // Catch: Throwable -> L6
        r3.putAll(r0.e());     // Catch: Throwable -> L6
        ChatSessionReportHelper r4 = a;     // Catch: Throwable -> L6
        com.yy.base.utils.json.a.q(r4.f(1), r3, r4.h());     // Catch: Throwable -> L6
        r2.unlock();
        return;
    L6:
        th = move-exception;
        g.unlock();
        throw th;
    }

    private final void r() {
        if ((System.currentTimeMillis() - j) <= 10000) goto L6;
        u.q(new c());
        j = System.currentTimeMillis();
        return;
    }

    private static final void s() {
        b r0 = b.a;
        int r1 = r0.f().size();
        if (r1 > 0) goto L10;
        return;
    L10:
        ReentrantLock r2 = h;     // Catch: Throwable -> L6
        r2.lock();     // Catch: Throwable -> L6
        HashMap r3 = new HashMap(r1);     // Catch: Throwable -> L6
        r3.putAll(r0.f());     // Catch: Throwable -> L6
        ChatSessionReportHelper r4 = a;     // Catch: Throwable -> L6
        com.yy.base.utils.json.a.q(r4.f(2), r3, r4.g());     // Catch: Throwable -> L6
        r2.unlock();
        return;
    L6:
        th = move-exception;
        h.unlock();
        throw th;
    }

    public final void i() {
        p();
    }

    public final void j() {
        r();
    }

    @Override // com.yy.framework.core.t
    public void notify(@Nullable y r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.a != com.yy.framework.core.e.l) goto L8;
        a.k();
        return;
    }
}
