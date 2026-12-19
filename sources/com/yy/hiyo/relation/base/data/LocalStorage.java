package com.yy.hiyo.relation.base.data;

import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.w1;
import java.io.File;
import java.lang.reflect.Type;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public class LocalStorage<T> {

    @NotNull
    private final String a;

    @NotNull
    private final Type b;

    @NotNull
    private final Object c;

    @NotNull
    private final String d;

    @NotNull
    private final AtomicBoolean e;

    @NotNull
    private final AtomicBoolean f;

    @Nullable
    private T g;

    @NotNull
    private final j h;

    @NotNull
    private final j i;

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ com.yy.hiyo.relation.base.data.a a;
        final /* synthetic */ LocalStorage b;

        public a(com.yy.hiyo.relation.base.data.a r1, LocalStorage r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.yy.hiyo.relation.base.data.a r0 = this.a;
            if (r0 == null) goto L6;
            r0.a(LocalStorage.d(this.b));
            return;
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ LocalStorage a;

        public b(LocalStorage r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            LocalStorage.e(this.a);
        }
    }

    @SourceDebugExtension
    public static final class c implements Runnable {
        final /* synthetic */ LocalStorage a;

        public c(LocalStorage r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Iterator<T> r0 = LocalStorage.a(this.a).iterator();
        L4:
            if (r0.hasNext() == false) goto L8;
            com.yy.hiyo.relation.base.data.a r1 = (com.yy.hiyo.relation.base.data.a) r0.next();
            if (r1 == null) goto L4;
            r1.a(LocalStorage.d(this.a));
            goto L4
        L8:
            LocalStorage.a(this.a).clear();
        }
    }

    @SourceDebugExtension
    public static final class d implements Runnable {
        final /* synthetic */ LocalStorage a;

        public d(LocalStorage r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            LocalStorage.f(this.a);
        }
    }

    public LocalStorage(@NotNull String r2, @NotNull Type r3, boolean r4, final boolean r5) {
        Intrinsics.checkNotNullParameter(r2, "fileName");
        Intrinsics.checkNotNullParameter(r3, "jsonType");
        this.a = r2;
        this.b = r3;
        this.c = new Object();
        this.d = "storage";
        this.e = new AtomicBoolean(false);
        this.f = new AtomicBoolean(false);
        this.h = k.b(new LocalStorage$filePath$2(r5, this));
        this.i = k.b(LocalStorage$callbackList$2.INSTANCE);
        if (r4 == false) goto L6;
        k(this, null, 1, null);
        return;
    }

    public /* synthetic */ LocalStorage(String r2, Type r3, boolean r4, boolean r5, int r6, DefaultConstructorMarker r7) {
        if ((r6 & 4) == 0) goto L6;
        r4 = false;
    L6:
        if ((r6 & 8) == 0) goto L8;
        r5 = false;
    L8:
        this(r2, r3, r4, r5);
    }

    public static final /* synthetic */ List a(LocalStorage r0) {
        return r0.g();
    }

    public static final /* synthetic */ String b(LocalStorage r0) {
        return r0.d;
    }

    public static final /* synthetic */ String c(LocalStorage r0) {
        return r0.a;
    }

    public static final /* synthetic */ Object d(LocalStorage r0) {
        return r0.g;
    }

    public static final /* synthetic */ void e(LocalStorage r0) {
        r0.m();
    }

    public static final /* synthetic */ void f(LocalStorage r0) {
        r0.p();
    }

    private final List<com.yy.hiyo.relation.base.data.a<T>> g() {
        return (List) this.i.getValue();
    }

    private final String h() {
        return (String) this.h.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void k(LocalStorage r0, com.yy.hiyo.relation.base.data.a r1, int r2, Object r3) {
        if (r3 != null) goto L9;
        if ((r2 & 1) == 0) goto L6;
        r1 = null;
    L6:
        r0.j(r1);
        return;
    L9:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: load");
    }

    private final void l() {
        this.f.set(true);
        if (u.O() == false) goto L11;
        Iterator<T> r0 = a(this).iterator();
    L6:
        if (r0.hasNext() == false) goto L10;
        com.yy.hiyo.relation.base.data.a r1 = (com.yy.hiyo.relation.base.data.a) r0.next();
        if (r1 == null) goto L6;
        r1.a(d(this));
        goto L6
    L10:
        a(this).clear();
        return;
    L11:
        u.W(new c(this));
    }

    private final void m() {
        Object r0 = this.c;
        monitor-enter(r0);
    L15:
        th = move-exception;
        throw th;
    L5:
        if (w1.j0(h()) == true) goto L10;
        m.l("LocalStorage", "readFile file is not exits", new Object[0]);     // Catch: Throwable -> L15
        l();     // Catch: Throwable -> L15
        monitor-exit(r0);
        return;
    L10:
        if (this.g != null) goto L12;
        this.g = (T) com.yy.base.utils.json.a.h(h(), this.b);     // Catch: Throwable -> L15
    L12:
        m.l("LocalStorage", "readFile " + h() + ", " + this.g, new Object[0]);     // Catch: Throwable -> L15
        l();     // Catch: Throwable -> L15
        Unit r1 = Unit.a;     // Catch: Throwable -> L15
        monitor-exit(r0);
    }

    private final void p() {
        Object r0 = this.c;
        monitor-enter(r0);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (this.g != null) goto L7;
        w1.C(new File(h()));     // Catch: Throwable -> L10
    L8:
        monitor-exit(r0);
        return;
    L7:
        m.l("LocalStorage", "writeFile " + h() + ", " + this.g, new Object[0]);     // Catch: Throwable -> L10
        com.yy.base.utils.json.a.q(h(), this.g, this.b);     // Catch: Throwable -> L10
        Unit r1 = Unit.a;     // Catch: Throwable -> L10
        goto L8
    }

    @Nullable
    public final T i() {
        return this.g;
    }

    public final void j(@Nullable com.yy.hiyo.relation.base.data.a<T> r4) {
        if (this.e.get() == false) goto L19;
        m.l("LocalStorage", "had loaded", new Object[0]);
        if (this.f.get() == true) goto L7;
        if (r4 == null) goto L31;
        g().add(r4);
        return;
    L31:
        return;
    L7:
        if (u.O() == false) goto L12;
        if (r4 == null) goto L27;
        T r0 = this.g;
    L10:
        r4.a(r0);
        return;
    L27:
        return;
    L12:
        if (u.O() == false) goto L15;
        if (r4 == null) goto L29;
        r0 = (T) d(this);
        goto L10
    L29:
        return;
    L15:
        u.W(new a(r4, this));
        return;
    L19:
        this.e.set(true);
        if (r4 == null) goto L23;
        g().add(r4);
    L23:
        if (u.O() == false) goto L25;
        u.S(new b(this));
        return;
    L25:
        e(this);
    }

    public final void n() {
        if (u.O() == false) goto L5;
        u.S(new d(this));
        return;
    L5:
        f(this);
    }

    public final void o(T r1, boolean r2) {
        this.g = r1;
        if (r2 == false) goto L6;
        n();
        return;
    }
}
