package com.yy.appbase.common;

import com.yy.base.taskexecutor.u;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class DataTransformGroup<T> {

    @NotNull
    public static final a f = null;
    private final T a;

    @NotNull
    private final Map<g<T>, b<T>> b;
    private boolean c;
    private com.yy.appbase.common.c d;

    @NotNull
    private final Function0<Unit> e;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @JvmStatic
        @NotNull
        public final <T> DataTransformGroup<T> a(T r3) {
            return new DataTransformGroup(r3, null);
        }
    }

    public static final class b<T> {
        private boolean a;

        @NotNull
        private final List<g<T>> b;

        public b() {
            this.b = new ArrayList();
        }

        @NotNull
        public final List<g<T>> a() {
            return this.b;
        }

        public final boolean b() {
            return this.a;
        }

        public final void c(boolean r1) {
            this.a = r1;
        }
    }

    @SourceDebugExtension
    public static final class c implements com.yy.appbase.common.c {
        final /* synthetic */ DataTransformGroup<T> a;
        final /* synthetic */ g<T> b;

        c(DataTransformGroup<T> r1, g<T> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.common.c
        public void onFinish() {
            DataTransformGroup.d(this.a).remove(this.b);
            b r0 = (b) DataTransformGroup.d(this.a).get(this.b);
            if (r0 == null) goto L11;
            List<g<T>> r1 = r0.a();
            if (r1 == null) goto L11;
            DataTransformGroup<T> r2 = this.a;
            Iterator<T> r3 = r1.iterator();
        L8:
            if (r3.hasNext() == false) goto L11;
            DataTransformGroup.f(r2, (g) r3.next());
        L11:
            if (DataTransformGroup.d(this.a).isEmpty() == false) goto L15;
            DataTransformGroup.e(this.a);
            return;
        }
    }

    static {
        f = new a(null);
    }

    private DataTransformGroup(T r1) {
        this.a = r1;
        this.b = new LinkedHashMap();
        this.e = new DataTransformGroup$timeoutWatchTask$1(this);
    }

    public /* synthetic */ DataTransformGroup(Object r1, DefaultConstructorMarker r2) {
        this(r1);
    }

    public static /* synthetic */ void a(g r0, DataTransformGroup r1, c r2) {
        n(r0, r1, r2);
    }

    public static /* synthetic */ void b(Function0 r0) {
        l(r0);
    }

    public static final /* synthetic */ com.yy.appbase.common.c c(DataTransformGroup r0) {
        return r0.d;
    }

    public static final /* synthetic */ Map d(DataTransformGroup r0) {
        return r0.b;
    }

    public static final /* synthetic */ void e(DataTransformGroup r0) {
        r0.k();
    }

    public static final /* synthetic */ void f(DataTransformGroup r0, g r1) {
        r0.m(r1);
    }

    public static final /* synthetic */ void g(DataTransformGroup r0, boolean r1) {
        r0.c = r1;
    }

    @JvmStatic
    @NotNull
    public static final <T> DataTransformGroup<T> j(T r1) {
        return f.a(r1);
    }

    private final void k() {
        if (this.c == true) goto L9;
        final Function0<Unit> r0 = this.e;
        u.Y(new i(r0));
        com.yy.appbase.common.c r1 = this.d;
        if (r1 != null) goto L7;
        Intrinsics.x("callback");
        r1 = null;
    L7:
        r1.onFinish();
        return;
    }

    private static final void l(Function0 r1) {
        Intrinsics.checkNotNullParameter(r1, "$tmp0");
        r1.invoke();
    }

    private final void m(final g<T> r3) {
        final c r0 = new c(this, r3);
        u.W(new h(r3, this, r0));
    }

    private static final void n(g r1, DataTransformGroup r2, c r3) {
        Intrinsics.checkNotNullParameter(r1, "$transform");
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "$cb");
        r1.a(r2.a, r3);
    }

    @NotNull
    public final DataTransformGroup<T> h(@NotNull g<T> r2) {
        Intrinsics.checkNotNullParameter(r2, "transform");
        return i(r2, null);
    }

    @NotNull
    public final DataTransformGroup<T> i(@NotNull g<T> r3, @Nullable g<T> r4) {
        Intrinsics.checkNotNullParameter(r3, "transform");
        if (r4 == null) goto L9;
        b<T> r0 = this.b.get(r4);
        if (r0 == null) goto L9;
        List<g<T>> r1 = r0.a();
        if (r1 == null) goto L9;
        r1.add(r3);
    L9:
        b<T> r2 = this.b.get(r3);
        if (r2 != null) goto L12;
        r2 = new b();
        this.b.put(r3, r2);
    L12:
        if (r4 == null) goto L14;
        boolean r5 = true;
    L15:
        r2.c(r5);
        return this;
    L14:
        r5 = false;
        goto L15
    }

    public final void o(@NotNull com.yy.appbase.common.c r3) {
        Intrinsics.checkNotNullParameter(r3, "cb");
        this.d = r3;
        this.c = false;
        if (this.b.isEmpty() == false) goto L9;
        com.yy.appbase.common.c r4 = this.d;
        if (r4 != null) goto L7;
        Intrinsics.x("callback");
        r4 = null;
    L7:
        r4.onFinish();
        return;
    L9:
        Iterator<Map.Entry<g<T>, b<T>>> r5 = this.b.entrySet().iterator();
    L11:
        if (r5.hasNext() == false) goto L15;
        Map.Entry<g<T>, b<T>> r0 = r5.next();
        if (r0.getValue().b() == true) goto L11;
        m(r0.getKey());
        goto L11
    }
}
