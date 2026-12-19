package com.yy.hiyo.bbs.service;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.common.DataStatus;
import com.yy.base.utils.s1;
import com.yy.base.utils.w1;
import com.yy.hiyo.bbs.base.bean.d1;
import com.yy.hiyo.bbs.base.bean.e1;
import com.yy.hiyo.bbs.base.bean.f1;
import com.yy.hiyo.bbs.base.bean.g1;
import com.yy.hiyo.bbs.base.bean.h1;
import com.yy.hiyo.bbs.base.bean.i1;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class BbsVisitService implements com.yy.hiyo.bbs.base.service.d {

    @NotNull
    public static final a g = null;

    @NotNull
    private final kotlin.j a;

    @NotNull
    private final Map<String, Map<String, e1>> b;

    @NotNull
    private DataStatus c;

    @NotNull
    private final List<com.yy.appbase.common.c> d;

    @Nullable
    private Runnable f;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        g = new a(null);
    }

    public BbsVisitService() {
        this.a = kotlin.k.b(BbsVisitService$cacheFile$2.INSTANCE);
        this.b = new LinkedHashMap();
        this.c = DataStatus.NONE;
        this.d = new ArrayList();
    }

    public static /* synthetic */ void b(BbsVisitService r0, f1 r1) {
        x(r0, r1);
    }

    public static /* synthetic */ void c(BbsVisitService r0, f1 r1) {
        v(r0, r1);
    }

    public static /* synthetic */ void d(BbsVisitService r0, f1 r1) {
        q(r0, r1);
    }

    public static /* synthetic */ void e(BbsVisitService r0) {
        p(r0);
    }

    private final boolean f(e1 r5) {
        com.yy.base.logger.m.o();
        if (r5 != null) goto L5;
        return true;
    L5:
        long r0 = System.currentTimeMillis();
        boolean r6 = s1.r(r5.a(), r0);
        com.yy.base.logger.m.o();
        return r6;
    }

    private final boolean h(String r2, String r3) {
        Map<String, e1> r4 = this.b.get(r2);
        if (r4 == null) goto L5;
        e1 r5 = r4.get(r3);
    L7:
        return f(r5);
    L5:
        r5 = null;
        goto L7
    }

    private final File i() {
        return (File) this.a.getValue();
    }

    private final String l(d1 r2) {
        if ((r2 instanceof h1) == false) goto L6;
        return "topic";
    L6:
        if ((r2 instanceof g1) == false) goto L9;
        return RemoteMessageConst.Notification.TAG;
    L9:
        if ((r2 instanceof i1) == false) goto L13;
        return "topic_type";
    L13:
        throw new NoWhenBranchMatchedException();
    }

    private final void n() {
        this.c = DataStatus.LOADING;
        com.yy.base.taskexecutor.u.q(new h(this));
    }

    private static final void p(final BbsVisitService r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        final f1 r0 = r2.t();
        com.yy.base.taskexecutor.u.W(new i(r2, r0));
    }

    private static final void q(BbsVisitService r1, f1 r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.s(r2);
    }

    private final void s(f1 r13) {
        this.b.clear();
        long r0 = System.currentTimeMillis();
        if (r13 != null) goto L5;
    L18:
        this.c = DataStatus.READY;
        Iterator<T> r14 = this.d.iterator();
    L20:
        if (r14.hasNext() == false) goto L22;
        ((com.yy.appbase.common.c) r14.next()).onFinish();
        goto L20
    L22:
        this.d.clear();
        return;
    L5:
        if (r13.b() != com.yy.appbase.account.b.n()) goto L18;
        Iterator<Map.Entry<String, Map<String, e1>>> r15 = r13.a().entrySet().iterator();
    L8:
        if (r15.hasNext() == false) goto L18;
        Map.Entry<String, Map<String, e1>> r2 = r15.next();
        String r3 = r2.getKey();
        Map<String, e1> r4 = r2.getValue();
        LinkedHashMap r5 = new LinkedHashMap();
        Iterator<Map.Entry<String, e1>> r6 = r4.entrySet().iterator();
    L11:
        if (r6.hasNext() == false) goto L16;
        Map.Entry<String, e1> r7 = r6.next();
        String r8 = r7.getKey();
        e1 r9 = r7.getValue();
        if ((r0 - r9.c()) >= 604800000) goto L11;
        r5.put(r8, r9);
        goto L11
    L16:
        if ((!r5.isEmpty()) == false) goto L8;
        this.b.put(r3, r5);
        goto L8
    }

    private final f1 t() {
        if (w1.j0(i().getAbsolutePath()) == true) goto L5;
        return null;
    L5:
        String r0 = w1.s0(i().getAbsolutePath());
        if (r0 != null) goto L8;
    L11:
        boolean r2 = true;
    L12:
        if (r2 == false) goto L15;
        return null;
    L15:
        return (f1) com.yy.base.utils.json.a.j(r0, f1.class);
    L8:
        if (kotlin.text.h.C(r0) == true) goto L11;
        r2 = false;
        goto L12
    }

    private final void u() {
        Runnable r0 = this.f;
        if (r0 == null) goto L5;
        com.yy.base.taskexecutor.u.Y(r0);
    L5:
        LinkedHashMap r1 = new LinkedHashMap();
        Iterator<Map.Entry<String, Map<String, e1>>> r2 = this.b.entrySet().iterator();
    L7:
        if (r2.hasNext() == false) goto L9;
        Map.Entry<String, Map<String, e1>> r3 = r2.next();
        String r4 = r3.getKey();
        LinkedHashMap r5 = new LinkedHashMap();
        r5.putAll(r3.getValue());
        r1.put(r4, r5);
        goto L7
    L9:
        final f1 r6 = new f1(com.yy.appbase.account.b.n(), r1);
        Runnable r7 = new f(this, r6);
        this.f = r7;
        com.yy.base.taskexecutor.u.X(r7, 5000);
    }

    private static final void v(final BbsVisitService r1, final f1 r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$logs");
        com.yy.base.taskexecutor.u.q(new g(r1, r2));
        r1.f = null;
    }

    private static final void x(BbsVisitService r1, f1 r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$logs");
        r1.y(r2);
    }

    private final void y(f1 r3) {
        String r4 = com.yy.base.utils.json.a.o(r3);
        File r0 = i();
        monitor-enter(r0);
        w1.D0(r4, i().getAbsolutePath());     // Catch: Throwable -> L7
        Unit r5 = Unit.a;     // Catch: Throwable -> L7
        monitor-exit(r0);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    private final void z(String r5, d1 r6) {
        long r0 = System.currentTimeMillis();
        Map<String, e1> r2 = this.b.get(r5);
        if (r2 != null) goto L5;
        r2 = new LinkedHashMap();
        this.b.put(r5, r2);
    L5:
        e1 r7 = r2.get(r6.a());
        if (r7 != null) goto L8;
        r7 = new e1(r6.a());
        r7.d(r0);
        r2.put(r6.a(), r7);
    L8:
        r7.e(r0);
    }

    @Override // com.yy.hiyo.bbs.base.service.d
    @NotNull
    public List<e1> Mk(@NotNull d1 r4) {
        Intrinsics.checkNotNullParameter(r4, "action");
        ArrayList r0 = new ArrayList();
        String r5 = l(r4);
        Map<String, e1> r6 = this.b.get(r5);
        if (r6 == null) goto L12;
        Collection<e1> r7 = r6.values();
        if (r7 == null) goto L12;
        Iterator<T> r8 = r7.iterator();
    L8:
        if (r8.hasNext() == false) goto L12;
        e1 r1 = (e1) r8.next();
        if (f(r1) == true) goto L8;
        r0.add(r1);
    L12:
        com.yy.base.logger.m.o();
        return r0;
    }

    @Override // com.yy.hiyo.bbs.base.service.d
    public void Oi(@NotNull d1 r2) {
        Intrinsics.checkNotNullParameter(r2, "action");
        z(l(r2), r2);
        u();
    }

    @Override // com.yy.hiyo.bbs.base.service.d
    public boolean iz(@NotNull d1 r2) {
        Intrinsics.checkNotNullParameter(r2, "action");
        return h(l(r2), r2.a());
    }

    @Override // com.yy.hiyo.bbs.base.service.d
    public void xb(@Nullable com.yy.appbase.common.c r3) {
        if (this.c != DataStatus.READY) goto L6;
        if (r3 == null) goto L12;
        r3.onFinish();
        return;
    L12:
        return;
    L6:
        if (r3 == null) goto L9;
        this.d.add(r3);
    L9:
        if (this.c != DataStatus.NONE) goto L14;
        n();
        return;
    }
}
