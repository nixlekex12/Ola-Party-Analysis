package com.hiyo.networkcronet.impl;

import com.hiyo.grace.c0;
import com.hiyo.grace.m0;
import com.hiyo.grace.r0;
import com.hiyo.grace.s0;
import com.hiyo.grace.u;
import com.hiyo.networkcronet.CronetStack;
import com.hiyo.networkcronet.k;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class a implements com.hiyo.netlibbase.c {

    @NotNull
    private static final C0514a a = null;

    /* JADX INFO: renamed from: com.hiyo.networkcronet.impl.a$a, reason: collision with other inner class name */
    @Metadata
    private static final class C0514a {
        private C0514a() {
        }

        public /* synthetic */ C0514a(DefaultConstructorMarker r1) {
            this();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    @Metadata
    public static final class b<T> implements s0<T, k> {
        b() {
        }

        public static /* synthetic */ void f(k r0, String r1, u r2) {
            k(r0, r1, r2);
        }

        public static /* synthetic */ void g(k r0, u r1) {
            m(r0, r1);
        }

        public static /* synthetic */ void h(k r0, int r1, List r2, u r3) {
            p(r0, r1, r2, r3);
        }

        private static final void k(k r3, String r4, u r5) {
            Intrinsics.checkNotNullParameter(r3, "$f");
            Intrinsics.checkNotNullParameter(r4, "$host");
            Intrinsics.checkNotNullParameter(r5, "$context");
            r3.d().c(r4, "grace need");     // Catch: Exception -> L5
            r5.i("CronetConvertor", "clear connection of " + r4 + " success");     // Catch: Exception -> L5
            return;
        L5:
            e = move-exception;
            r5.e("CronetConvertor", "clear connection of " + r4 + " fail", e);
        }

        private static final void m(k r1, u r2) {
            Intrinsics.checkNotNullParameter(r1, "$f");
            Intrinsics.checkNotNullParameter(r2, "$context");
            r1.d().b("grace need");
            r2.i("CronetConvertor", "cronet closeIdleConnections success");
        }

        private static final void p(k r1, int r2, List r3, u r4) {
            Intrinsics.checkNotNullParameter(r1, "$f");
            Intrinsics.checkNotNullParameter(r4, "$context");
            r1.d().f(r2, (String[]) r3.toArray(new String[0]));
            r4.i("CronetConvertor", "cronet preConnect urls: " + r3);
        }

        @Override // com.hiyo.grace.s0
        public /* bridge */ /* synthetic */ void a(u r1, r0 r2, int r3, List r4) {
            o(r1, (k) r2, r3, r4);
        }

        @Override // com.hiyo.grace.s0
        public /* bridge */ /* synthetic */ m0 b(u r1, r0 r2, Object r3) {
            return n(r1, (k) r2, r3);
        }

        @Override // com.hiyo.grace.s0
        public /* bridge */ /* synthetic */ void c(u r1, r0 r2) {
            l(r1, (k) r2);
        }

        @Override // com.hiyo.grace.s0
        public /* bridge */ /* synthetic */ void d(u r1, r0 r2, Object r3) {
            i(r1, (k) r2, r3);
        }

        @Override // com.hiyo.grace.s0
        public /* bridge */ /* synthetic */ void e(u r1, r0 r2, String r3) {
            j(r1, (k) r2, r3);
        }

        public void i(@NotNull u r5, @NotNull k r6, @Nullable Object r7) {
            Intrinsics.checkNotNullParameter(r5, "context");
            Intrinsics.checkNotNullParameter(r6, "f");
            com.yy.hago.cronet.d r8 = r6.c();
            if (r7 != null) goto L5;
            r8.x().b();     // Catch: Exception -> L19
        L17:
            r5.i("CronetConvertor", "cronet cancel request success, tag: " + r7);     // Catch: Exception -> L19
            return;
        L5:
            List<com.yy.hago.cronet.a> r1 = r8.x().m();     // Catch: Exception -> L19
            Intrinsics.checkNotNullExpressionValue(r1, "client.dispatcher.queuedCalls()");     // Catch: Exception -> L19
            Iterator<com.yy.hago.cronet.a> r2 = r1.iterator();     // Catch: Exception -> L19
        L7:
            if (r2.hasNext() == false) goto L11;
            com.yy.hago.cronet.a r3 = r2.next();     // Catch: Exception -> L19
            if (Intrinsics.c(r3.request().f(), r7) == false) goto L7;
            r3.cancel();     // Catch: Exception -> L19
            goto L7
        L11:
            List<com.yy.hago.cronet.a> r9 = r8.x().o();     // Catch: Exception -> L19
            Intrinsics.checkNotNullExpressionValue(r9, "client.dispatcher.runningCalls()");     // Catch: Exception -> L19
            Iterator<com.yy.hago.cronet.a> r10 = r9.iterator();     // Catch: Exception -> L19
        L13:
            if (r10.hasNext() == false) goto L17;
            com.yy.hago.cronet.a r4 = r10.next();     // Catch: Exception -> L19
            if (Intrinsics.c(r4.request().f(), r7) == false) goto L13;
            r4.cancel();     // Catch: Exception -> L19
        L19:
            e = move-exception;
            r5.e("CronetConvertor", "cancelRequestCalls tag: " + r7, e);
        }

        public void j(@NotNull final u r3, @NotNull final k r4, @NotNull final String r5) {
            Intrinsics.checkNotNullParameter(r3, "context");
            Intrinsics.checkNotNullParameter(r4, "f");
            Intrinsics.checkNotNullParameter(r5, "host");
            c0 r0 = r3.pool();
            if (r0 == null) goto L6;
            r0.execute(new com.hiyo.networkcronet.impl.b(r4, r5, r3));
            return;
        }

        public void l(@NotNull final u r3, @NotNull final k r4) {
            Intrinsics.checkNotNullParameter(r3, "context");
            Intrinsics.checkNotNullParameter(r4, "f");
            c0 r0 = r3.pool();
            if (r0 == null) goto L6;
            r0.execute(new d(r4, r3));
            return;
        }

        @NotNull
        public m0<T> n(@NotNull u r2, @NotNull k r3, @Nullable Object r4) {
            Intrinsics.checkNotNullParameter(r2, "context");
            Intrinsics.checkNotNullParameter(r3, "f");
            return new CronetStack(r3, r4);
        }

        public void o(@NotNull final u r3, @NotNull final k r4, final int r5, @Nullable final List<String> r6) {
            Intrinsics.checkNotNullParameter(r3, "context");
            Intrinsics.checkNotNullParameter(r4, "f");
            if (r6 != null) goto L5;
        L8:
            boolean r0 = true;
        L9:
            if (r0 == true) goto L14;
            c0 r1 = r3.pool();
            if (r1 == null) goto L15;
            r1.execute(new c(r4, r5, r6, r3));
            return;
        L15:
            return;
        L14:
            return;
        L5:
            if (r6.isEmpty() == true) goto L8;
            r0 = false;
            goto L9
        }
    }

    static {
        a = new C0514a(null);
    }

    public a() {
    }

    @Override // com.hiyo.netlibbase.c
    @NotNull
    public <T> s0<T, k> a(@NotNull u r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        return new b();
    }
}
