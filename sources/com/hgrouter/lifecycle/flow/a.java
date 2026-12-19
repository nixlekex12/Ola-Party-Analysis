package com.hgrouter.lifecycle.flow;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@SourceDebugExtension
public final class a {

    @NotNull
    private final HashMap<String, e> a;

    @NotNull
    private final HashMap<String, f> b;

    @NotNull
    private final CopyOnWriteArrayList<e> c;

    @NotNull
    private final CopyOnWriteArrayList<Runnable> d;
    private volatile boolean e;

    @NotNull
    private final List<e> f;

    public a() {
        this.a = new HashMap();
        this.b = new HashMap();
        this.c = new CopyOnWriteArrayList();
        this.d = new CopyOnWriteArrayList();
        this.f = new ArrayList();
    }

    private final void d(e r4) {
        if (r4.g() == true) goto L22;
        Set<e> r0 = e(r4);
        if (k(r0) == false) goto L18;
        if (this.f.contains(r4) == true) goto L16;
        this.f.add(r4);
        Iterator<e> r1 = r0.iterator();
    L10:
        if (r1.hasNext() == false) goto L12;
        d(r1.next());
        goto L10
    L12:
        this.f.remove(r4);
        if (this.c.contains(r4) == true) goto L23;
    L19:
        this.c.add(r4);
        return;
    L23:
        return;
    L16:
        throw new IllegalArgumentException("Hgouter::Digraph::Cyclic dependency " + g(this.f, r4));
    L18:
        if (this.c.contains(r4) == false) goto L19;
        return;
    }

    private final String g(List<? extends e> r3, e r4) {
        if (r3 != null) goto L4;
        return "";
    L4:
        if (r3.isEmpty() == true) goto L17;
        StringBuilder r0 = new StringBuilder();
        Iterator<? extends e> r5 = r3.iterator();
    L8:
        if (r5.hasNext() == false) goto L10;
        r0.append(r5.next().f());
        r0.append("-->");
        goto L8
    L10:
        if (r4 == null) goto L12;
        r0.append(r4.f());
    L12:
        String r6 = r0.toString();
        Intrinsics.checkNotNullExpressionValue(r6, "stringBuilder.toString()");
        return r6;
    L17:
        return "";
    }

    public static /* synthetic */ f i(a r0, String r1, boolean r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L6;
        r2 = false;
    L6:
        return r0.h(r1, r2);
    }

