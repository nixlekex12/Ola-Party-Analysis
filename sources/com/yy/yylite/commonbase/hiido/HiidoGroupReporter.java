package com.yy.yylite.commonbase.hiido;

import com.yy.base.taskexecutor.u;
import com.yy.base.utils.SystemUtils;
import com.yy.hiidostatis.api.HiidoSDK;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class HiidoGroupReporter {

    @NotNull
    public static final HiidoGroupReporter a = null;

    @NotNull
    private static final Map<String, a> b = null;

    @NotNull
    private static final List<Runnable> c = null;

    @NotNull
    private static String d;
    private static volatile boolean e;

    public static final class a {

        @NotNull
        private final String a;

        @NotNull
        private final com.yy.base.taskexecutor.j b;

        public a(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "sessionId");
            this.a = r2;
            com.yy.base.taskexecutor.j r3 = u.k();
            Intrinsics.checkNotNullExpressionValue(r3, "createAQueueExcuter()");
            this.b = r3;
        }

        public static /* synthetic */ void a(a r0, String r1) {
            k(r0, r1);
        }

        public static /* synthetic */ void b(String r0, String r1, long r2, Map r4) {
            g(r0, r1, r2, r4);
        }

        public static /* synthetic */ void c(a r0) {
            m(r0);
        }

        public static /* synthetic */ void d(a r0, b r1, List r2) {
            o(r0, r1, r2);
        }

        public static /* synthetic */ void e(a r0) {
            i(r0);
        }

        private static final void g(String r7, String r8, long r9, Map r11) {
            Intrinsics.checkNotNullParameter(r7, "$sessionId");
            Intrinsics.checkNotNullParameter(r8, "$act");
            Intrinsics.checkNotNullParameter(r11, "$period");
            HiidoSDK.o().c(r7, r8, r9, r11);
        }

        private static final void i(a r1) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            HiidoSDK.o().d(r1.a);
        }

        private static final void k(a r1, String r2) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            Intrinsics.checkNotNullParameter(r2, "$eventId");
            HiidoSDK.o().f(r1.a, r2);
        }

        private static final void m(a r1) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            HiidoSDK.o().g(r1.a);
        }

        private static final void o(a r7, b r8, List r9) {
            Intrinsics.checkNotNullParameter(r7, "this$0");
            Intrinsics.checkNotNullParameter(r8, "$event");
            Intrinsics.checkNotNullParameter(r9, "$values");
            HiidoSDK.o().s(r7.a, r8.b(), r9, r8.a(), r8.c());
        }

        public final void f(@NotNull final String r9, @NotNull final String r10, final long r11, @NotNull final Map<String, Long> r13) {
            Intrinsics.checkNotNullParameter(r9, "sessionId");
            Intrinsics.checkNotNullParameter(r10, "act");
            Intrinsics.checkNotNullParameter(r13, "period");
            this.b.execute(new f(r9, r10, r11, r13), 0);
        }

        public final void h() {
            this.b.execute(new g(this), 0);
        }

        public final void j(@NotNull final String r5) {
            Intrinsics.checkNotNullParameter(r5, "eventId");
            this.b.execute(new c(this, r5), 0);
        }

        public final void l() {
            this.b.execute(new d(this), 0);
        }

        public final void n(@NotNull final b r6) {
            Intrinsics.checkNotNullParameter(r6, "event");
            final List r0 = r.U0(r6.d().values());
            this.b.execute(new e(this, r6, r0), 0);
        }
    }

    static {
        a = new HiidoGroupReporter();
        b = new LinkedHashMap();
        c = new ArrayList();
        d = "";
    }

    private HiidoGroupReporter() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ a b(HiidoGroupReporter r6, String r7, String r8, long r9, Map r11, int r12, Object r13) {
        if ((r12 & 2) == 0) goto L5;
        r8 = "hagogroupreport";
    L5:
        String r2 = r8;
        if ((r12 & 4) == 0) goto L8;
        r9 = 0;
    L8:
        long r3 = r9;
        if ((r12 & 8) == 0) goto L12;
        r11 = new LinkedHashMap();
    L12:
        return r6.a(r7, r2, r3, r11);
    }

    private final a f(String r2) {
        a r3 = b.get(r2);
        if (r3 == null) goto L5;
        return r3;
    L5:
        return null;
    }

    private final void h() {
        d = l.a() + SystemUtils.b();
        Iterator<T> r0 = c.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((Runnable) r0.next()).run();
        goto L4
    }

    private final void j(Function0<Unit> r1) {
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v1, types: [T, com.yy.yylite.commonbase.hiido.HiidoGroupReporter$a, java.lang.Object] */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @NotNull
    public final a a(@NotNull final String r10, @NotNull final String r11, final long r12, @NotNull final Map<String, Long> r14) {
        Intrinsics.checkNotNullParameter(r10, "sessionId");
        Intrinsics.checkNotNullParameter(r11, "act");
        Intrinsics.checkNotNullParameter(r14, "period");
        final Ref$ObjectRef r0 = new Ref$ObjectRef();
        Map<String, a> r1 = b;
        ?? r2 = r1.get(r10);
        r0.element = r2;
        if (r2 == 0) goto L7;
        com.yy.base.a.c("HiidoGroupReport", "beginSession can't be use more time, close old session", new Object[0]);
    L6:
        return (a) r0.element;
    L7:
        ?? r3 = new a(r10);
        r0.element = r3;
        r1.put(r10, (a) r3);
        j(new HiidoGroupReporter$beginSession$1(r0, r10, r11, r12, r14));
        goto L6
    }

    public final void c(@Nullable String r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        a r0 = f(r3);
        if (r0 == null) goto L7;
        b.remove(r3);
    L7:
        if (r0 == null) goto L10;
        r0.h();
        return;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [T, com.yy.yylite.commonbase.hiido.HiidoGroupReporter$a] */
    /* JADX WARN: Type inference failed for: r1v3, types: [T, com.yy.yylite.commonbase.hiido.HiidoGroupReporter$a] */
    public final void d(@NotNull final HiidoNormalEvent r11) {
        Intrinsics.checkNotNullParameter(r11, "event");
        final Ref$ObjectRef r0 = new Ref$ObjectRef();
        ?? r1 = f(r11.b());
        r0.element = r1;
        if (r1 != 0) goto L5;
        r0.element = b(this, r11.b(), null, 0, null, 14, null);
    L5:
        j(new HiidoGroupReporter$flushEvent$1(r0, r11));
    }

    public final void e(@Nullable String r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        final a r3 = f(r2);
        if (r3 == null) goto L8;
        j(new HiidoGroupReporter$flushSession$1(r3));
        return;
    }

    public final void g() {
        e = true;
        h();
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [T, com.yy.yylite.commonbase.hiido.HiidoGroupReporter$a] */
    /* JADX WARN: Type inference failed for: r1v3, types: [T, com.yy.yylite.commonbase.hiido.HiidoGroupReporter$a] */
    public final void i(@NotNull final HiidoNormalEvent r11) {
        Intrinsics.checkNotNullParameter(r11, "event");
        final Ref$ObjectRef r0 = new Ref$ObjectRef();
        ?? r1 = f(r11.b());
        r0.element = r1;
        if (r1 != 0) goto L5;
        r0.element = b(this, r11.b(), null, 0, null, 14, null);
    L5:
        j(new HiidoGroupReporter$reportGroupEvent$1(r0, r11));
    }
}
