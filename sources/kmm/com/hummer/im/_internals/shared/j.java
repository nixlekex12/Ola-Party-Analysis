package kmm.com.hummer.im._internals.shared;

import android.content.Context;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.j0;
import kotlin.collections.r;
import kotlin.collections.s0;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.d0;
import kotlin.jvm.internal.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class j {

    @NotNull
    public static final j a = null;
    private static boolean b;

    @NotNull
    private static final HashMap<kotlin.reflect.c<? extends Object>, h> c = null;

    @NotNull
    private static final HashMap<kotlin.reflect.c<? extends Object>, Set<kotlin.reflect.c<? extends Object>>> d = null;

    @NotNull
    private static final HashMap<kotlin.reflect.c<? extends Object>, Set<kotlin.reflect.c<? extends Object>>> e = null;

    @Metadata
    public static final class a implements kmm.com.hummer.im._internals.bridge.i {
        final /* synthetic */ ArrayList<h> a;

        a(ArrayList<h> r1) {
            this.a = r1;
        }

        @Override // kmm.com.hummer.im._internals.bridge.i
        public void run() {
            Iterator<h> r0 = this.a.iterator();
        L4:
            if (r0.hasNext() == false) goto L6;
            h r1 = r0.next();
            r1.h();
            kmm.com.hummer.im._internals.bridge.h.d("SVCPD", kmm.com.hummer.im._internals.log.trace.a.f.a("initService").e(j.e(j.a, z.b(r1.getClass()))));
            goto L4
        }
    }

    @Metadata
    public static final class b implements kmm.com.hummer.im._internals.bridge.i {
        final /* synthetic */ kmm.com.hummer.im.model.completion.f a;

        b(kmm.com.hummer.im.model.completion.f r1) {
            this.a = r1;
        }

        @Override // kmm.com.hummer.im._internals.bridge.i
        public void run() {
            j r0 = j.a;
            ArrayList r1 = j.f(r0, j.b());
            kmm.com.hummer.im._internals.bridge.h.d("SVCPD", kmm.com.hummer.im._internals.log.trace.a.f.a("openServices").e(j.c(r0, r1)));
            j.d(r0, r1, 0, this.a);
        }
    }

    @Metadata
    public static final class c implements kmm.com.hummer.im.model.completion.c {
        final /* synthetic */ h a;
        final /* synthetic */ List<h> b;
        final /* synthetic */ int c;
        final /* synthetic */ kmm.com.hummer.im.model.completion.f d;

        /* JADX WARN: Multi-variable type inference failed */
        c(h r1, List<? extends h> r2, int r3, kmm.com.hummer.im.model.completion.f r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // kmm.com.hummer.im.model.completion.c
        public void onSuccess() {
            d0 r0 = d0.a;
            String r1 = String.format("openService | Success - %s", Arrays.copyOf(new Object[]{this.a.getClass().getSimpleName()}, 1));
            Intrinsics.checkNotNullExpressionValue(r1, "format(format, *args)");
            kmm.com.hummer.im._internals.bridge.h.a("SVCPD", r1);
            j.d(j.a, this.b, this.c + 1, this.d);
        }
    }

    @Metadata
    public static final class d implements kmm.com.hummer.im.model.completion.b {
        final /* synthetic */ h a;
        final /* synthetic */ int b;
        final /* synthetic */ List<h> c;
        final /* synthetic */ kmm.com.hummer.im.model.completion.f d;

        /* JADX WARN: Multi-variable type inference failed */
        d(h r1, int r2, List<? extends h> r3, kmm.com.hummer.im.model.completion.f r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // kmm.com.hummer.im.model.completion.b
        public void a(@NotNull kmm.com.hummer.im.f r6) {
            Intrinsics.checkNotNullParameter(r6, "error");
            kmm.com.hummer.im._internals.log.trace.a r0 = kmm.com.hummer.im._internals.log.trace.a.f.a("openService");
            d0 r1 = d0.a;
            String r2 = String.format("Failed - %s", Arrays.copyOf(new Object[]{this.a.getClass().getSimpleName()}, 1));
            Intrinsics.checkNotNullExpressionValue(r2, "format(format, *args)");
            kmm.com.hummer.im._internals.bridge.h.c("SVCPD", r6, r0.e(r2));
            int r3 = this.b - 1;
        L4:
            if ((-1) >= r3) goto L6;
            this.c.get(r3).f();
            r3 = r3 - 1;
            goto L4
        L6:
            kmm.com.hummer.im.model.completion.a.a(this.d, r6);
        }
    }

    static {
        a = new j();
        c = new HashMap();
        d = new HashMap();
        e = new HashMap();
    }

    private j() {
    }

    public static /* synthetic */ boolean a(String r0) {
        return l(r0);
    }

    public static final /* synthetic */ HashMap b() {
        return e;
    }

    public static final /* synthetic */ String c(j r0, List r1) {
        return r0.o(r1);
    }

    public static final /* synthetic */ void d(j r0, List r1, int r2, kmm.com.hummer.im.model.completion.f r3) {
        r0.p(r1, r2, r3);
    }

    public static final /* synthetic */ String e(j r0, kotlin.reflect.c r1) {
        return r0.v(r1);
    }

    public static final /* synthetic */ ArrayList f(j r0, Map r1) {
        return r0.w(r1);
    }

    private final Set<kotlin.reflect.c<? extends Object>> g(kotlin.reflect.c<? extends Object> r3) {
        HashMap<kotlin.reflect.c<? extends Object>, Set<kotlin.reflect.c<? extends Object>>> r0 = e;
        Set<kotlin.reflect.c<? extends Object>> r1 = r0.get(r3);
        if (r1 != null) goto L6;
        HashSet r2 = new HashSet();
        r0.put(r3, r2);
        return r2;
    L6:
        return r1;
    }

    private final Map<kotlin.reflect.c<? extends Object>, Set<kotlin.reflect.c<? extends Object>>> h(Map<kotlin.reflect.c<? extends Object>, ? extends Set<kotlin.reflect.c<? extends Object>>> r5) {
        HashMap r0 = new HashMap();
        Iterator<Map.Entry<kotlin.reflect.c<? extends Object>, ? extends Set<kotlin.reflect.c<? extends Object>>>> r6 = r5.entrySet().iterator();
    L4:
        if (r6.hasNext() == false) goto L6;
        Map.Entry<kotlin.reflect.c<? extends Object>, ? extends Set<kotlin.reflect.c<? extends Object>>> r1 = r6.next();
        r0.put(r1.getKey(), new HashSet(r1.getValue()));
        goto L4
    L6:
        return r0;
    }

    @JvmStatic
    public static final void i() {
        j r0 = a;
        ArrayList<h> r1 = r0.w(e);
        kmm.com.hummer.im._internals.bridge.h.d("SVCPD", kmm.com.hummer.im._internals.log.trace.a.f.a("closeServices").e(r0.o(r1)));
        Collections.reverse(r1);
        Iterator<h> r2 = r1.iterator();
    L4:
        if (r2.hasNext() == false) goto L6;
        h r3 = r2.next();
        r3.f();
        kmm.com.hummer.im._internals.bridge.h.d("SVCPD", kmm.com.hummer.im._internals.log.trace.a.f.a("closeService").e(r3.getClass().getSimpleName()));
        goto L4
    }

    @JvmStatic
    @Nullable
    public static final <Interface> Interface j(@Nullable kotlin.reflect.c<Interface> r5) {
        if (r5 != null) goto L5;
        kmm.com.hummer.im._internals.bridge.h.b("SVCPD", kmm.com.hummer.im._internals.log.trace.a.f.a("get").c("get", r5));
        return null;
    L5:
        HashMap<kotlin.reflect.c<? extends Object>, h> r0 = c;
        monitor-enter(r0);
        Iterator<Map.Entry<kotlin.reflect.c<? extends Object>, h>> r1 = r0.entrySet().iterator();     // Catch: Throwable -> L20
    L9:
        if (r1.hasNext() == false) goto L14;
        Map.Entry<kotlin.reflect.c<? extends Object>, h> r2 = r1.next();     // Catch: Throwable -> L20
        kotlin.reflect.c<? extends Object> r3 = r2.getKey();     // Catch: Throwable -> L20
        Interface r4 = (Interface) r2.getValue();
        if (r5.getClass().isAssignableFrom(kotlin.jvm.a.a(r3)) == false) goto L9;
        monitor-exit(r0);
        return r4;
    L14:
        Unit r6 = Unit.a;     // Catch: Throwable -> L20
        monitor-exit(r0);
        Interface r7 = (Interface) c.get(r5);
        if (r7 != null) goto L19;
        kmm.com.hummer.im._internals.bridge.h.b("SVCPD", kmm.com.hummer.im._internals.log.trace.a.f.a("get").c("Service Not Found:", r5.getClass().getName()));
    L19:
        return r7;
    L20:
        th = move-exception;
        throw th;
    }

    @JvmStatic
    public static final void k(@NotNull Context r5, @NotNull String r6) {
        Intrinsics.checkNotNullParameter(r5, "appContext");
        Intrinsics.checkNotNullParameter(r6, "packageName");
        if (b == false) goto L5;
        return;
    L5:
        Set<Class<?>> r7 = g.a(r5, kmm.com.hummer.im.d.a.y(), r6, Object.class, new i());
        j r8 = a;     // Catch: Exception -> L8
        Intrinsics.checkNotNullExpressionValue(r7, "loaderClasses");     // Catch: Exception -> L8
        r8.n(r7);     // Catch: Exception -> L8
        r8.s(r7);     // Catch: Exception -> L8
    L10:
        j r9 = a;
        HashMap<kotlin.reflect.c<? extends Object>, Set<kotlin.reflect.c<? extends Object>>> r10 = d;
        r9.m("Static", r10);
        r9.m("Dynamic", e);
        ArrayList<h> r11 = r9.w(r10);
        if (r11.isEmpty() == false) goto L13;
        kmm.com.hummer.im._internals.bridge.h.b("SVCPD", kmm.com.hummer.im._internals.log.trace.a.f.a("loadServicesIfNeeded").c("sortedServices", r11));
    L13:
        kmm.com.hummer.im._internals.bridge.f.a.f().c(new a(r11));
        b = true;
        return;
    L8:
        e = move-exception;
        kmm.com.hummer.im._internals.bridge.h.c("SVCPD", new kmm.com.hummer.im.f(1000, "Fail loading services"), kmm.com.hummer.im._internals.log.trace.a.f.a("loadServicesIfNeeded").e(e.getLocalizedMessage()));
        goto L10
    }

    private static final boolean l(String r7) {
        Intrinsics.checkNotNullExpressionValue(r7, "className");
        String r8 = r7.substring(kotlin.text.h.n0(r7, ".", 0, false, 6, null) + 1);
        Intrinsics.checkNotNullExpressionValue(r8, "this as java.lang.String).substring(startIndex)");
        if (kotlin.text.h.P(r8, "SP", false, 2, null) == true) goto L5;
    L7:
        return false;
    L5:
        if (kotlin.text.h.y(r8, "ModuleLoader", false, 2, null) == false) goto L7;
        return true;
    }

    private final void m(String r7, Map<kotlin.reflect.c<? extends Object>, ? extends Set<kotlin.reflect.c<? extends Object>>> r8) {
        StringBuilder r0 = new StringBuilder();
        r0.append("```mermaid\n");
        r0.append("graph TD\n");
        Iterator<Map.Entry<kotlin.reflect.c<? extends Object>, ? extends Set<kotlin.reflect.c<? extends Object>>>> r9 = r8.entrySet().iterator();
    L4:
        if (r9.hasNext() == false) goto L12;
        Map.Entry<kotlin.reflect.c<? extends Object>, ? extends Set<kotlin.reflect.c<? extends Object>>> r1 = r9.next();
        kotlin.reflect.c<? extends Object> r2 = r1.getKey();
        Set<kotlin.reflect.c<? extends Object>> r3 = r1.getValue();
        if (r3.size() != 0) goto L8;
        r0.append(v(r2));
        r0.append("\n");
    L8:
        Iterator<kotlin.reflect.c<? extends Object>> r4 = r3.iterator();
    L10:
        if (r4.hasNext() == false) goto L4;
        kotlin.reflect.c<? extends Object> r5 = r4.next();
        r0.append(v(r2));
        r0.append("-->");
        r0.append(v(r5));
        r0.append("\n");
        goto L10
    L12:
        r0.append("```");
        kmm.com.hummer.im._internals.log.trace.a r10 = kmm.com.hummer.im._internals.log.trace.a.f.a("dependencies");
        d0 r6 = d0.a;
        String r11 = String.format("%s\n%s", Arrays.copyOf(new Object[]{r7, r0}, 2));
        Intrinsics.checkNotNullExpressionValue(r11, "format(format, *args)");
        kmm.com.hummer.im._internals.bridge.h.d("SVCPD", r10.e(r11));
    }

    private final void n(Set<? extends Class<?>> r4) {
        ArrayList r0 = new ArrayList();
        Iterator<? extends Class<?>> r5 = r4.iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        String r1 = r5.next().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(r1, "loaderClazz.simpleName");
        r0.add(u(r1));
        goto L4
    L6:
        kmm.com.hummer.im._internals.bridge.h.d("SVCPD", kmm.com.hummer.im._internals.log.trace.a.f.a("loadedModules").e(TextUtils.join(", ", r0)));
    }

    private final String o(List<? extends h> r3) {
        ArrayList r0 = new ArrayList();
        Iterator<? extends h> r4 = r3.iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        r0.add(r4.next().getClass().getSimpleName());
        goto L4
    L6:
        String r5 = TextUtils.join(", ", r0);
        Intrinsics.checkNotNullExpressionValue(r5, "join(\", \", names)");
        return r5;
    }

    private final void p(List<? extends h> r4, int r5, kmm.com.hummer.im.model.completion.f r6) {
        if (r5 < r4.size()) goto L6;
        kmm.com.hummer.im.model.completion.a.d(r6);
        return;
    L6:
        h r0 = r4.get(r5);
        r0.s(new kmm.com.hummer.im.model.completion.f().m(new c(r0, r4, r5, r6)).l(new d(r0, r5, r4, r6)));
    }

    @JvmStatic
    public static final void r(@NotNull kotlin.reflect.c<? extends Object> r3, @NotNull h r4) {
        Intrinsics.checkNotNullParameter(r3, "interfaceClass");
        Intrinsics.checkNotNullParameter(r4, "service");
        HashMap<kotlin.reflect.c<? extends Object>, h> r0 = c;
        monitor-enter(r0);
        h r1 = r0.put(r3, r4);     // Catch: Throwable -> L11
        monitor-exit(r0);
        HashMap<kotlin.reflect.c<? extends Object>, Set<kotlin.reflect.c<? extends Object>>> r2 = d;
        j r5 = a;
        r2.put(r3, r5.t(r4.d()));
        r5.g(r3).addAll(r5.t(r4.g()));
        Iterator<kotlin.reflect.c<? extends Object>> r6 = r5.t(r4.v()).iterator();
    L8:
        if (r6.hasNext() == false) goto L10;
        kotlin.reflect.c<? extends Object> r7 = r6.next();
        a.g(r7).add(r3);
        goto L8
    L10:
        return;
    L11:
        th = move-exception;
        throw th;
    }

    private final void s(Set<? extends Class<?>> r4) throws InstantiationException, IllegalAccessException {
        Iterator<? extends Class<?>> r5 = r4.iterator();
    L4:
        if (r5.hasNext() == false) goto L18;
        f r0 = (f) r5.next().newInstance();
        if (r0 != null) goto L8;
        kmm.com.hummer.im._internals.bridge.h.b("SVCPD", kmm.com.hummer.im._internals.log.trace.a.f.a("registerServicesByModuleLoaders").c("loader", r0));
    L8:
        if (r0 == null) goto L10;
        r0.initModule();
    L10:
        if (r0 == null) goto L13;
        Map<kotlin.reflect.c<? extends Object>, h> r1 = r0.getServices();
        if (r1 == null) goto L13;
    L14:
        Iterator<Map.Entry<kotlin.reflect.c<? extends Object>, h>> r2 = r1.entrySet().iterator();
    L16:
        if (r2.hasNext() == false) goto L4;
        Map.Entry<kotlin.reflect.c<? extends Object>, h> r3 = r2.next();
        r(r3.getKey(), r3.getValue());
    L13:
        r1 = j0.h();
        goto L14
    }

    private final Set<kotlin.reflect.c<? extends Object>> t(kotlin.reflect.c<? extends Object>[] r3) {
        if (r3 != null) goto L5;
        return new HashSet();
    L5:
        return new HashSet(r.p(Arrays.copyOf(r3, r3.length)));
    }

    private final String u(String r8) {
        if (kotlin.text.h.P(r8, "SP", false, 2, null) == true) goto L6;
        kmm.com.hummer.im._internals.bridge.h.b("SVCPD", kmm.com.hummer.im._internals.log.trace.a.f.a("simpleModuleName").c("SP", r8));
    L6:
        if (kotlin.text.h.y(r8, "ModuleLoader", false, 2, null) == true) goto L8;
        kmm.com.hummer.im._internals.bridge.h.b("SVCPD", kmm.com.hummer.im._internals.log.trace.a.f.a("simpleModuleName").c("ModuleLoader", r8));
    L8:
        String r9 = r8.substring(2, r8.length() - 12);
        Intrinsics.checkNotNullExpressionValue(r9, "this as java.lang.String…ing(startIndex, endIndex)");
        return r9;
    }

    private final String v(kotlin.reflect.c<? extends Object> r5) {
        String r6 = r5.f();
        if (r6 != null) goto L6;
        r6 = "";
    L6:
        if (kotlin.text.h.y(r6, "Service", false, 2, null) == false) goto L9;
        String r7 = r6.substring(0, r6.length() - 7);
        Intrinsics.checkNotNullExpressionValue(r7, "this as java.lang.String…ing(startIndex, endIndex)");
        return r7;
    L9:
        return r6;
    }

    private final ArrayList<h> w(Map<kotlin.reflect.c<? extends Object>, ? extends Set<kotlin.reflect.c<? extends Object>>> r11) {
        Map<kotlin.reflect.c<? extends Object>, Set<kotlin.reflect.c<? extends Object>>> r12 = h(r11);
        HashMap r0 = new HashMap();
        Iterator<kotlin.reflect.c<? extends Object>> r1 = r12.keySet().iterator();
    L4:
        if (r1.hasNext() == false) goto L6;
        r0.put(r1.next(), new HashSet());
        goto L4
    L6:
        ArrayList r2 = new ArrayList();
        Iterator<Map.Entry<kotlin.reflect.c<? extends Object>, Set<kotlin.reflect.c<? extends Object>>>> r3 = r12.entrySet().iterator();
        int r4 = 0;
    L8:
        if (r3.hasNext() == false) goto L18;
        Map.Entry<kotlin.reflect.c<? extends Object>, Set<kotlin.reflect.c<? extends Object>>> r5 = r3.next();
        kotlin.reflect.c<? extends Object> r6 = r5.getKey();
        Set<kotlin.reflect.c<? extends Object>> r7 = r5.getValue();
        Iterator<kotlin.reflect.c<? extends Object>> r8 = r7.iterator();
    L11:
        if (r8.hasNext() == false) goto L16;
        Set r9 = (Set) r0.get(r8.next());
        if (r9 == null) goto L11;
        r9.add(r6);
        r4 = r4 + 1;
        goto L11
    L16:
        if (r7.size() != 0) goto L8;
        r2.add(r6);
        goto L8
    L18:
        ArrayList r10 = new ArrayList();
    L20:
        if ((!r2.isEmpty()) == false) goto L38;
        Object r13 = r2.remove(0);
        Intrinsics.checkNotNullExpressionValue(r13, "leafClasses.removeAt(0)");
        kotlin.reflect.c r14 = (kotlin.reflect.c) r13;
        r10.add(r14);
        Set r15 = (Set) r0.get(r14);
        if (r15 != null) goto L24;
        r15 = s0.d();
    L24:
        Iterator r16 = r15.iterator();
    L26:
        if (r16.hasNext() == false) goto L20;
        kotlin.reflect.c r17 = (kotlin.reflect.c) r16.next();
        Set<kotlin.reflect.c<? extends Object>> r18 = r12.get(r17);
        if (r18 == null) goto L30;
        r18.remove(r14);
    L30:
        r4 = r4 - 1;
        Set<kotlin.reflect.c<? extends Object>> r19 = r12.get(r17);
        if (r19 != null) goto L33;
    L35:
        boolean r20 = false;
    L36:
        if (r20 == false) goto L26;
        r2.add(r17);
        goto L26
    L33:
        if (r19.size() != 0) goto L35;
        r20 = true;
        goto L36
    L38:
        if (r4 == 0) goto L40;
        kmm.com.hummer.im._internals.bridge.h.b("SVCPD", kmm.com.hummer.im._internals.log.trace.a.f.a("topologicalSort").c("服务依赖异常，请检查它们的依赖关系", ""));
    L40:
        ArrayList<h> r110 = new ArrayList();
        Iterator r21 = r10.iterator();
    L42:
        if (r21.hasNext() == false) goto L47;
        h r22 = c.get((kotlin.reflect.c) r21.next());
        if (r22 == null) goto L42;
        r110.add(r22);
        goto L42
    L47:
        return r110;
    }

    public final void q(@NotNull kmm.com.hummer.im.model.completion.f r3) {
        Intrinsics.checkNotNullParameter(r3, "completion");
        kmm.com.hummer.im._internals.bridge.f.a.f().c(new b(r3));
    }
}