    private final boolean k(Set<? extends e> r2) {
        if (r2 != null) goto L5;
    L7:
        return false;
    L5:
        if ((!r2.isEmpty()) == false) goto L7;
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final f l(String r3, boolean r4) {
        if (r4 == false) goto L6;
        String r1 = null;
        return new f(r3, r1, 2, 0 == true ? 1 : 0);
    L6:
        if (Intrinsics.c(r3, "HgRouter_Flow_Task_Initialization") == false) goto L9;
        return new f("HgRouter_Flow_Task_Initialization", "HgRouter_Before_Flow_Task_Initialization");
    L9:
        if (Intrinsics.c(r3, "hgroute_main_activity_created") == false) goto L12;
        return new f("hgroute_main_activity_created", "HgRouter_Flow_Task_Initialization");
    L12:
        return new f(r3, "HgRouter_Flow_Task_Initialization");
    }

    static /* synthetic */ f m(a r0, String r1, boolean r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L6;
        r2 = false;
    L6:
        return r0.l(r1, r2);
    }

    public final boolean a(@NotNull Runnable r2) {
        Intrinsics.checkNotNullParameter(r2, "r");
        return this.d.add(r2);
    }

    public final void b(@Nullable e r6) {
        if (r6 == null) goto L5;
        boolean r2 = true;
    L6:
        com.yy.base.a.m(r2, "FlowTask Task is Null");
        String r3 = null;
        if (r6 == null) goto L9;
        String r4 = r6.f();
    L10:
        boolean r0 = true ^ TextUtils.isEmpty(r4);
        StringBuilder r5 = new StringBuilder();
        r5.append("FlowTask name is Empty ");
        if (r6 == null) goto L13;
        String r7 = r6.getClass().getName();
    L14:
        r5.append(r7);
        com.yy.base.a.m(r0, r5.toString());
        StringBuilder r1 = new StringBuilder();
        r1.append("FlowTask addTask ");
        if (r6 == null) goto L17;
        r3 = r6.f();
    L17:
        r1.append(r3);
        com.yy.base.a.l("FlowTask", r1.toString(), new Object[0]);
        if (r6 == null) goto L25;
        String r8 = r6.f();
        if (r8 != null) goto L22;
        return;
    L22:
        if (this.a.containsKey(r8) == true) goto L27;
        this.a.put(r8, r6);
        return;
    L27:
        return;
    L25:
        return;
    L13:
        r7 = null;
        goto L14
    L9:
        r4 = null;
        goto L10
    L5:
        r2 = false;
        goto L6
    }

    public final void c() {
        o("HgRouter_Before_Flow_Task_Initialization");
    }

    @NotNull
    public final Set<e> e(@NotNull e r7) {
        Intrinsics.checkNotNullParameter(r7, "root");
        HashSet r0 = new HashSet();
        Iterator<String> r8 = r7.d().iterator();
    L4:
        if (r8.hasNext() == false) goto L9;
        String r1 = r8.next();
        e r2 = this.a.get(r1);
        if (r2 == null) goto L7;
        r0.add(r2);
        goto L4
    L7:
        HashMap<String, f> r3 = this.b;
        Intrinsics.checkNotNullExpressionValue(r1, "key");
        r3.put(r1, m(this, r1, false, 2, null));
        goto L4
    L9:
        return r0;
    }

    public final boolean f() {
        return this.e;
    }

    @NotNull
    public final f h(@NotNull String r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "name");
        f r0 = this.b.get(r2);
        if (r0 != null) goto L5;
        r0 = l(r2, r3);
        this.b.put(r2, r0);
    L5:
        Intrinsics.checkNotNullExpressionValue(r0, "virtualTasks[name] ?: le…vtask\n        vtask\n    }");
        return r0;
    }

    public final void j() {
        Iterator<e> r0 = this.a.values().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        e r1 = r0.next();
        Intrinsics.checkNotNullExpressionValue(r1, "task");
        d(r1);
        goto L4
    L6:
        this.e = true;
        Iterator<T> r2 = this.d.iterator();
    L8:
        if (r2.hasNext() == false) goto L10;
        ((Runnable) r2.next()).run();
        goto L8
    }

    public final void n(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "name");
        Collection<f> r0 = this.b.values();
        Intrinsics.checkNotNullExpressionValue(r0, "virtualTasks.values");
        Iterator<T> r1 = r0.iterator();
    L4:
        if (r1.hasNext() == false) goto L8;
        f r2 = (f) r1.next();
        if (r2.d().contains(r4) == false) goto L4;
        r2.n();
        goto L4
    }

    public final void o(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "name");
        f r1 = h(r5, true);
        this.b.put(r5, r1);
        r1.k();
        Collection<e> r2 = this.a.values();
        Intrinsics.checkNotNullExpressionValue(r2, "tasks.values");
        Iterator<T> r3 = r2.iterator();
    L4:
        if (r3.hasNext() == false) goto L12;
        e r4 = (e) r3.next();
        if (r4.c() == true) goto L4;
        if (r4.d().size() != 1) goto L4;
        if (r4.d().contains(r5) == false) goto L4;
        r4.k();
        goto L4
    }

    public final void p() {
        Iterator<e> r0 = this.c.iterator();
    L4:
        if (r0.hasNext() == false) goto L19;
        e r1 = r0.next();
        if (r1.h() == false) goto L4;
        boolean r2 = true;
        Iterator<T> r3 = r1.d().iterator();
    L9:
        if (r3.hasNext() == false) goto L17;
        String r4 = (String) r3.next();
        f r6 = this.a.get(r4);
        if (r6 != null) goto L13;
        r6 = this.b.get(r4);
    L13:
        if (r6 == null) goto L9;
        if (r6.g() == true) goto L9;
        r2 = false;
        goto L9
    L17:
        if (r2 == false) goto L4;
        com.yy.base.a.l("FlowTask", "do flow task:" + r1.f(), new Object[0]);
        r1.k();
        goto L4
    }
}
